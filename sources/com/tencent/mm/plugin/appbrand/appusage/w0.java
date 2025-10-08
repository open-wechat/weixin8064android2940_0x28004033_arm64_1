package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Bundle;

/* loaded from: classes8.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f72199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f72200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f72201f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f72202g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f72203h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bundle f72204i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f72205m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f72206n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ b1 f72207o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ yr.i f72208p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c1 f72209q;

    public w0(c1 c1Var, int i16, int i17, int i18, long j16, boolean z16, Bundle bundle, int i19, long j17, b1 b1Var, yr.i iVar) {
        this.f72209q = c1Var;
        this.f72199d = i16;
        this.f72200e = i17;
        this.f72201f = i18;
        this.f72202g = j16;
        this.f72203h = z16;
        this.f72204i = bundle;
        this.f72205m = i19;
        this.f72206n = j17;
        this.f72207o = b1Var;
        this.f72208p = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "do fetchNextPageFromServerImpl", null);
        this.f72209q.x0(this.f72199d, this.f72200e, this.f72201f, this.f72202g, this.f72203h, this.f72204i, this.f72205m, this.f72206n, this.f72207o, this.f72208p);
    }
}
