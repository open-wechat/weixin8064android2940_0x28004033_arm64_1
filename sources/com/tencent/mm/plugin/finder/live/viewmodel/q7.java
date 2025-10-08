package com.tencent.mm.plugin.finder.live.viewmodel;

import org.json.JSONException;
import pp2.qa;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class q7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zw2 f110894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(w7 w7Var, zw2 zw2Var) {
        super(0);
        this.f110893d = w7Var;
        this.f110894e = zw2Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Ra(8);
        w7 w7Var = this.f110893d;
        d05.e.launchUI$default(w7Var, null, null, new p7(this.f110894e, w7Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
