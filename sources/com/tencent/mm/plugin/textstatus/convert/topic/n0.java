package com.tencent.mm.plugin.textstatus.convert.topic;

import c75.s0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f163413d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163414e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(e eVar, s0 s0Var) {
        super(0);
        this.f163413d = eVar;
        this.f163414e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f163413d;
        pb3.n0 n0Var = new pb3.n0();
        Object obj = this.f163414e.f20431e;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return new MvvmList(eVar, n0Var, (androidx.lifecycle.y) obj, null, null, 24, null);
    }
}
