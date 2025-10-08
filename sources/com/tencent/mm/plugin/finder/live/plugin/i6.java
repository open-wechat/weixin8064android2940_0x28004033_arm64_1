package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import wq4.hh1;

/* loaded from: classes3.dex */
public final class i6 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ n6 f106959d;

    public i6(n6 n6Var) {
        this.f106959d = n6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.j0 j0Var = (zd2.j0) obj;
        byte b16 = j0Var != null && j0Var.f443849b;
        n6 n6Var = this.f106959d;
        if (b16 != true) {
            ((zd2.v0) n6Var.P0(zd2.v0.class)).f444223t3.f443951e = 0;
            n6.s1(n6Var, ((zd2.l0) n6Var.P0(zd2.l0.class)).f443902q);
        } else {
            ((zd2.v0) n6Var.P0(zd2.v0.class)).f444223t3.f443951e = 2;
            LinkedList list = j0Var.f443848a.getList(0);
            hh1 hh1Var = j0Var.f443848a;
            n6.s1(n6Var, new zd2.i0(list, hh1Var.getString(1), hh1Var.getBoolean(2) ? 1 : 0));
        }
    }
}
