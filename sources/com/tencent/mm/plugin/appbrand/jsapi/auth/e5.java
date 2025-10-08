package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Instrumentation;

/* loaded from: classes8.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f74985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Instrumentation.ActivityResult f74986e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(di5.l lVar, Instrumentation.ActivityResult activityResult) {
        super(0);
        this.f74985d = lVar;
        this.f74986e = activityResult;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f74985d;
        if (lVar != null) {
            lVar.invoke(this.f74986e);
        }
        return oh5.f0.f319900a;
    }
}
