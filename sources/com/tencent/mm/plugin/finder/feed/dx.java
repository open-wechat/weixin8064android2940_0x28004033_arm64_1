package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class dx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f100744e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(yx yxVar, s65.q3 q3Var) {
        super(0);
        this.f100743d = yxVar;
        this.f100744e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        yx yxVar = this.f100743d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            ((gz) orVar).g().postDelayed(new cx(yxVar, this.f100744e), a20.f118939a.v0());
        }
        return oh5.f0.f319900a;
    }
}
