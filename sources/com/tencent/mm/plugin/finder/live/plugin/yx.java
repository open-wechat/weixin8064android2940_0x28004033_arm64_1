package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.ie1;

/* loaded from: classes3.dex */
public final class yx implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fy f109188d;

    public yx(fy fyVar) {
        this.f109188d = fyVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ie1 ie1Var = (ie1) obj;
        fy fyVar = this.f109188d;
        zd2.x6 x6Var = (zd2.x6) fyVar.P0(zd2.x6.class);
        String strA3 = x6Var.A3();
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "multiStreamDelete is curStreamId: curStreamIddelete success: " + ah0.v.c0(x6Var.f444335i, new xx(ie1Var)), null);
        if (kotlin.jvm.internal.o.b(strA3, ie1Var.getString(2))) {
            ViewGroup viewGroup = fyVar.f3734d;
            tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.f47590dz2), 0).show();
            ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h = 0;
        }
        if (((zd2.x6) x6Var.business(zd2.x6.class)).f444334h == x6Var.f444335i.size()) {
            zd2.x6 x6Var2 = (zd2.x6) x6Var.business(zd2.x6.class);
            x6Var2.f444334h--;
        }
        if (((zd2.x6) x6Var.business(zd2.x6.class)).f444334h < 0) {
            ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h = 0;
        }
        fyVar.x1(x6Var.f444335i);
    }
}
