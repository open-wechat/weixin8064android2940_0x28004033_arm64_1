package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class j7 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f74058d;

    public j7(k6 k6Var) {
        this.f74058d = k6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "getCurrentPageConfig returns null, appId[%s], reason[%s]", this.f74058d.f70470m, (String) obj);
        return oh5.f0.f319900a;
    }
}
