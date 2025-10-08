package com.tencent.mm.plugin.ai.data.business.trigger;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.EnterFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.QuitFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.mmdata.rpt.CalendarStatisticsStruct;
import com.tencent.mm.autogen.mmdata.rpt.KvEnterSessionStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import pp2.f5;
import wq4.kr2;

/* loaded from: classes9.dex */
public class g implements h {

    /* renamed from: a */
    public HashSet f70302a = null;

    /* renamed from: b */
    public HashSet f70303b = null;

    /* renamed from: c */
    public boolean f70304c = false;

    /* renamed from: d */
    public long f70305d = 300000;

    /* renamed from: e */
    public long f70306e = 0;

    /* renamed from: f */
    public final IListener f70307f;

    /* renamed from: g */
    public final IListener f70308g;

    /* renamed from: h */
    public final IListener f70309h;

    /* renamed from: i */
    public final IListener f70310i;

    public g() {
        final b0 b0Var = b0.f50648d;
        this.f70307f = new IListener<QuitFindMoreFriendsUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.ai.data.business.trigger.FinderTrigger$1
            {
                this.__eventId = -971114274;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                try {
                    g.c(this.f70288d, (QuitFindMoreFriendsUIEvent) iEvent);
                } catch (Exception e16) {
                    m2.n("MicroMsg.FinderTrigger", e16, "", new Object[0]);
                }
                return false;
            }
        };
        this.f70308g = new IListener<EnterFindMoreFriendsUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.ai.data.business.trigger.FinderTrigger$2
            {
                this.__eventId = 281608775;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                try {
                    g.d(this.f70289d, (EnterFindMoreFriendsUIEvent) iEvent);
                } catch (Exception e16) {
                    m2.n("MicroMsg.FinderTrigger", e16, "", new Object[0]);
                }
                return false;
            }
        };
        this.f70309h = new FinderTrigger$3(this, b0Var);
        this.f70310i = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.ai.data.business.trigger.FinderTrigger$4
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                this.f70291d.g();
                return false;
            }
        };
        g();
    }

    public static void c(g gVar, QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent) {
        gVar.getClass();
        KvEnterSessionStruct kvEnterSessionStruct = new KvEnterSessionStruct();
        kvEnterSessionStruct.f55717d = kvEnterSessionStruct.b("Sessionid", quitFindMoreFriendsUIEvent.f51987g.f213174b, true);
        kvEnterSessionStruct.f55718e = quitFindMoreFriendsUIEvent.f51987g.f213176d;
        kr2 kr2VarG0 = ((w6) ((f5) n0.c(f5.class))).ke().G0("FinderEntrance");
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderEntrance");
        if (raVarI0 != null) {
            kvEnterSessionStruct.f55721h = kvEnterSessionStruct.b("RedDotTipsID", raVarI0.field_tipsId, true);
            kvEnterSessionStruct.f55719f = raVarI0.field_ctrInfo.f404135e;
        }
        if (kr2VarG0 != null) {
            kvEnterSessionStruct.f55720g = kr2VarG0.f403372d;
        }
        kvEnterSessionStruct.k();
        m2.j("MicroMsg.FinderTrigger", "reportFinderRedDotInfo [%s]", kvEnterSessionStruct.n());
    }

    public static void d(g gVar, EnterFindMoreFriendsUIEvent enterFindMoreFriendsUIEvent) {
        gVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a11.b bVarAa = a11.b.aa();
        bVarAa.requireAccountInitialized();
        CalendarStatisticsStruct calendarStatisticsStructB = bVarAa.f426d.b("calendar_statistics_finder");
        x01.b.a().getClass();
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderEntrance");
        if (raVarI0 != null) {
            if (!x8.D0(raVarI0.field_tipsId, calendarStatisticsStructB.f52783i)) {
                calendarStatisticsStructB.f52783i = calendarStatisticsStructB.b("lastTipsId", raVarI0.field_tipsId, true);
                calendarStatisticsStructB.f52784j++;
            }
            x01.b.a().getClass();
            if (((w6) ((f5) n0.c(f5.class))).gc(raVarI0, "FinderEntrance") != null) {
                calendarStatisticsStructB.f52781g++;
                if (calendarStatisticsStructB.f52779e == 0) {
                    calendarStatisticsStructB.f52779e = System.currentTimeMillis();
                    calendarStatisticsStructB.f52780f = raVarI0.field_ctrInfo.f404135e;
                }
            }
        }
        a11.b bVarAa2 = a11.b.aa();
        bVarAa2.requireAccountInitialized();
        bVarAa2.f426d.d("calendar_statistics_finder", calendarStatisticsStructB);
        m2.j("MicroMsg.FinderTrigger", "noteFinderRedDotExposeInfo info[%s] cost[%d]", calendarStatisticsStructB.n(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public static void e(g gVar, String str) {
        String[] strArrSplit;
        gVar.getClass();
        if (x8.K0(str) || (strArrSplit = str.split(",")) == null || strArrSplit.length < 5) {
            return;
        }
        String str2 = strArrSplit[1];
        String str3 = strArrSplit[6];
        if ("All".equals(str2)) {
            long jU = x8.U(strArrSplit[3], 0L) / 1000;
            long jU2 = x8.U(strArrSplit[4], 0L) / 1000;
            SystemClock.elapsedRealtime();
            long j16 = jU2 - jU;
            a11.b bVarAa = a11.b.aa();
            bVarAa.requireAccountInitialized();
            bVarAa.f426d.c("last_enter_finder_time", jU);
            a11.b bVarAa2 = a11.b.aa();
            bVarAa2.requireAccountInitialized();
            bVarAa2.f426d.c("last_exit_finder_time", jU2);
            a11.b bVarAa3 = a11.b.aa();
            bVarAa3.requireAccountInitialized();
            CalendarStatisticsStruct calendarStatisticsStructB = bVarAa3.f426d.b("calendar_statistics_finder");
            calendarStatisticsStructB.f52782h += j16;
            calendarStatisticsStructB.f52789o = calendarStatisticsStructB.b("stayTimeSecList", j16 + "#" + calendarStatisticsStructB.f52789o, true);
            StringBuilder sb6 = new StringBuilder("1#");
            sb6.append(calendarStatisticsStructB.f52790p);
            calendarStatisticsStructB.f52790p = calendarStatisticsStructB.b("vvCountList", sb6.toString(), true);
            a11.b bVarAa4 = a11.b.aa();
            bVarAa4.requireAccountInitialized();
            bVarAa4.f426d.d("calendar_statistics_finder", calendarStatisticsStructB);
            calendarStatisticsStructB.n();
            SystemClock.elapsedRealtime();
        }
        if ("143".equals(str3)) {
            "All".equals(str2);
        }
    }

    @Override // com.tencent.mm.plugin.ai.data.business.trigger.h
    public void a() {
        this.f70307f.alive();
        this.f70308g.alive();
        this.f70310i.alive();
        this.f70309h.alive();
    }

    @Override // com.tencent.mm.plugin.ai.data.business.trigger.h
    public void b() {
        this.f70307f.dead();
        this.f70308g.dead();
        this.f70310i.dead();
        this.f70309h.dead();
    }

    public final HashSet f(String str) {
        String[] strArrSplit;
        HashSet hashSet = new HashSet();
        if (!x8.K0(str) && (strArrSplit = str.split(",")) != null && strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                hashSet.add(str2);
            }
        }
        return hashSet;
    }

    public final void g() {
        this.f70302a = f(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_finder_ai_quit_scene, "", true));
        this.f70303b = f(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_finder_ai_enter_scene, "", true));
        this.f70304c = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_ai_tab_reddot, false);
        this.f70305d = ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_finder_ai_sync_freq, 300000L);
        this.f70306e = ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_finder_ai_send_hour_gap, 0L);
        ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_finder_ai_drop_reddot_time, 2000L);
        ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_finder_ai_deep_read_time, 60000L);
        m2.j("MicroMsg.FinderTrigger", "reset control tabRedDotControl[%b] quitControlMap[%s] enterControlMap[%s] finderSyncFreqControl[%d] lastFinderSendHourGap[%d]", Boolean.valueOf(this.f70304c), this.f70302a, this.f70303b, Long.valueOf(this.f70305d), Long.valueOf(this.f70306e));
    }
}
