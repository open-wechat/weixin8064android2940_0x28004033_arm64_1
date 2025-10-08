package com.tencent.mm.plugin.finder.profile.uic;

import org.json.JSONException;

/* loaded from: classes2.dex */
public final class l8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117049e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(lb lbVar, b32.s1 s1Var) {
        super(0);
        this.f117048d = lbVar;
        this.f117049e = s1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        String strO0 = this.f117049e.O0();
        lb lbVar = this.f117048d;
        lbVar.jumpProfile(strO0, lbVar.G1);
        return oh5.f0.f319900a;
    }
}
