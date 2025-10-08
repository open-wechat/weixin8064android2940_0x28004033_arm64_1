package com.tencent.mm.feature.emoji;

import android.content.Context;

/* loaded from: classes10.dex */
public final class p2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f62565a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f62566b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62567c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f62570f;

    public p2(r3 r3Var, Context context, String str, String str2, String str3, long j16) {
        this.f62565a = r3Var;
        this.f62566b = context;
        this.f62567c = str;
        this.f62568d = str2;
        this.f62569e = str3;
        this.f62570f = j16;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f62565a.f62610d, "OpenLiteApp expose fail", null);
        this.f62565a.ga(this.f62566b, this.f62567c, this.f62568d, this.f62569e, this.f62570f);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f62565a.f62610d, "OpenLiteApp expose success", null);
    }
}
