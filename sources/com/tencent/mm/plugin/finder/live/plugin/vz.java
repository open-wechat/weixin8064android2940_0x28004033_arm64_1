package com.tencent.mm.plugin.finder.live.plugin;

import wq4.rv1;

/* loaded from: classes3.dex */
public final class vz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f108780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.y f108781e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz(i00 i00Var, qd2.y yVar) {
        super(0);
        this.f108780d = i00Var;
        this.f108781e = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        rv1 rv1Var = this.f108780d.f106938r;
        return rv1Var == null ? this.f108781e.f335646v : rv1Var;
    }
}
