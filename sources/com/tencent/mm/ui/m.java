package com.tencent.mm.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumUI f195938d;

    public m(AlbumUI albumUI) {
        this.f195938d = albumUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
        AppCompatActivity context = this.f195938d.getContext();
        ((ia0.f1) k0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        q54.a.f333369a.a(context, 8, false);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ia(18L, "");
        return true;
    }
}
