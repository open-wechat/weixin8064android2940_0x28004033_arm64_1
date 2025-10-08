package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class s1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f95744e;

    public s1(u1 u1Var, vz1.d2 d2Var) {
        this.f95744e = u1Var;
        this.f95743d = d2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).aa(Long.valueOf(this.f95743d.field_localId));
        u1 u1Var = this.f95744e;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = u1Var.f95797f.f94792p;
        if (cVar != null) {
            cVar.c();
            u1Var.f95797f.f94792p.notifyDataSetChanged();
        }
    }
}
