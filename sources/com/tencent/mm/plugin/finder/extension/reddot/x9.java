package com.tencent.mm.plugin.finder.extension.reddot;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.EnterFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.events.FinderRedDotEraseEvent;
import com.tencent.mm.autogen.events.QuitFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderReddotExposeStrategyStruct;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.thumbplayer.api.TPOptionalID;
import dl.wc;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import urgen.ur_C563.UR_379F;
import wq4.kr2;
import wq4.q10;

/* loaded from: classes9.dex */
public class x9 {

    /* renamed from: a */
    public final FinderReddotExposeStrategyStruct f100218a = new FinderReddotExposeStrategyStruct();

    /* renamed from: b */
    public final IListener f100219b;

    /* renamed from: c */
    public final IListener f100220c;

    /* renamed from: d */
    public final List f100221d;

    public x9() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f100219b = new IListener<EnterFindMoreFriendsUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.extension.reddot.FinderRedDotTrigger$1
            {
                this.__eventId = 281608775;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EnterFindMoreFriendsUIEvent enterFindMoreFriendsUIEvent = (EnterFindMoreFriendsUIEvent) iEvent;
                x9 x9Var = this.f99555d;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (enterFindMoreFriendsUIEvent != null && enterFindMoreFriendsUIEvent.f51456g != null) {
                    try {
                        x9.a(x9Var, "FinderEntrance");
                        x9.a(x9Var, "NearbyEntrance");
                        x9.a(x9Var, "FinderLiveEntrance");
                        x9.a(x9Var, "FinderMentionEntrance");
                        if (f60.b0.f226066f) {
                            x9.a(x9Var, "NewLife.Entrance");
                        }
                        boolean zB = x9.b(x9Var, "FinderEntrance") | false | x9.b(x9Var, "NearbyEntrance") | x9.b(x9Var, "FinderLiveEntrance") | x9.c(x9Var, "FinderEntrance") | x9.c(x9Var, "NearbyEntrance") | x9.c(x9Var, "FinderLiveEntrance");
                        y9 y9Var = y9.Enter;
                        if (zB) {
                            ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.e(289389053, 10);
                            x9Var.l(y9Var, "finder sync");
                        }
                        boolean zB2 = x9.b(x9Var, "NewLife.Entrance");
                        boolean zC = x9.c(x9Var, "NewLife.Entrance");
                        if (zB2 || zC) {
                            x9.d(x9Var, y9Var);
                        }
                        String[] strArr = {"Search.Entrance", "Search.MentionEntrance"};
                        for (int i16 = 0; i16 < 2; i16++) {
                            String str = strArr[i16];
                            if (((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Ka(str)) {
                                x9.a(x9Var, str);
                            }
                            if (x9.b(x9Var, str) || x9.c(x9Var, str)) {
                                x9.e(x9Var, y9Var, str);
                            }
                        }
                        if (((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).Na()) {
                            String[] strArr2 = {"Listen.Entrance", "Listen.MentionEntrance"};
                            int i17 = 0;
                            boolean z17 = false;
                            for (int i18 = 2; i17 < i18; i18 = 2) {
                                String str2 = strArr2[i17];
                                if (((pa0.a4) ((vj.f9) bv4.n0.c(vj.f9.class))).fa(str2)) {
                                    x9.a(x9Var, str2);
                                }
                                z17 = x9.c(x9Var, str2) || z17;
                                i17++;
                            }
                            if (z17) {
                                x9.f(x9Var, y9Var);
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderRedDotTrigger", "Finder Reddot Trigger handle enter event cost[%d] needSync[%b] needSyncNewLifeByColdTimeExpired[%b] needSyncNewLifeByExposeLimit[%b]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Boolean.valueOf(zB), Boolean.valueOf(zB2), Boolean.valueOf(zC));
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FinderRedDotTrigger", e16, "", new Object[0]);
                    }
                }
                return false;
            }
        };
        this.f100220c = new IListener<QuitFindMoreFriendsUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.extension.reddot.FinderRedDotTrigger$2
            {
                this.__eventId = -971114274;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent = (QuitFindMoreFriendsUIEvent) iEvent;
                x9 x9Var = this.f99556d;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (quitFindMoreFriendsUIEvent != null && quitFindMoreFriendsUIEvent.f51987g != null) {
                    try {
                        boolean z17 = true;
                        boolean z18 = x9.g(x9Var, quitFindMoreFriendsUIEvent, "FinderEntrance", TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER) || x9.h(x9Var, quitFindMoreFriendsUIEvent, "FinderEntrance", TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER);
                        boolean z19 = x9.g(x9Var, quitFindMoreFriendsUIEvent, "NearbyEntrance", 150) || x9.h(x9Var, quitFindMoreFriendsUIEvent, "NearbyEntrance", 150);
                        boolean z26 = x9.g(x9Var, quitFindMoreFriendsUIEvent, "FinderLiveEntrance", 152) || x9.h(x9Var, quitFindMoreFriendsUIEvent, "FinderLiveEntrance", 152);
                        y9 y9Var = y9.Quit;
                        if (z18 || z19 || z26) {
                            ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.e(289389053, 10);
                            x9Var.l(y9Var, "finder sync");
                        }
                        if (x9.g(x9Var, quitFindMoreFriendsUIEvent, "NewLife.Entrance", 126) || x9.h(x9Var, quitFindMoreFriendsUIEvent, "NewLife.Entrance", 126)) {
                            x9.d(x9Var, y9Var);
                        }
                        boolean z27 = x9.g(x9Var, quitFindMoreFriendsUIEvent, "Search.Entrance", 127) || x9.h(x9Var, quitFindMoreFriendsUIEvent, "Search.Entrance", 127);
                        boolean z28 = x9.g(x9Var, quitFindMoreFriendsUIEvent, "Search.MentionEntrance", 127) || x9.h(x9Var, quitFindMoreFriendsUIEvent, "Search.MentionEntrance", 127);
                        if (z27) {
                            x9.e(x9Var, y9Var, "Search.Entrance");
                        } else if (z28) {
                            x9.e(x9Var, y9Var, "Search.MentionEntrance");
                        }
                        if (!x9.g(x9Var, quitFindMoreFriendsUIEvent, "Listen.Entrance", 160) && !x9.h(x9Var, quitFindMoreFriendsUIEvent, "Listen.Entrance", 160)) {
                            z17 = false;
                        }
                        if (z17) {
                            x9.f(x9Var, y9Var);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FinderRedDotTrigger", e16, "", new Object[0]);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderRedDotTrigger", "Finder Reddot Trigger handle quit event cost[%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
                return false;
            }
        };
        this.f100221d = Arrays.asList("FinderEntrance", "NearbyEntrance", "FinderLiveEntrance");
    }

    public static void a(x9 x9Var, String str) {
        x9Var.getClass();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().S0(str);
    }

    public static boolean b(x9 x9Var, String str) {
        x9Var.getClass();
        boolean zL0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().l0(str);
        if (zL0) {
            x9Var.m(3, ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0(str));
        }
        return zL0 && (!x9Var.f100221d.contains(str) || !oc0.f120146a.x());
    }

    public static boolean c(x9 x9Var, String str) {
        boolean z16;
        x9Var.getClass();
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0(str);
        int i16 = x9Var.i(kr2VarG0);
        boolean z17 = false;
        if (i16 == 1) {
            x9Var.m(1, kr2VarG0);
            z16 = true;
        } else {
            z16 = false;
        }
        boolean z18 = (x9Var.f100221d.contains(str) && oc0.f120146a.x()) ? false : true;
        if (z16 && z18) {
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderRedDotTrigger", "checkRedDotExposeLimitWhenEnter \u6700\u7ec8\u662f\u5426\u53d1\u8d77sync=%s, path=%s, strategy=%s, needSync=%s,enableSync(\u8fdb\u5165\u53d1\u73b0\u9875\u662f\u5426\u5141\u8bb8\u53d1\u8d77sync)=%s ", Boolean.valueOf(z17), str, Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z18));
        return z17;
    }

    public static void d(x9 x9Var, y9 y9Var) {
        x9Var.getClass();
        ft4.f fVarMa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ma();
        if (fVarMa != null) {
            fVarMa.v(new g60.k(null, 1002, 4, x9Var.k("NewLife.Entrance")));
        }
        x9Var.l(y9Var, "newlife sync");
    }

    public static void e(x9 x9Var, y9 y9Var, String str) {
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Ca(new tb0.k1(3002, x9Var.k(str), false, null));
        x9Var.l(y9Var, "web search sync");
    }

    public static void f(x9 x9Var, y9 y9Var) {
        x9Var.getClass();
        z84.c cVar = (z84.c) ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).f226803i.getValue();
        if (cVar.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingSyncExtension", "syncOnRedDotExposeReplace", null);
            u01.w0 w0VarA = cVar.a();
            if (w0VarA != null) {
                UR_379F.UR_0E0E(((u01.x0) w0VarA).getCppPointer(), 10);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingSyncExtension", "handleNotifySync no need do sync", null);
        }
        x9Var.l(y9Var, "ting sync");
    }

    public static boolean g(x9 x9Var, QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent, String str, int i16) {
        x9Var.getClass();
        int iO = com.tencent.mm.sdk.platformtools.x8.O(quitFindMoreFriendsUIEvent.f51987g.f213174b, -1);
        if (iO <= -1 || iO >= 255) {
            iO = -1;
        }
        if (iO <= -1 || iO == i16) {
            return false;
        }
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0(str);
        int i17 = x9Var.i(kr2VarG0);
        boolean z16 = (com.tencent.mm.sdk.platformtools.x8.D0("FinderEntrance", str) && oc0.f120146a.B() && ((s1) bv4.n0.c(s1.class)).f100104f) ? false : true;
        if (i17 == 2 && z16) {
            x9Var.m(2, kr2VarG0);
            x9Var.j(str);
        }
        if (i17 != 1 || !z16) {
            return false;
        }
        x9Var.m(100, kr2VarG0);
        x9Var.j(str);
        return x9Var.f100221d.contains(str) && oc0.f120146a.x();
    }

    public static boolean h(x9 x9Var, QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent, String str, int i16) {
        x9Var.getClass();
        int iO = com.tencent.mm.sdk.platformtools.x8.O(quitFindMoreFriendsUIEvent.f51987g.f213174b, -1);
        if (iO <= -1 || iO >= 255) {
            iO = -1;
        }
        if (iO <= -1 || iO == i16) {
            return false;
        }
        boolean zL0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().l0(str);
        if (zL0) {
            x9Var.m(3, ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0(str));
        }
        return zL0 && (x9Var.f100221d.contains(str) && oc0.f120146a.x());
    }

    public final int i(kr2 kr2Var) {
        q10 q10Var;
        if (kr2Var != null && (q10Var = kr2Var.f403382q) != null && kr2Var.f403385t > 0 && kr2Var.f403386u > 0) {
            try {
                int i16 = q10Var.f407905d;
                int i17 = kr2Var.f403382q.f407905d;
                int i18 = kr2Var.f403385t;
                if (i17 >= i18 && i17 >= i18) {
                    return kr2Var.f403386u;
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public final void j(String str) {
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        if (!h2.f99748c.a(str)) {
            z8VarKe.Q(str);
            return;
        }
        Iterator it = z8VarKe.L("exposeTrigger [revokeRedDot]", str, new x9$$a()).iterator();
        while (it.hasNext()) {
            z8VarKe.m0("exposeTrigger [revokeRedDot]", (ra) it.next());
        }
    }

    public final int k(String str) {
        ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0(str);
        int i16 = 0;
        if (raVarI0 != null) {
            if (raVarI0.l1()) {
                i16 = 1;
            } else if (raVarI0.i1()) {
                i16 = 7;
            } else {
                if (raVarI0.V0(false) == 9) {
                    i16 = 8;
                } else {
                    if (raVarI0.V0(false) == 4) {
                        i16 = 3;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderRedDotTrigger", "getCgiBizId() called with: cgiBizId:%s", Integer.valueOf(i16));
        return i16;
    }

    public final void l(y9 y9Var, String str) {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderRedDotTrigger", y9Var + str, null);
        }
    }

    public final void m(int i16, kr2 kr2Var) {
        if (kr2Var == null || kr2Var.f403382q == null) {
            return;
        }
        try {
            ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0(kr2Var.f403377i);
            FinderReddotExposeStrategyStruct finderReddotExposeStrategyStruct = this.f100218a;
            finderReddotExposeStrategyStruct.f54928i = i16;
            finderReddotExposeStrategyStruct.f54924e = finderReddotExposeStrategyStruct.b("Path", kr2Var.f403377i, true);
            finderReddotExposeStrategyStruct.f54925f = kr2Var.f403385t;
            finderReddotExposeStrategyStruct.f54926g = kr2Var.f403386u;
            finderReddotExposeStrategyStruct.f54927h = kr2Var.f403382q.f407905d;
            finderReddotExposeStrategyStruct.f54923d = finderReddotExposeStrategyStruct.b("TipsId", raVarI0 != null ? raVarI0.field_tipsId : "", true);
            finderReddotExposeStrategyStruct.f54929j = kr2Var.f403387v;
            finderReddotExposeStrategyStruct.f54930k = kc.c();
            finderReddotExposeStrategyStruct.k();
            FinderRedDotEraseEvent finderRedDotEraseEvent = new FinderRedDotEraseEvent();
            wc wcVar = finderRedDotEraseEvent.f51663g;
            wcVar.f214462a = raVarI0;
            wcVar.f214463b = kr2Var;
            finderRedDotEraseEvent.e();
            fc3.n0 n0Var = (fc3.n0) ((f60.x) bv4.n0.c(f60.x.class));
            n0Var.getClass();
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(raVarI0 != null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotErase", objArr);
            int i17 = raVarI0.field_ctrInfo.f404135e;
            if (i17 >= 100001 && i17 < 199999) {
                n0Var.Ba("red_dot_erase", raVarI0, kr2Var, 1);
            } else {
                if (i17 < 300000 || i17 >= 399999) {
                    return;
                }
                n0Var.Ba("red_dot_erase", raVarI0, kr2Var, 1);
            }
        } catch (Exception unused) {
        }
    }
}
