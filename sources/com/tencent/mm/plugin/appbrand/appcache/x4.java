package com.tencent.mm.plugin.appbrand.appcache;

import android.os.SystemClock;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class x4 implements n5 {

    /* renamed from: a, reason: collision with root package name */
    public final k11.b f71644a;

    /* renamed from: b, reason: collision with root package name */
    public final int f71645b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f71646c;

    /* renamed from: d, reason: collision with root package name */
    public w4 f71647d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f71648e;

    /* renamed from: f, reason: collision with root package name */
    public long f71649f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f71650g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f71651h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f71652i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f71653j = 0;

    /* renamed from: k, reason: collision with root package name */
    public kv_14609 f71654k;

    public x4(k11.b bVar, v4 v4Var) {
        this.f71644a = bVar;
        this.f71645b = h21.r2.a(com.tencent.mm.plugin.appbrand.report.t0.b(bVar.f285563l, 0)) ? 776 : 368;
        String[] strArrSplit = bVar.f285563l.split(Pattern.quote("$"));
        this.f71646c = (strArrSplit == null ? -1 : strArrSplit.length) == 2;
    }

    public final void a(int i16) {
        b(this.f71645b, i16);
    }

    public final void b(int i16, int i17) {
        if (this.f71648e == null) {
            this.f71648e = new ArrayList();
        }
        this.f71648e.add(new IDKey(i16, i17, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.pluginsdk.res.downloader.model.v r22) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.x4.c(com.tencent.mm.pluginsdk.res.downloader.model.v):void");
    }

    public void d(boolean z16) {
        k11.b bVar = this.f71644a;
        int i16 = 0;
        if (bVar instanceof y7) {
            this.f71647d = "@LibraryAppId".equals(bVar.f285563l) ? w4.LIB_INCREMENTAL_UPDATE : w4.INCREMENTAL_UPDATE;
            k11.b bVar2 = this.f71644a;
            kv_14609 kv_14609Var = new kv_14609(bVar2.f285563l, ((y7) bVar2).f71675q, ((y7) bVar2).f71676r);
            this.f71654k = kv_14609Var;
            kv_14609Var.b();
        } else if ("@LibraryAppId".equals(bVar.f285563l)) {
            this.f71647d = w4.LIB_UPDATE;
        } else {
            boolean zB = g0.b(this.f71644a.f285565n);
            w4 w4Var = w4.DOWNLOAD;
            if (zB) {
                WxaPkgWrappingInfo wxaPkgWrappingInfoB = com.tencent.mm.plugin.appbrand.launching.v3.b(this.f71644a.f285563l, 1);
                if (wxaPkgWrappingInfoB != null) {
                    w4Var = w4.UPDATE;
                }
                this.f71647d = w4Var;
                k11.b bVar3 = this.f71644a;
                kv_14609 kv_14609Var2 = new kv_14609(bVar3.f285563l, wxaPkgWrappingInfoB == null ? 0 : wxaPkgWrappingInfoB.pkgVersion, bVar3.f285564m);
                this.f71654k = kv_14609Var2;
                kv_14609Var2.b();
            } else {
                k11.b bVar4 = this.f71644a;
                if (bVar4 instanceof x7) {
                    String str = bVar4.f285563l;
                    int i17 = bVar4.f285565n;
                    kv_14609 kv_14609Var3 = new kv_14609(str, 0, 0);
                    kv_14609Var3.f82936h = i17 + 1;
                    this.f71654k = kv_14609Var3;
                    kv_14609Var3.b();
                }
                this.f71647d = w4Var;
            }
        }
        int iOrdinal = this.f71647d.ordinal();
        if (iOrdinal == 0) {
            i16 = 1;
        } else if (iOrdinal == 1) {
            i16 = 10;
        } else if (iOrdinal == 2) {
            i16 = 20;
        } else if (iOrdinal == 3) {
            i16 = 35;
        } else if (iOrdinal == 4) {
            i16 = 46;
        }
        a(i16);
        this.f71649f = SystemClock.elapsedRealtime();
        if (this.f71644a.f285566o != null) {
            this.f71654k.G = this.f71644a.f285566o.f411239f;
            this.f71654k.H = this.f71644a.f285566o.f411238e ? 1 : 0;
            this.f71654k.I = this.f71644a.f285566o.f411240g;
        }
    }
}
