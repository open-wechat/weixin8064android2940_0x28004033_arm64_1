package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class n0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f76324a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76325b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.n[] f76326c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f76327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object[] f76328e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f76329f;

    public n0(p0 p0Var, String str, com.tencent.luggage.sdk.jsapi.component.n[] nVarArr, boolean[] zArr, Object[] objArr, long j16) {
        this.f76324a = p0Var;
        this.f76325b = str;
        this.f76326c = nVarArr;
        this.f76327d = zArr;
        this.f76328e = objArr;
        this.f76329f = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        p0 p0Var = this.f76324a;
        if (p0Var != null) {
            p0Var.m(this.f76325b, this.f76326c, this.f76327d, this.f76328e, this.f76329f, jCurrentTimeMillis);
        }
    }
}
