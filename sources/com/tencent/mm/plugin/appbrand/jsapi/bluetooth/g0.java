package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f75567d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f75568e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(String str, di5.l lVar) {
        super(0);
        this.f75567d = str;
        this.f75568e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(this.f75567d);
        if (k6VarB != null) {
            k6VarB.e1(new f0(this.f75568e, k6VarB));
        }
        return oh5.f0.f319900a;
    }
}
