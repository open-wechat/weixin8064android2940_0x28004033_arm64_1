package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class o40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.t f107679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v40 f107680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o40(qd2.t tVar, v40 v40Var) {
        super(0);
        this.f107679d = tVar;
        this.f107680e = v40Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        qd2.t tVar = this.f107679d;
        qd2.t tVar2 = tVar instanceof qd2.t ? tVar : null;
        if (tVar2 != null) {
            tVar2.f335627h = 0;
        }
        v40 v40Var = this.f107680e;
        v40.s1(v40Var, tVar);
        v40.t1(v40Var);
        return oh5.f0.f319900a;
    }
}
