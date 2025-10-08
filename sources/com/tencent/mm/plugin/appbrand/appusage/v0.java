package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Bundle;

/* loaded from: classes8.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f72178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f72179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f72180f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f72181g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f72182h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f72183i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f72184m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b1 f72185n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ yr.i f72186o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c1 f72187p;

    public v0(c1 c1Var, int i16, int i17, boolean z16, long j16, Bundle bundle, int i18, long j17, b1 b1Var, yr.i iVar) {
        this.f72187p = c1Var;
        this.f72178d = i16;
        this.f72179e = i17;
        this.f72180f = z16;
        this.f72181g = j16;
        this.f72182h = bundle;
        this.f72183i = i18;
        this.f72184m = j17;
        this.f72185n = b1Var;
        this.f72186o = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f72187p;
        int i16 = this.f72178d;
        int i17 = this.f72179e;
        boolean z16 = this.f72180f;
        Integer num = x2.f72236d;
        c1.e0(c1Var, i16, i17, (z16 & true ? 2 : 0) | 1, this.f72181g, z16, this.f72182h, this.f72183i, this.f72184m, this.f72185n, this.f72186o);
    }
}
