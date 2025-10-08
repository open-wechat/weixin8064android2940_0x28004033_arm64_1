package com.tencent.mm.plugin.textstatus.convert.topic;

import c75.s0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes10.dex */
public final class g0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ p0 f163378d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163379e;

    /* renamed from: f */
    public final /* synthetic */ c64.c f163380f;

    /* renamed from: g */
    public final /* synthetic */ MvvmList f163381g;

    /* renamed from: h */
    public final /* synthetic */ String f163382h;

    public g0(p0 p0Var, s0 s0Var, c64.c cVar, MvvmList mvvmList, String str) {
        this.f163378d = p0Var;
        this.f163379e = s0Var;
        this.f163380f = cVar;
        this.f163381g = mvvmList;
        this.f163382h = str;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        p0.o(this.f163378d, ((qb3.o) obj).f335231a, this.f163379e, this.f163380f, this.f163381g, this.f163382h);
    }
}
