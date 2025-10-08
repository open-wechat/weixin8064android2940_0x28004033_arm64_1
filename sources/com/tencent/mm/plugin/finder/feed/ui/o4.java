package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class o4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryUI f104581d;

    public o4(FinderGalleryUI finderGalleryUI) {
        this.f104581d = finderGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.b().j());
        sb6.append('_');
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        fk2.k2.f230402a.S(string, null);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e eVar = (w00.e) mVarC;
        FinderGalleryUI finderGalleryUI = this.f104581d;
        AppCompatActivity context = finderGalleryUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1VarN5 = w00.e.n5(eVar, context, null, 14, 2, null);
        i1VarN5.f198461i = new l4(finderGalleryUI);
        i1VarN5.f198469q = new m4(finderGalleryUI, string);
        i1VarN5.f198453d = n4.f104555d;
        i1VarN5.u();
        return true;
    }
}
