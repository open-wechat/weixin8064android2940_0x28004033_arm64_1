package com.tencent.mm.plugin.ai.data.business.trigger;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.EnterFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.events.QuitFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.mmdata.rpt.AiWeixinGpsInfoStruct;
import com.tencent.mm.autogen.mmdata.rpt.CalendarStatisticsStruct;
import com.tencent.mm.autogen.mmdata.rpt.FindFriendsEntryRedDotStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.f20;
import dl.ip;
import dz0.w6;
import h90.e1;
import i90.w0;
import iw1.f0;
import pa0.z2;
import pp2.f5;
import v52.p3;
import vj.q8;
import wa0.h0;
import x01.m;
import xa0.g0;

/* loaded from: classes9.dex */
public class e implements h {

    /* renamed from: a */
    public String f70295a;

    /* renamed from: b */
    public String f70296b;

    /* renamed from: c */
    public String f70297c;

    /* renamed from: d */
    public final IListener f70298d;

    /* renamed from: e */
    public final IListener f70299e;

    public e() {
        final b0 b0Var = b0.f50648d;
        this.f70298d = new IListener<QuitFindMoreFriendsUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.ai.data.business.trigger.FindMoreFriendsUIReporter$1
            {
                this.__eventId = -971114274;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent = (QuitFindMoreFriendsUIEvent) iEvent;
                try {
                    e.c(this.f70286d, quitFindMoreFriendsUIEvent);
                    int iO = x8.O(quitFindMoreFriendsUIEvent.f51987g.f213174b, -1);
                    if (iO <= -1 || iO >= 255) {
                        ql3.f.INSTANCE.idkeyStat(1437L, 255L, 1L, false);
                    } else {
                        ql3.f.INSTANCE.idkeyStat(1437L, iO, 1L, false);
                    }
                    return false;
                } catch (Exception unused) {
                    return false;
                }
            }
        };
        this.f70299e = new IListener<EnterFindMoreFriendsUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.ai.data.business.trigger.FindMoreFriendsUIReporter$2
            {
                this.__eventId = 281608775;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                e eVar = this.f70287d;
                try {
                    eVar.f70295a = x01.b.a().b("FinderEntrance");
                    eVar.f70296b = x01.b.a().b("FinderLiveEntrance");
                    eVar.f70297c = x01.b.a().b("NewLife.Entrance");
                    e.d(eVar);
                } catch (Exception e16) {
                    m2.n("MicroMsg.FindMoreFriendsUIReporter", e16, "enter ui but finder reddot json error", new Object[0]);
                }
                return false;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(e eVar, QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent) {
        eVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int[] iArrAa = quitFindMoreFriendsUIEvent.f51987g.f213177e;
        if ((iArrAa == null || iArrAa.length <= 0) != false) {
            iArrAa = x01.f.fa().aa();
        }
        StringBuffer stringBuffer = new StringBuffer();
        ip ipVar = quitFindMoreFriendsUIEvent.f51987g;
        stringBuffer.append(ipVar.f213173a);
        stringBuffer.append(",2,");
        stringBuffer.append(ipVar.f213174b);
        stringBuffer.append(",");
        stringBuffer.append(ipVar.f213175c);
        stringBuffer.append(",");
        stringBuffer.append(ipVar.f213176d);
        stringBuffer.append(",");
        stringBuffer.append(ipVar.f213176d - ipVar.f213175c);
        stringBuffer.append(",");
        int i16 = 0;
        while (true) {
            if (i16 >= iArrAa.length) {
                break;
            }
            if (i16 == 12) {
                ((w6) ((f5) n0.c(f5.class))).getClass();
                if (p3.f378610a.f()) {
                    int i17 = iArrAa[i16];
                    stringBuffer.append(i17 != 0 ? i17 : 2);
                    stringBuffer.append(",");
                } else {
                    stringBuffer.append("-1,");
                }
            } else {
                int i18 = iArrAa[i16];
                stringBuffer.append(i18 != 0 ? i18 : 2);
                stringBuffer.append(",");
            }
            i16++;
        }
        FindFriendsEntryRedDotStruct findFriendsEntryRedDotStruct = new FindFriendsEntryRedDotStruct(stringBuffer.toString());
        findFriendsEntryRedDotStruct.f53594x = findFriendsEntryRedDotStruct.b("Reserved2", "", true);
        findFriendsEntryRedDotStruct.f53595y = findFriendsEntryRedDotStruct.b("Reserved3", "", true);
        f20 f20Var = (f20) x01.f.fa().f419126f.get(2);
        findFriendsEntryRedDotStruct.f53596z = findFriendsEntryRedDotStruct.b("FindFriendsTab", f20Var == null ? "" : String.format("{\"tabId\":%d;\"redDot\":%d;\"unread\":%d}", Integer.valueOf(f20Var.f212778a), Integer.valueOf(f20Var.f212779b ? 1 : 0), Integer.valueOf(f20Var.f212780c)), true);
        if (x8.D0("1", findFriendsEntryRedDotStruct.f53591u) && x8.K0(eVar.f70295a)) {
            eVar.f70295a = x01.b.a().b("FinderEntrance");
        }
        if (x8.D0("1", findFriendsEntryRedDotStruct.f53592v) && x8.K0(eVar.f70296b)) {
            eVar.f70296b = x01.b.a().b("FinderLiveEntrance");
        }
        if (x8.K0(eVar.f70297c)) {
            eVar.f70297c = x01.b.a().b("NewLife.Entrance");
        }
        findFriendsEntryRedDotStruct.A = findFriendsEntryRedDotStruct.b("FinderJson", eVar.f70295a, true);
        findFriendsEntryRedDotStruct.B = findFriendsEntryRedDotStruct.b("FinderLiveJson", eVar.f70296b, true);
        findFriendsEntryRedDotStruct.C = findFriendsEntryRedDotStruct.b("SessionId", ((by1.g) ((f0) n0.c(f0.class))).ya(), true);
        findFriendsEntryRedDotStruct.D = findFriendsEntryRedDotStruct.b("IsShowFinderEntrance", x01.b.a().c() ? "1" : "0", true);
        x01.b.a().getClass();
        findFriendsEntryRedDotStruct.E = findFriendsEntryRedDotStruct.b("IsShowFinderRedDot", ((w6) ((f5) n0.c(f5.class))).ke().f0() ? "1" : "0", true);
        findFriendsEntryRedDotStruct.F = findFriendsEntryRedDotStruct.b("IsShowFinderLiveEntrance", x01.b.a().d() ? "1" : "0", true);
        x01.b.a().getClass();
        findFriendsEntryRedDotStruct.G = findFriendsEntryRedDotStruct.b("IsShowFinderLiveRedDot", ((w6) ((f5) n0.c(f5.class))).ke().H() ? "1" : "0", true);
        findFriendsEntryRedDotStruct.f53573J = findFriendsEntryRedDotStruct.b("k1kNewLifeRedDotJson", eVar.f70297c, true);
        x01.b.a().getClass();
        findFriendsEntryRedDotStruct.H = findFriendsEntryRedDotStruct.b("IsShowBrowseEntrance", ((h0) ((g0) n0.c(g0.class))).ma() ? "1" : "0", true);
        x01.b.a().getClass();
        findFriendsEntryRedDotStruct.I = findFriendsEntryRedDotStruct.b("IsShowBrowseRedDot", ((e1) ((w0) n0.c(w0.class))).fa() ? "1" : "0", true);
        x01.b.a().getClass();
        findFriendsEntryRedDotStruct.K = findFriendsEntryRedDotStruct.b("IsShowTingEntrance", ((z2) ((q8) n0.c(q8.class))).Na() ? "1" : "0", true);
        x01.b.a().getClass();
        findFriendsEntryRedDotStruct.L = findFriendsEntryRedDotStruct.b("IsShowTingRedDot", ((z2) ((q8) n0.c(q8.class))).ga() ? "1" : "0", true);
        findFriendsEntryRedDotStruct.M = x01.f.fa().f419124d;
        findFriendsEntryRedDotStruct.N = x01.f.fa().da();
        findFriendsEntryRedDotStruct.O = w4.f(a3.f181960a);
        findFriendsEntryRedDotStruct.P = x01.a.b();
        a11.b bVarAa = a11.b.aa();
        bVarAa.requireAccountInitialized();
        findFriendsEntryRedDotStruct.T = bVarAa.f426d.a() == null ? 0 : r2.getInt("last_m7_step_count", 0);
        a11.b bVarAa2 = a11.b.aa();
        bVarAa2.requireAccountInitialized();
        findFriendsEntryRedDotStruct.U = bVarAa2.f426d.a() != null ? r2.getInt("last_hk_step_count", 0) : 0;
        AiWeixinGpsInfoStruct aiWeixinGpsInfoStruct = m.aa().f419140f;
        if (aiWeixinGpsInfoStruct != null) {
            findFriendsEntryRedDotStruct.Q = findFriendsEntryRedDotStruct.b("MagicNumA", aiWeixinGpsInfoStruct.f52375g, true);
            findFriendsEntryRedDotStruct.R = findFriendsEntryRedDotStruct.b("MagicNumB", aiWeixinGpsInfoStruct.f52376h, true);
            findFriendsEntryRedDotStruct.S = aiWeixinGpsInfoStruct.f52373e;
        }
        findFriendsEntryRedDotStruct.k();
        eVar.f70296b = "";
        eVar.f70295a = "";
        m2.j("MicroMsg.FindMoreFriendsUIReporter", "report find friend entry [%d %d] network[%d]", Long.valueOf(findFriendsEntryRedDotStruct.M), Long.valueOf(findFriendsEntryRedDotStruct.N), Integer.valueOf(findFriendsEntryRedDotStruct.O));
        m2.j("MicroMsg.FindMoreFriendsUIReporter", "report find friend cost[%d] [%s]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), findFriendsEntryRedDotStruct.n());
    }

    public static void d(e eVar) {
        eVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a11.b bVarAa = a11.b.aa();
        bVarAa.requireAccountInitialized();
        CalendarStatisticsStruct calendarStatisticsStructB = bVarAa.f426d.b("calendar_statistics_discover");
        if (calendarStatisticsStructB.f52779e == 0) {
            calendarStatisticsStructB.f52779e = System.currentTimeMillis();
        }
        calendarStatisticsStructB.f52781g++;
        a11.b bVarAa2 = a11.b.aa();
        bVarAa2.requireAccountInitialized();
        bVarAa2.f426d.d("calendar_statistics_discover", calendarStatisticsStructB);
        m2.j("MicroMsg.FindMoreFriendsUIReporter", "noteFindMoreFriendsUIInfo struct[%s] cost[%d]", calendarStatisticsStructB.m(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    @Override // com.tencent.mm.plugin.ai.data.business.trigger.h
    public void a() {
        this.f70298d.alive();
        this.f70299e.alive();
    }

    @Override // com.tencent.mm.plugin.ai.data.business.trigger.h
    public void b() {
        this.f70298d.dead();
        this.f70299e.dead();
    }
}
