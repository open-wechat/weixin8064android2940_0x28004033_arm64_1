package com.tencent.mm.plugin.appbrand.networking;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o3;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.pg;
import wq4.hu;
import wq4.je;
import wq4.kv3;
import wq4.t07;
import wq4.u17;
import wq4.u20;
import wq4.xi3;
import wq4.yf5;

/* loaded from: classes8.dex */
public abstract class d extends com.tencent.mm.modelbase.i {

    /* renamed from: m */
    public long f81103m;

    /* renamed from: n */
    public long f81104n;

    public String A() {
        String str;
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        String appId = w();
        kotlin.jvm.internal.o.g(appId, "appId");
        try {
            QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(appId, true);
            str = qualitySessionRuntimeB != null ? qualitySessionRuntimeB.f83042d : null;
        } catch (IllegalStateException unused) {
        }
        return str == null ? "" : str;
    }

    public String B() {
        return "";
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        m2.j("MicroMsg.AppBrandCgiWithSpeedReport", "run() url:" + this.f66557f.f66622c + ", cmdid:" + this.f66557f.f66623d, null);
        boolean z16 = x8.f182599a;
        this.f81103m = System.currentTimeMillis();
        this.f81104n = SystemClock.elapsedRealtime();
        ma5.g gVarR = r();
        if (gVarR != null) {
            return gVarR;
        }
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }

    public final void p(u20 u20Var) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            kotlin.jvm.internal.o.d(u20Var);
        }
    }

    public com.tencent.mm.modelbase.f q() {
        boolean z16 = x8.f182599a;
        this.f81103m = System.currentTimeMillis();
        this.f81104n = SystemClock.elapsedRealtime();
        return o3.a(this);
    }

    public ma5.g r() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        if (fVar instanceof t07) {
            p(((t07) fVar).f410377i);
            return null;
        }
        if (fVar instanceof kv3) {
            p(((kv3) fVar).f403497w);
            return null;
        }
        if (fVar instanceof u17) {
            p(((u17) fVar).f411234e);
            return null;
        }
        if (fVar instanceof xi3) {
            p(((xi3) fVar).f414356v);
            return null;
        }
        if (!(fVar instanceof je)) {
            return null;
        }
        p(((je) fVar).f402294f);
        return null;
    }

    @Override // com.tencent.mm.modelbase.i
    public void v(int i16, int i17, String str, yf5 yf5Var, n1 n1Var) {
        long j16;
        long j17;
        long j18;
        com.tencent.mm.network.v0 reqResp;
        pg respObj;
        hu profile = (n1Var == null || (reqResp = n1Var.getReqResp()) == null || (respObj = reqResp.getRespObj()) == null) ? null : respObj.getProfile();
        if (n1Var != null) {
            ((rd5.t0) rd5.t0.f344539d).g(new c(this, yf5Var, i17, n1Var, profile, i16));
        }
        if (profile != null) {
            com.tencent.mm.network.v0 reqResp2 = n1Var.getReqResp();
            com.tencent.mm.modelbase.o oVar = reqResp2 instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp2 : null;
            int cmdId = oVar != null ? oVar.f66623d : n1Var.getReqResp().getReqObj().getCmdId();
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                b.f81094a.a(profile);
                long j19 = profile.f401050s;
                if (j19 == 2) {
                    j17 = profile.f401045n;
                    j18 = profile.f401038d;
                } else {
                    if (j19 != 1) {
                        j16 = 0;
                        m2.j("MicroMsg.AppBrandCgiWithSpeedReport", "report profile, url:" + n1Var.getReqResp().getUri() + ", cmdid:" + cmdId + ", businessCgiSendTime:" + this.f81103m + ", businessCgiFinishTime:" + jCurrentTimeMillis + ", businessCgiCostTime:" + (jCurrentTimeMillis - this.f81103m) + ", profile: profileCostTime:" + j16 + ", NetSceneDispatchTime:" + n1Var.getLastDispatchTimestamp() + ", startConnectTime:" + profile.f401038d + ", connectSuccessfulTime:" + profile.f401039e + ", startHandshakeTime:" + profile.f401040f + ", handshakeSuccessfulTime:" + profile.f401041g + ", startSendPacketTime:" + profile.f401042h + ", startReadPacketTime:" + profile.f401044m + ", readPacketFinishedTime:" + profile.f401045n + ", taskStartTime:" + profile.f401048q + ", rtt:" + profile.f401049r + ", channelType:" + profile.f401050s, null);
                    }
                    j17 = profile.f401045n;
                    j18 = profile.f401048q;
                }
                j16 = j17 - j18;
                m2.j("MicroMsg.AppBrandCgiWithSpeedReport", "report profile, url:" + n1Var.getReqResp().getUri() + ", cmdid:" + cmdId + ", businessCgiSendTime:" + this.f81103m + ", businessCgiFinishTime:" + jCurrentTimeMillis + ", businessCgiCostTime:" + (jCurrentTimeMillis - this.f81103m) + ", profile: profileCostTime:" + j16 + ", NetSceneDispatchTime:" + n1Var.getLastDispatchTimestamp() + ", startConnectTime:" + profile.f401038d + ", connectSuccessfulTime:" + profile.f401039e + ", startHandshakeTime:" + profile.f401040f + ", handshakeSuccessfulTime:" + profile.f401041g + ", startSendPacketTime:" + profile.f401042h + ", startReadPacketTime:" + profile.f401044m + ", readPacketFinishedTime:" + profile.f401045n + ", taskStartTime:" + profile.f401048q + ", rtt:" + profile.f401049r + ", channelType:" + profile.f401050s, null);
            } catch (nh5.b unused) {
            }
        }
    }

    public String w() {
        return "";
    }

    public u20 z() {
        return null;
    }
}
