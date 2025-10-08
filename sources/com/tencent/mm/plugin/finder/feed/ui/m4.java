package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class m4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryUI f104527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f104528e;

    public m4(FinderGalleryUI finderGalleryUI, String str) {
        this.f104527d = finderGalleryUI;
        this.f104528e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        FinderGalleryUI finderGalleryUI = this.f104527d;
        if (itemId == 1001) {
            intent.putExtra("key_finder_post_router", 2);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            AppCompatActivity context = finderGalleryUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.f3.Ma(f3Var, 1, "post_acionsheet_camera", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
        } else if (menuItem.getItemId() == 1002) {
            intent.putExtra("key_finder_post_router", 3);
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            fk2.f3 f3Var2 = (fk2.f3) mVarC2;
            AppCompatActivity context2 = finderGalleryUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
            fk2.f3.Ma(f3Var2, 1, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
        }
        intent.putExtra("key_finder_post_from", 12);
        intent.putExtra("key_finder_post_id", this.f104528e);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context3 = finderGalleryUI.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        j0Var.ae(context3, intent);
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.V(k2Var.i(finderGalleryUI.getContext(), 14, false));
    }
}
