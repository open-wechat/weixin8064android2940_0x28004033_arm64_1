package av;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.pigeon.biz_base.BizEnterStatusInfo;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import cv.a3;
import kotlinx.coroutines.q2;
import r53.i3;
import yt.h3;

@cv4.b
/* loaded from: classes12.dex */
public final class a2 extends bv4.w implements h3 {

    /* renamed from: f */
    public q2 f9374f;

    /* renamed from: g */
    public bd0.p1 f9375g;

    /* renamed from: h */
    public boolean f9376h;

    /* renamed from: t */
    public long f9385t;

    /* renamed from: d */
    public final String f9372d = "MicroMsg.FlutterBizFeatureService";

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f9373e = kotlinx.coroutines.y0.b();

    /* renamed from: i */
    public final oh5.g f9377i = oh5.h.a(new r1(this));

    /* renamed from: m */
    public final oh5.g f9378m = oh5.h.a(new z1(this));

    /* renamed from: n */
    public final oh5.g f9379n = oh5.h.a(new a1(this));

    /* renamed from: o */
    public final oh5.g f9380o = oh5.h.a(new z0(this));

    /* renamed from: p */
    public final oh5.g f9381p = oh5.h.a(y1.f9503d);

    /* renamed from: q */
    public final oh5.g f9382q = oh5.h.a(new q1(this));

    /* renamed from: r */
    public final oh5.g f9383r = oh5.h.a(j1.f9436d);

    /* renamed from: s */
    public final long f9384s = 15000;

    public static final void aa(a2 a2Var) {
        a2Var.getClass();
        if (rg0.j1.a()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(32266, new Object[0]);
            com.tencent.wechat.mm.biz.c0 c0VarC = a3.f206169a.c();
            if (c0VarC != null) {
                c0VarC.q(h1.f9427a);
            }
        }
    }

    public final void Ba() {
        boolean zSa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).sa();
        if ((this.f9376h || zSa) && (zSa || !((Boolean) ((oh5.n) this.f9380o).getValue()).booleanValue())) {
            return;
        }
        cv.m1.f206276b = true;
        BizEnterStatusInfo bizEnterStatusInfo = cv.m1.f206275a;
        cv.m1.f206275a = bizEnterStatusInfo != null ? bizEnterStatusInfo.copy((66977791 & 1) != 0 ? bizEnterStatusInfo.enterSource : null, (66977791 & 2) != 0 ? bizEnterStatusInfo.openArticleFromScene : null, (66977791 & 4) != 0 ? bizEnterStatusInfo.isTeenMode : null, (66977791 & 8) != 0 ? bizEnterStatusInfo.redDotCount : null, (66977791 & 16) != 0 ? bizEnterStatusInfo.pos : null, (66977791 & 32) != 0 ? bizEnterStatusInfo.finderLiveRedDotType : null, (66977791 & 64) != 0 ? bizEnterStatusInfo.finderFeedExportId : null, (66977791 & 128) != 0 ? bizEnterStatusInfo.exposeMsgType : null, (66977791 & 256) != 0 ? bizEnterStatusInfo.exposeUserName : null, (66977791 & 512) != 0 ? bizEnterStatusInfo.lastExposeId : null, (66977791 & 1024) != 0 ? bizEnterStatusInfo.lastExposeMsgId : null, (66977791 & 2048) != 0 ? bizEnterStatusInfo.lastExposeMid : null, (66977791 & 4096) != 0 ? bizEnterStatusInfo.sessionId : null, (66977791 & 8192) != 0 ? bizEnterStatusInfo.enterTime : null, (66977791 & 16384) != 0 ? bizEnterStatusInfo.netType : null, (66977791 & 32768) != 0 ? bizEnterStatusInfo.isHeadsetOn : null, (66977791 & 65536) != 0 ? bizEnterStatusInfo.redDotReportItem : null, (66977791 & 131072) != 0 ? bizEnterStatusInfo.createEngineGroup : true, (66977791 & 262144) != 0 ? bizEnterStatusInfo.createEngine : null, (66977791 & 524288) != 0 ? bizEnterStatusInfo.startOpenTime : null, (66977791 & 1048576) != 0 ? bizEnterStatusInfo.endOnEnterTime : null, (66977791 & 2097152) != 0 ? bizEnterStatusInfo.startCreateEngineGroupTime : null, (66977791 & 4194304) != 0 ? bizEnterStatusInfo.startCreateEngineTime : null, (66977791 & 8388608) != 0 ? bizEnterStatusInfo.startShowFlutterPageTime : null, (66977791 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? bizEnterStatusInfo.firstGroupMsgCount : null, (66977791 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? bizEnterStatusInfo.reddotReportInfo : null) : null;
        this.f9376h = true;
        kotlinx.coroutines.l.d(this.f9373e, null, null, new x1(null), 3, null);
    }

    public final boolean da() {
        cv.w0 w0Var = cv.w0.f206343a;
        int i16 = cv.w0.f206347e;
        return (i16 == 1 || i16 != 0) && ((Boolean) ((oh5.n) this.f9378m).getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fa() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: av.a2.fa():void");
    }

    public boolean ga(Context context, Intent intent) {
        p3 p3VarP;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - this.f9385t);
        String str = this.f9372d;
        if (jAbs < 1000) {
            ql3.f.INSTANCE.t(1971L, 7L, 1L);
            m2.j(str, "openBizTimeLineWithFlutter click in 1000ms", null);
            return false;
        }
        if (this.f9374f != null) {
            m2.j(str, "current job not finish, return (lastClickTime=" + this.f9385t + "  current=" + jCurrentTimeMillis + ')', null);
            return false;
        }
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262068w);
        xi1.j jVar = xi1.j.f424004a;
        q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga();
        if (q3VarGa != null && (p3VarP = q3VarGa.p("officialaccounts")) != null) {
            p3VarP.f2(2048);
            q3VarGa.Y(p3VarP, p3VarP.l1());
        }
        this.f9385t = jCurrentTimeMillis;
        this.f9374f = kotlinx.coroutines.l.d(this.f9373e, null, null, new p1(jCurrentTimeMillis, intent, this, context, null), 3, null);
        return true;
    }

    public boolean ma() {
        if (da()) {
            a3 a3Var = a3.f206169a;
            if (!a3.f206174f) {
                return false;
            }
        }
        cv.w0 w0Var = cv.w0.f206343a;
        int i16 = cv.w0.f206346d;
        return (i16 == 1 || i16 != 0) && ((Boolean) ((oh5.n) this.f9377i).getValue()).booleanValue();
    }

    public boolean sa() {
        boolean z16 = da() && a3.f206174f && ma();
        synchronized (a3.f206169a) {
            if (a3.f206175g == null) {
                oh5.g gVar = a3.f206170b;
                boolean zI = ((r4) ((oh5.n) gVar).getValue()).i("openAff", false);
                ((r4) ((oh5.n) gVar).getValue()).C("openAff", z16);
                if (zI == z16 || !z16) {
                    a3.f206175g = Boolean.FALSE;
                } else {
                    m2.j("MicroMsg.FlutterBizMsgBridge", "resetData", null);
                    a3.f206175g = Boolean.TRUE;
                }
            }
        }
        return z16;
    }

    public boolean ya(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new w1(i16, context, null), 3, null);
        return true;
    }
}
