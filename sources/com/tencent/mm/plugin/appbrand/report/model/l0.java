package com.tencent.mm.plugin.appbrand.report.model;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public volatile long f82953a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f82954b = false;

    /* renamed from: c, reason: collision with root package name */
    public String f82955c;

    /* renamed from: d, reason: collision with root package name */
    public String f82956d;

    /* renamed from: e, reason: collision with root package name */
    public int f82957e;

    /* renamed from: f, reason: collision with root package name */
    public int f82958f;

    /* renamed from: g, reason: collision with root package name */
    public int f82959g;

    /* renamed from: h, reason: collision with root package name */
    public String f82960h;

    /* renamed from: i, reason: collision with root package name */
    public int f82961i;

    /* renamed from: j, reason: collision with root package name */
    public long f82962j;

    /* renamed from: k, reason: collision with root package name */
    public long f82963k;

    /* renamed from: l, reason: collision with root package name */
    public String f82964l;

    /* renamed from: m, reason: collision with root package name */
    public long f82965m;

    /* renamed from: n, reason: collision with root package name */
    public String f82966n;

    public void a() {
        try {
            m2.j("MicroMsg.AppBrand.Report.kv_14576", "report|" + toString(), null);
            ql3.f.INSTANCE.c(14576, this.f82955c, this.f82956d, Integer.valueOf(this.f82957e), Integer.valueOf(this.f82958f), Integer.valueOf(this.f82959g), this.f82960h, Integer.valueOf(this.f82961i), 0, Long.valueOf(this.f82962j), Long.valueOf(this.f82963k), this.f82964l, Long.valueOf(this.f82965m), this.f82966n);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.Report.kv_14576", "report exp %s", e16);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("kv_14576{, networkType='");
        sb6.append(this.f82955c);
        sb6.append("', appId='");
        sb6.append(this.f82956d);
        sb6.append("', appVersion=");
        sb6.append(this.f82957e);
        sb6.append(", appState=");
        sb6.append(this.f82958f);
        sb6.append(", scene=");
        sb6.append(this.f82959g);
        sb6.append(", sessionId='");
        sb6.append(this.f82960h);
        sb6.append("', is_download_code=");
        sb6.append(this.f82961i);
        sb6.append(", is_load_x5=0, cost_time=");
        sb6.append(this.f82962j);
        sb6.append(", event_time=");
        sb6.append(this.f82963k);
        sb6.append(", load_time=");
        sb6.append(this.f82953a);
        sb6.append(", real_time=");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(", username=");
        sb6.append(this.f82964l);
        sb6.append(", appType=");
        sb6.append(this.f82965m);
        sb6.append(", instanceId=");
        sb6.append(this.f82966n);
        sb6.append('}');
        return sb6.toString();
    }
}
