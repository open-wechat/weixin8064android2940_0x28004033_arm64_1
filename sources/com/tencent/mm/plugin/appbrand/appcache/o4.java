package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Looper;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class o4 extends gt4.k implements Runnable {

    /* renamed from: o, reason: collision with root package name */
    public static final String f71302o = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyg) + "/weapp/public/commlib/%d.wxapkg";

    /* renamed from: g, reason: collision with root package name */
    public final int f71303g;

    /* renamed from: h, reason: collision with root package name */
    public final String f71304h;

    /* renamed from: i, reason: collision with root package name */
    public final gt4.c f71305i;

    /* renamed from: m, reason: collision with root package name */
    public final gt4.c f71306m;

    /* renamed from: n, reason: collision with root package name */
    public final gt4.c f71307n;

    public o4(int i16, String str) {
        super("LibIncrementalTestCase", Looper.getMainLooper());
        this.f71305i = new g4(this);
        this.f71306m = new j4(this);
        this.f71307n = new m4(this);
        this.f71303g = i16;
        this.f71304h = str;
    }

    public static void r(o4 o4Var, String str) {
        o4Var.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new n4(o4Var, str));
    }

    @Override // gt4.k
    public void g() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LibIncrementalTestCase[incremental]", "TestCase onQuitting", null);
    }

    @Override // java.lang.Runnable
    public void run() {
        gt4.c cVar = this.f71305i;
        b(cVar);
        b(this.f71306m);
        b(this.f71307n);
        m(cVar);
        n();
    }
}
