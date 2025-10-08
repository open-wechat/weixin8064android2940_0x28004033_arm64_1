package com.tencent.mm.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class ma implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f197265d;

    /* renamed from: e */
    public final /* synthetic */ pa f197266e;

    public ma(pa paVar, com.tencent.mm.storage.i8 i8Var) {
        this.f197266e = paVar;
        this.f197265d = i8Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        pa paVar = this.f197266e;
        g4Var.add(0, 2, 0, paVar.f197342d.getString(R.string.nay));
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Sa(paVar.f197342d, this.f197265d, 4, 2);
    }
}
