package com.tencent.mm.plugin.textstatus.convert.topic;

import c75.s0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes10.dex */
public final class h0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ p0 f163385d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163386e;

    /* renamed from: f */
    public final /* synthetic */ c64.c f163387f;

    /* renamed from: g */
    public final /* synthetic */ MvvmList f163388g;

    /* renamed from: h */
    public final /* synthetic */ String f163389h;

    public h0(p0 p0Var, s0 s0Var, c64.c cVar, MvvmList mvvmList, String str) {
        this.f163385d = p0Var;
        this.f163386e = s0Var;
        this.f163387f = cVar;
        this.f163388g = mvvmList;
        this.f163389h = str;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        p0.o(this.f163385d, ((qb3.o) obj).f335231a, this.f163386e, this.f163387f, this.f163388g, this.f163389h);
    }
}
