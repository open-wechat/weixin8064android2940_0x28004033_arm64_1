package l52;

import android.os.SystemClock;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import fk2.p5;
import kotlinx.coroutines.h2;
import org.json.JSONException;
import pp2.f5;
import wq4.al2;
import xm2.o9;

/* loaded from: classes13.dex */
public final class l0 extends zh1.d0 {
    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        o0 o0Var = p1.L;
        b0 b0VarG2 = o0Var.a().G2();
        b0VarG2.b();
        o9 o9Var = b0VarG2.f295861a.f295940x;
        if (o9Var != null && o9Var.isPlaying()) {
            b0VarG2.d();
        }
        q0 q0Var = o0Var.a().f295939w;
        if (q0Var != null && q0Var.f295959h != null) {
            o0Var.a().S2(1);
        }
        o0Var.a().f87720d.M.f87677m = 14;
        o0Var.a().f87720d.f87647t = true;
        o0Var.a().w2();
        ia0.g0((ia0) d05.u.f207372a.e(f5.class).c(ia0.class), false, null, 2, null);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) throws JSONException {
        int i16;
        String string;
        int i17;
        al2 al2Var;
        al2 al2Var2;
        al2 al2Var3;
        q0 q0Var;
        FeedData feedData;
        String string2;
        b74.a s16;
        o0 o0Var = p1.L;
        o0Var.a().O2();
        int integer = 0;
        boolean zV2 = p1.V2(o0Var.a(), false, false, false, 7, null);
        if (zV2 && (q0Var = o0Var.a().f295939w) != null && (feedData = q0Var.f295959h) != null) {
            String str = v1.f296005a;
            p1 helper = o0Var.a();
            o9 o9Var = o0Var.a().f295940x;
            FinderThumbPlayerProxy finderThumbPlayerProxy = o9Var instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9Var : null;
            q0 q0Var2 = o0Var.a().f295939w;
            al2 al2Var4 = q0Var2 != null ? q0Var2.f295955d : null;
            kotlin.jvm.internal.o.g(helper, "helper");
            if (helper.F) {
                long currentPlayMs = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getCurrentPlayMs() : 0L;
                long videoDurationMs = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getVideoDurationMs() : 0L;
                int i18 = (int) ((videoDurationMs <= 0 ? 0.0f : currentPlayMs / videoDurationMs) * 100);
                if (finderThumbPlayerProxy != null && (s16 = finderThumbPlayerProxy.getS()) != null) {
                    s16.g();
                }
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[6];
                lVarArr[0] = new oh5.l("feed_id", ah0.v.t(feedData.getId()));
                lVarArr[1] = new oh5.l("curr_progress", Integer.valueOf(i18));
                String sessionBuffer = feedData.getSessionBuffer();
                if (sessionBuffer == null) {
                    sessionBuffer = "";
                }
                lVarArr[2] = new oh5.l("session_buffer", sessionBuffer);
                if (al2Var4 == null || (string2 = al2Var4.getString(1)) == null) {
                    string2 = "";
                }
                lVarArr[3] = new oh5.l("source_contextid", string2);
                lVarArr[4] = new oh5.l("source_commentscene", al2Var4 != null ? Integer.valueOf(al2Var4.getInteger(5)) : "");
                lVarArr[5] = new oh5.l("float_frame_sessionid", v1.f296005a);
                ((kq1.a) vVar).Qb("float_frame_feed_pause", null, ph5.c1.j(lVarArr), 1, true);
            }
        }
        b0 b0VarG2 = o0Var.a().G2();
        b0VarG2.getClass();
        p5 p5Var = p5.f230556a;
        al2 al2Var5 = new al2();
        p1 p1Var = b0VarG2.f295861a;
        q0 q0Var3 = p1Var.f295939w;
        al2Var5.set(1, (q0Var3 == null || (al2Var3 = q0Var3.f295955d) == null) ? null : al2Var3.getString(1));
        q0 q0Var4 = p1Var.f295939w;
        if (q0Var4 == null || (al2Var2 = q0Var4.f295955d) == null) {
            i16 = 2;
            string = null;
        } else {
            i16 = 2;
            string = al2Var2.getString(2);
        }
        al2Var5.set(i16, string);
        q0 q0Var5 = p1Var.f295939w;
        if (q0Var5 == null || (al2Var = q0Var5.f295955d) == null) {
            i17 = 5;
        } else {
            i17 = 5;
            integer = al2Var.getInteger(5);
        }
        al2Var5.set(i17, Integer.valueOf(integer));
        String str2 = zV2 ? "button_pause_play_by_float_frame" : "button_goon_play_by_float_frame";
        lf0.g gVar = new lf0.g();
        String str3 = p1Var.C;
        b0VarG2.a(gVar, str3 != null ? str3 : "", p1Var.D);
        p5.e(p5Var, al2Var5, str2, 1, gVar, false, 16, null);
    }

    @Override // zh1.d0, zh1.c0
    public boolean N0(BallInfo ballInfo) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119140n6).getValue()).p()).intValue() != 1) {
            m2.j("FinderVideoPassive", "addMiniView: FINDER_PASSIVE_VIDEO_SWITCH is close", null);
            return true;
        }
        boolean zFa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa();
        if (!zFa) {
            p1.L.a().U2();
        }
        kotlinx.coroutines.l.d(h2.f293122d, null, kotlinx.coroutines.z0.UNDISPATCHED, new k0(zFa, null), 1, null);
        return true;
    }

    @Override // zh1.d0, zh1.c0
    public void b(BallInfo ballInfo) {
        p0 p0Var;
        p0 p0Var2;
        String string;
        al2 al2Var;
        String string2;
        al2 al2Var2;
        al2 al2Var3;
        p0 p0Var3;
        p0 p0Var4;
        FeedData feedData;
        BallInfo.BallButtonInfo ballButtonInfo;
        BallInfo.BallButtonInfo ballButtonInfo2;
        o0 o0Var = p1.L;
        o0Var.a().m2().setVideoMode((ballInfo == null || (ballButtonInfo2 = ballInfo.f87642o) == null || !ballButtonInfo2.f87665o) ? false : true);
        b0 b0VarG2 = o0Var.a().G2();
        o9 o9Var = o0Var.a().f295940x;
        boolean z16 = o9Var != null && o9Var.isPlaying();
        boolean z17 = (ballInfo == null || (ballButtonInfo = ballInfo.f87642o) == null || !ballButtonInfo.f87665o) ? false : true;
        p1 p1Var = b0VarG2.f295861a;
        q0 q0Var = p1Var.f295939w;
        long feedId = (q0Var == null || (feedData = q0Var.f295959h) == null) ? 0L : feedData.getFeedId();
        q0 q0Var2 = p1Var.f295939w;
        long jA = (q0Var2 == null || (p0Var4 = q0Var2.f295963l) == null) ? (q0Var2 == null || (p0Var = q0Var2.f295962k) == null) ? 0L : p0Var.a() : p0Var4.a();
        q0 q0Var3 = p1Var.f295939w;
        long jB = (q0Var3 == null || (p0Var3 = q0Var3.f295963l) == null) ? (q0Var3 == null || (p0Var2 = q0Var3.f295962k) == null) ? 0L : p0Var2.b() : p0Var3.b();
        q0 q0Var4 = p1Var.f295939w;
        if (q0Var4 != null) {
            q0Var4.f295963l = new p0(SystemClock.elapsedRealtime(), z16 ? 0L : SystemClock.elapsedRealtime(), 0L);
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[10];
        lVarArr[0] = new oh5.l("view_id", z17 ? "floatframe_look_button" : "floatframe_ting_button");
        String str = p1Var.C;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        lVarArr[1] = new oh5.l("float_frame_id", str);
        lVarArr[2] = new oh5.l("float_frame_create_type", String.valueOf(p1Var.D));
        lVarArr[3] = new oh5.l("real_play_time", Long.valueOf(jA));
        lVarArr[4] = new oh5.l("stay_time_ms", Long.valueOf(jB));
        lVarArr[5] = new oh5.l(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, "1");
        q0 q0Var5 = p1Var.f295939w;
        if (q0Var5 == null || (al2Var3 = q0Var5.f295955d) == null || (string = al2Var3.getString(1)) == null) {
            string = "";
        }
        lVarArr[6] = new oh5.l("source_contextid", string);
        q0 q0Var6 = p1Var.f295939w;
        lVarArr[7] = new oh5.l("source_commentscene", (q0Var6 == null || (al2Var2 = q0Var6.f295955d) == null) ? "" : Integer.valueOf(al2Var2.getInteger(5)));
        q0 q0Var7 = p1Var.f295939w;
        if (q0Var7 != null && (al2Var = q0Var7.f295955d) != null && (string2 = al2Var.getString(2)) != null) {
            str2 = string2;
        }
        lVarArr[8] = new oh5.l("source_tabcontextid", str2);
        lVarArr[9] = new oh5.l("feed_id", ah0.v.t(feedId));
        ((kq1.a) vVar).hc("view_clk", null, ph5.c1.j(lVarArr), 25496);
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        FeedData feedData;
        p0 p0Var;
        o0 o0Var = p1.L;
        q0 q0Var = o0Var.a().H;
        long j16 = (q0Var == null || (p0Var = q0Var.f295962k) == null) ? 0L : p0Var.f295935a;
        long jElapsedRealtime = j16 != 0 ? SystemClock.elapsedRealtime() - j16 : 0L;
        q0 q0Var2 = o0Var.a().H;
        if (q0Var2 != null && (feedData = q0Var2.f295959h) != null) {
            feedData.getFeedId();
        }
        m2.j("FinderVideoPassive", "onFloatBallInfoRemoved: ballInfo=" + ballInfo + " stayTimeMs:" + jElapsedRealtime, null);
        boolean z16 = true;
        if (ballInfo != null && ballInfo.f87634d == 32) {
            o0Var.a().G2().c();
            o0Var.a().w2();
            o0Var.a().H = null;
            ri2.a aVar = ri2.a.f346303a;
            if (ri2.a.f346310h) {
                ri2.a.f346310h = false;
                int i16 = ri2.a.f346308f - 1;
                ri2.a.f346308f = i16;
                if (i16 <= 0) {
                    ri2.a.f346308f = 0;
                    aVar.b(false, false);
                } else {
                    z16 = false;
                }
                if (z16) {
                    return;
                }
                aVar.e();
            }
        }
    }
}
