package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.utils.o1;

/* loaded from: classes8.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f82508d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar) {
        super(0);
        this.f82508d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity = this.f82508d.f82543c;
        return activity != null ? w.c(activity) : (j) o1.a("Luggage.WXA.ActivityWindowOrientationHandlerProxyImpl.Dummy", j.class);
    }
}
