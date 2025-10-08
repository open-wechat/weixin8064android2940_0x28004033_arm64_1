package gu;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.BypCommonBizEcsBrandServiceNotifyEvent;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.pigeon.biz_base.BizEnterStatusInfo;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.wechat.aff.brand_service.u;
import gu.g2;
import gu.r;
import gu.u1;
import kotlin.jvm.internal.o;

@cv4.b(dependencies = {j4.class})
/* loaded from: classes12.dex */
public final class g2 extends bv4.w implements iu.j {

    /* renamed from: f */
    public kotlinx.coroutines.q2 f255920f;

    /* renamed from: g */
    public bd0.p1 f255921g;

    /* renamed from: h */
    public boolean f255922h;

    /* renamed from: i */
    public bd0.p1 f255923i;

    /* renamed from: m */
    public boolean f255924m;

    /* renamed from: n */
    public IListener f255925n;

    /* renamed from: t */
    public long f255931t;

    /* renamed from: d */
    public final String f255918d = "MicroMsg.FlutterBrandServiceFeatureService";

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f255919e = kotlinx.coroutines.y0.b();

    /* renamed from: o */
    public final oh5.g f255926o = oh5.h.a(new p1(this));

    /* renamed from: p */
    public final oh5.g f255927p = oh5.h.a(new n1(this));

    /* renamed from: q */
    public final oh5.g f255928q = oh5.h.a(e2.f255899d);

    /* renamed from: r */
    public final oh5.g f255929r = oh5.h.a(t1.f256053d);

    /* renamed from: s */
    public final long f255930s = 15000;

    /* JADX WARN: Removed duplicated region for block: B:130:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aa(java.util.Map r45, java.lang.String r46, kotlin.coroutines.Continuation r47) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.g2.aa(java.util.Map, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void da(android.content.Context r24, gf5.x5 r25) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.g2.da(android.content.Context, gf5.x5):void");
    }

    public boolean fa(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        return !xn.a.b(xu.a.f427629b, userName);
    }

    public void ga() {
        if (sa()) {
            f0.f255902a.a("mainCellExpose");
            boolean zSa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).sa();
            if ((!this.f255922h && !zSa) || (!zSa && ((Boolean) ((oh5.n) this.f255927p).getValue()).booleanValue())) {
                g0.f255915b = true;
                BizEnterStatusInfo bizEnterStatusInfo = g0.f255914a;
                g0.f255914a = bizEnterStatusInfo != null ? bizEnterStatusInfo.copy((66977791 & 1) != 0 ? bizEnterStatusInfo.enterSource : null, (66977791 & 2) != 0 ? bizEnterStatusInfo.openArticleFromScene : null, (66977791 & 4) != 0 ? bizEnterStatusInfo.isTeenMode : null, (66977791 & 8) != 0 ? bizEnterStatusInfo.redDotCount : null, (66977791 & 16) != 0 ? bizEnterStatusInfo.pos : null, (66977791 & 32) != 0 ? bizEnterStatusInfo.finderLiveRedDotType : null, (66977791 & 64) != 0 ? bizEnterStatusInfo.finderFeedExportId : null, (66977791 & 128) != 0 ? bizEnterStatusInfo.exposeMsgType : null, (66977791 & 256) != 0 ? bizEnterStatusInfo.exposeUserName : null, (66977791 & 512) != 0 ? bizEnterStatusInfo.lastExposeId : null, (66977791 & 1024) != 0 ? bizEnterStatusInfo.lastExposeMsgId : null, (66977791 & 2048) != 0 ? bizEnterStatusInfo.lastExposeMid : null, (66977791 & 4096) != 0 ? bizEnterStatusInfo.sessionId : null, (66977791 & 8192) != 0 ? bizEnterStatusInfo.enterTime : null, (66977791 & 16384) != 0 ? bizEnterStatusInfo.netType : null, (66977791 & 32768) != 0 ? bizEnterStatusInfo.isHeadsetOn : null, (66977791 & 65536) != 0 ? bizEnterStatusInfo.redDotReportItem : null, (66977791 & 131072) != 0 ? bizEnterStatusInfo.createEngineGroup : Boolean.TRUE, (66977791 & 262144) != 0 ? bizEnterStatusInfo.createEngine : null, (66977791 & 524288) != 0 ? bizEnterStatusInfo.startOpenTime : null, (66977791 & 1048576) != 0 ? bizEnterStatusInfo.endOnEnterTime : null, (66977791 & 2097152) != 0 ? bizEnterStatusInfo.startCreateEngineGroupTime : null, (66977791 & 4194304) != 0 ? bizEnterStatusInfo.startCreateEngineTime : null, (66977791 & 8388608) != 0 ? bizEnterStatusInfo.startShowFlutterPageTime : null, (66977791 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? bizEnterStatusInfo.firstGroupMsgCount : null, (66977791 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? bizEnterStatusInfo.reddotReportInfo : null) : null;
                this.f255922h = true;
                kotlinx.coroutines.l.d(this.f255919e, null, null, new x1(null), 3, null);
            }
            oh5.g gVar = lu.e.f300530a;
            if (((Boolean) ((oh5.n) lu.e.f300530a).getValue()).booleanValue()) {
                ah0.v.V(new y1(this));
            }
        }
    }

    public boolean ma(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - this.f255931t);
        String str = this.f255918d;
        if (jAbs < 1000) {
            ql3.f.INSTANCE.t(2053L, 7L, 1L);
            com.tencent.mm.sdk.platformtools.m2.j(str, "openBrandServiceTimeLineWithFlutter click in 1000ms", null);
            return false;
        }
        if (this.f255920f == null) {
            this.f255931t = jCurrentTimeMillis;
            this.f255920f = kotlinx.coroutines.l.d(this.f255919e, null, null, new c2(jCurrentTimeMillis, intent, this, context, null), 3, null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "current job not finish, return (lastClickTime=" + this.f255931t + "  current=" + jCurrentTimeMillis + ')', null);
        return false;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        com.tencent.mm.sdk.platformtools.m2.j(this.f255918d, "[BRS] FlutterBrandEcsFeatureService onAccountInitialized", null);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<BypCommonBizEcsBrandServiceNotifyEvent> iListener = new IListener<BypCommonBizEcsBrandServiceNotifyEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsFeatureService$onAccountInitialized$1
            {
                this.__eventId = -210338515;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BypCommonBizEcsBrandServiceNotifyEvent event = (BypCommonBizEcsBrandServiceNotifyEvent) iEvent;
                o.g(event, "event");
                g2 g2Var = this.f62084d;
                m2.j(g2Var.f255918d, "[BRS] receive reliable notify", null);
                if (r.f256012a.f()) {
                    u.f202671b.m(u1.f256060a);
                    return true;
                }
                m2.s(g2Var.f255918d, "openFlutterBrandServiceTimeLine is false, return", null);
                return true;
            }
        };
        this.f255925n = iListener;
        iListener.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        com.tencent.mm.sdk.platformtools.m2.j(this.f255918d, "[BRS] FlutterBrandEcsFeatureService onAccountReleased", null);
        IListener iListener = this.f255925n;
        if (iListener != null) {
            iListener.dead();
        }
        this.f255925n = null;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        t6 t6Var = (t6) ((j4) bv4.n0.c(j4.class));
        t6Var.Ia("MagicEcsTimeline", z1.f256087a);
        t6Var.Ia("MagicEcsTimelineSubscribe", a2.f255862a);
    }

    public boolean sa() {
        boolean zE = r.f256012a.e();
        synchronized (cv.n2.f206282a) {
            if (cv.n2.f206289h == null) {
                oh5.g gVar = cv.n2.f206283b;
                boolean zI = ((r4) ((oh5.n) gVar).getValue()).i("enable_brand_service_timeline", false);
                ((r4) ((oh5.n) gVar).getValue()).C("enable_brand_service_timeline", zE);
                if (zI == zE || !zE) {
                    cv.n2.f206289h = Boolean.FALSE;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterBrandServiceBridge", "resetData", null);
                    cv.n2.f206289h = Boolean.TRUE;
                }
            }
        }
        return zE;
    }
}
