package com.tencent.mm.plugin.appbrand.networking;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCGISpeedStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.sdk.platformtools.a3;
import wq4.hu;
import wq4.kd;
import wq4.u20;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class c implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f81097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yf5 f81098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f81099f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n1 f81100g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hu f81101h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f81102i;

    public c(d dVar, yf5 yf5Var, int i16, n1 n1Var, hu huVar, int i17) {
        this.f81097d = dVar;
        this.f81098e = yf5Var;
        this.f81099f = i16;
        this.f81100g = n1Var;
        this.f81101h = huVar;
        this.f81102i = i17;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "";
    }

    @Override // java.lang.Runnable
    public void run() {
        kd kdVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d dVar = this.f81097d;
        long j16 = jElapsedRealtime - dVar.f81104n;
        u20 u20VarZ = dVar.z();
        WeAppQualityCGISpeedStruct weAppQualityCGISpeedStruct = new WeAppQualityCGISpeedStruct();
        weAppQualityCGISpeedStruct.f59523g = dVar.f81103m;
        weAppQualityCGISpeedStruct.f59524h = jCurrentTimeMillis;
        weAppQualityCGISpeedStruct.f59525i = j16;
        weAppQualityCGISpeedStruct.f59526j = weAppQualityCGISpeedStruct.b("networkType", n2.b(a3.f181960a), true);
        yf5 yf5Var = this.f81098e;
        weAppQualityCGISpeedStruct.f59527k = yf5Var != null ? yf5Var.computeSize() : -1L;
        weAppQualityCGISpeedStruct.f59528l = this.f81099f;
        weAppQualityCGISpeedStruct.f59529m = (yf5Var == null || (kdVar = yf5Var.BaseResponse) == null) ? Integer.MIN_VALUE : kdVar.f403044d;
        weAppQualityCGISpeedStruct.f59530n = this.f81100g.getType();
        weAppQualityCGISpeedStruct.f59531o = i.a();
        hu huVar = this.f81101h;
        weAppQualityCGISpeedStruct.f59532p = huVar != null ? huVar.f401051t : 0L;
        weAppQualityCGISpeedStruct.f59535s = this.f81102i;
        if (u20VarZ != null) {
            weAppQualityCGISpeedStruct.f59533q = u20VarZ.f411239f;
            weAppQualityCGISpeedStruct.f59534r = u20VarZ.f411240g;
        }
        com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.c(dVar.w(), dVar.B(), weAppQualityCGISpeedStruct, dVar.A());
    }
}
