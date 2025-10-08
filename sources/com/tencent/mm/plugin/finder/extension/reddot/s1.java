package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.autogen.events.ChattingUIExitForFinderEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Calendar;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.eb0;
import wq4.hh0;

@cv4.b
/* loaded from: classes9.dex */
public final class s1 extends bv4.w implements pp2.d8 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f100102d;

    /* renamed from: e, reason: collision with root package name */
    public int f100103e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f100104f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f100105g = new com.tencent.mm.sdk.platformtools.q3("Finder.NewDiscoveryRedDotHandler");

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f100106h = oh5.h.a(r1.f100020d);

    /* renamed from: i, reason: collision with root package name */
    public final FinderNewDiscoveryRedDotService$chattingExitListener$1 f100107i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f100108m;

    /* renamed from: n, reason: collision with root package name */
    public ra f100109n;

    /* renamed from: o, reason: collision with root package name */
    public f1 f100110o;

    /* renamed from: p, reason: collision with root package name */
    public int f100111p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f100112q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f100113r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f100114s;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.extension.reddot.FinderNewDiscoveryRedDotService$chattingExitListener$1] */
    public s1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f100107i = new IListener<ChattingUIExitForFinderEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.extension.reddot.FinderNewDiscoveryRedDotService$chattingExitListener$1
            {
                this.__eventId = 1160513907;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChattingUIExitForFinderEvent event = (ChattingUIExitForFinderEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("exit ChattingUI. ");
                dl.h2 h2Var = event.f51389g;
                sb6.append(h2Var.f212981a);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.NewDiscoveryRedDotHandler", sb6.toString(), null);
                com.tencent.mm.storage.d3 d3VarJ = nt0.b2.j(h2Var.f212981a);
                s1 s1Var = this.f99552d;
                if (d3VarJ == null) {
                    s1Var.f100103e = 999;
                    return false;
                }
                if (d3VarJ.p2()) {
                    s1Var.f100103e = 103;
                } else if (d3VarJ.o2()) {
                    s1Var.f100103e = 104;
                } else if (com.tencent.mm.storage.d3.A4(h2Var.f212981a)) {
                    s1Var.f100103e = 102;
                } else if (d3VarJ.u2()) {
                    s1Var.f100103e = 101;
                }
                s1Var.sa();
                return false;
            }
        };
        this.f100110o = f1.f99689d;
        this.f100112q = oh5.h.a(new j1(this));
        this.f100113r = oh5.h.a(new q1(this));
        this.f100114s = oh5.h.a(new k1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.finder.extension.reddot.g1 aa(com.tencent.mm.plugin.finder.extension.reddot.s1 r33, com.tencent.mm.plugin.finder.extension.reddot.g1 r34, wq4.hh0 r35, java.lang.String r36, di5.a r37) {
        /*
            Method dump skipped, instructions count: 1498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.s1.aa(com.tencent.mm.plugin.finder.extension.reddot.s1, com.tencent.mm.plugin.finder.extension.reddot.g1, wq4.hh0, java.lang.String, di5.a):com.tencent.mm.plugin.finder.extension.reddot.g1");
    }

    public static final eb0 da(s1 s1Var, com.tencent.mm.storage.y2 y2Var) {
        s1Var.getClass();
        eb0 eb0Var = new eb0();
        eb0Var.set(3, Long.valueOf(System.currentTimeMillis()));
        String strV = rg0.j1.u().d().v(y2Var, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            eb0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV));
        }
        return eb0Var;
    }

    public final eb0 Ba() {
        return (eb0) ((oh5.n) this.f100114s).getValue();
    }

    public final eb0 Ca() {
        return (eb0) ((oh5.n) this.f100113r).getValue();
    }

    public final pp2.z8 Fa() {
        return (pp2.z8) ((oh5.n) this.f100106h).getValue();
    }

    public final hh0 Ia() {
        hh0 hh0Var = new hh0();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_DISCOVERY_TAB_EXPOSE_CONFIG_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(hh0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NewDiscoveryRedDotHandler", "trigger_scenes=" + hh0Var.getList(10) + "\nenable_ctrl_type=" + hh0Var.getList(11) + "\nchat_limit=" + hh0Var.getBoolean(12) + "\nrefresh_interval=" + hh0Var.getInteger(13) + "\nreddot_quota=" + hh0Var.getInteger(14) + "\nrate_limit_strategy=" + hh0Var.getLong(15) + "\ndau_limit=" + hh0Var.getBoolean(17) + "\nreddot_quota=" + hh0Var.getInteger(18) + "\nlive_rate_limit_strategy=" + hh0Var.getInteger(19) + "\nlive_reddot_refresh_interval=" + hh0Var.getInteger(20) + "\ndiscovery_tab_expose_continue_on_empty_quota=" + hh0Var.getBoolean(26), null);
        return hh0Var;
    }

    public final hh0 Ka() {
        hh0 hh0Var = new hh0();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_DISCOVERY_TAB_EXPOSE_SOCIAL_HOT_SPOT_CONFIG_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(hh0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NewDiscoveryRedDotHandler", "[social hot spot]trigger_scenes=" + hh0Var.getList(10) + "\nenable_ctrl_type=" + hh0Var.getList(11) + "\nchat_limit=" + hh0Var.getBoolean(12) + "\nrefresh_interval=" + hh0Var.getInteger(13) + "\nreddot_quota=" + hh0Var.getInteger(14) + "\nrate_limit_strategy=" + hh0Var.getLong(15) + "\ndau_limit=" + hh0Var.getBoolean(17) + "\nreddot_quota=" + hh0Var.getInteger(18) + "\ndiscovery_tab_expose_fetch_social_hot_spot_begin_hour=" + hh0Var.getInteger(24) + "\ndiscovery_tab_expose_revoke_hour_interval=" + hh0Var.getInteger(23) + '\n', null);
        return hh0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.extension.reddot.g1 Ma() {
        /*
            r11 = this;
            pp2.z8 r0 = r11.Fa()
            java.lang.String r1 = "Discovery"
            com.tencent.mm.plugin.finder.extension.reddot.ra r0 = r0.I0(r1)
            if (r0 == 0) goto L16
            com.tencent.mm.plugin.finder.extension.reddot.g1 r0 = new com.tencent.mm.plugin.finder.extension.reddot.g1
            r1 = -6
            java.lang.String r2 = "\u5f53\u524d\u5e95\u90e8\u5df2\u7ecf\u6709\u900f\u4f20\u7ea2\u70b9"
            r0.<init>(r1, r2)
            return r0
        L16:
            boolean r0 = r11.f100104f
            if (r0 == 0) goto L24
            com.tencent.mm.plugin.finder.extension.reddot.g1 r0 = new com.tencent.mm.plugin.finder.extension.reddot.g1
            r1 = -5
            java.lang.String r2 = "\u5f53\u524d\u5728\u53d1\u73b0\u9875"
            r0.<init>(r1, r2)
            return r0
        L24:
            java.lang.Class<l44.a0> r0 = l44.a0.class
            bv4.m r0 = bv4.n0.c(r0)
            l44.a0 r0 = (l44.a0) r0
            boolean r0 = r0.isTeenMode()
            if (r0 == 0) goto L3c
            com.tencent.mm.plugin.finder.extension.reddot.g1 r0 = new com.tencent.mm.plugin.finder.extension.reddot.g1
            r1 = -1
            java.lang.String r2 = "\u9752\u5c11\u5e74\u6a21\u5f0f"
            r0.<init>(r1, r2)
            return r0
        L3c:
            k12.b r0 = k12.b.f285577e
            q12.e r0 = r0.u1()
            wq4.p04 r0 = r0.d()
            r1 = 26
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.ak2 r0 = (wq4.ak2) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L5a
            int r0 = r0.getInteger(r2)
            if (r0 != r1) goto L5a
            r0 = r1
            goto L5b
        L5a:
            r0 = r2
        L5b:
            if (r0 == 0) goto L67
            com.tencent.mm.plugin.finder.extension.reddot.g1 r0 = new com.tencent.mm.plugin.finder.extension.reddot.g1
            r1 = -3
            java.lang.String r2 = "us\u5e10\u53f7"
            r0.<init>(r1, r2)
            return r0
        L67:
            java.lang.Class<i90.w0> r0 = i90.w0.class
            bv4.m r0 = bv4.n0.c(r0)
            i90.w0 r0 = (i90.w0) r0
            h90.e1 r0 = (h90.e1) r0
            boolean r0 = r0.ga()
            cw3.d0 r3 = cw3.q0.a()
            com.tencent.mm.plugin.sns.storage.r1 r3 = (com.tencent.mm.plugin.sns.storage.r1) r3
            int r3 = r3.r1()
            java.lang.String r4 = ""
            if (r3 <= 0) goto L84
            goto Ld8
        L84:
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            r5 = 68377(0x10b19, float:9.5817E-41)
            java.lang.String r3 = r3.u(r5, r4)
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            r6 = 589825(0x90001, float:8.26521E-40)
            boolean r5 = r5.n(r6, r2)
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            com.tencent.mm.storage.y2 r7 = com.tencent.mm.storage.y2.USERINFO_SNS_MEDIA_COLLAPSE_SNS_ID_LONG
            r8 = 0
            long r6 = r6.t(r7, r8)
            java.lang.Class<cw3.o0> r10 = cw3.o0.class
            bv4.m r10 = bv4.n0.c(r10)
            cw3.o0 r10 = (cw3.o0) r10
            pq3.u4 r10 = (pq3.u4) r10
            boolean r10 = r10.aa(r6)
            if (r0 == 0) goto Ld9
            kotlin.jvm.internal.o.d(r3)
            int r0 = r3.length()
            if (r0 <= 0) goto Lcd
            r0 = r1
            goto Lce
        Lcd:
            r0 = r2
        Lce:
            if (r0 != 0) goto Ld8
            if (r5 != 0) goto Ld8
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto Ld9
            if (r10 == 0) goto Ld9
        Ld8:
            r2 = r1
        Ld9:
            if (r2 == 0) goto Le5
            com.tencent.mm.plugin.finder.extension.reddot.g1 r0 = new com.tencent.mm.plugin.finder.extension.reddot.g1
            r1 = -4
            java.lang.String r2 = "\u670b\u53cb\u5708\u6709\u7ea2\u70b9"
            r0.<init>(r1, r2)
            return r0
        Le5:
            com.tencent.mm.plugin.finder.extension.reddot.g1 r0 = new com.tencent.mm.plugin.finder.extension.reddot.g1
            r0.<init>(r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.s1.Ma():com.tencent.mm.plugin.finder.extension.reddot.g1");
    }

    public final boolean Na(long j16) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j16);
        int i16 = calendar.get(1);
        int i17 = calendar.get(2);
        int i18 = calendar.get(5);
        Calendar calendar2 = Calendar.getInstance();
        int i19 = calendar2.get(1);
        int i26 = calendar2.get(2);
        int i27 = calendar2.get(5);
        if (i16 < i19) {
            return true;
        }
        if (i16 != i19 || i17 >= i26) {
            return i16 == i19 && i17 == i26 && i18 < i27;
        }
        return true;
    }

    public final void Pa(com.tencent.mm.storage.y2 y2Var, eb0 eb0Var) {
        rg0.j1.u().d().x(y2Var, com.tencent.mm.sdk.platformtools.x8.l(eb0Var.toByteArray()));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fa(wq4.rp2 r11) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.s1.fa(wq4.rp2):void");
    }

    public final oh5.l ga(boolean z16) {
        f1 f1Var = f1.f99689d;
        StringBuilder sb6 = new StringBuilder("[calRedDotInfo] isExpose:" + z16 + ';');
        ra raVarI0 = Fa().I0("Discovery");
        if (raVarI0 == null) {
            StringBuilder sb7 = new StringBuilder("discovery is null(cache discovery id=");
            ra raVar = this.f100109n;
            sb7.append(raVar != null ? raVar.field_tipsId : null);
            sb7.append(",discoveryChildRedDotType=");
            sb7.append(this.f100110o);
            sb7.append(");");
            sb6.append(sb7.toString());
        }
        boolean z17 = raVarI0 != null && raVarI0.G0("FinderLiveEntrance");
        boolean z18 = raVarI0 != null && raVarI0.G0("FinderEntrance");
        boolean z19 = (raVarI0 != null && raVarI0.field_ctrInfo.f404135e == 35) && z18;
        if (z16) {
            if (z17) {
                eb0 eb0VarCa = Ca();
                eb0VarCa.set(0, Integer.valueOf(eb0VarCa.getInteger(0) + 1));
                Pa(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DISCOVERY_REDDOT_INFO_STRING, Ca());
            }
            if (z19) {
                eb0 eb0VarBa = Ba();
                eb0VarBa.set(0, Integer.valueOf(eb0VarBa.getInteger(0) + 1));
                Pa(com.tencent.mm.storage.y2.USERINFO_FINDER_SOCIAL_HOT_SPOT_DISCOVERY_REDDOT_INFO_STRING, Ba());
            } else if (z18) {
                eb0 eb0VarYa = ya();
                eb0VarYa.set(0, Integer.valueOf(eb0VarYa.getInteger(0) + 1));
                Pa(com.tencent.mm.storage.y2.USERINFO_FINDER_DISCOVERY_REDDOT_INFO_STRING, ya());
            }
        } else {
            if (z17) {
                eb0 eb0VarCa2 = Ca();
                eb0VarCa2.set(1, Integer.valueOf(eb0VarCa2.getInteger(1) + 1));
                Pa(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DISCOVERY_REDDOT_INFO_STRING, Ca());
            }
            if (z19) {
                eb0 eb0VarBa2 = Ba();
                eb0VarBa2.set(1, Integer.valueOf(eb0VarBa2.getInteger(1) + 1));
                Pa(com.tencent.mm.storage.y2.USERINFO_FINDER_SOCIAL_HOT_SPOT_DISCOVERY_REDDOT_INFO_STRING, Ba());
            } else if (z18) {
                eb0 eb0VarYa2 = ya();
                eb0VarYa2.set(1, Integer.valueOf(eb0VarYa2.getInteger(1) + 1));
                Pa(com.tencent.mm.storage.y2.USERINFO_FINDER_DISCOVERY_REDDOT_INFO_STRING, ya());
            }
        }
        if (z17) {
            f1Var = f1.f99691f;
            sb6.append("liveRedDotInfo=" + t1.a(Ca()));
        } else if (z19) {
            f1Var = f1.f99690e;
            sb6.append("finderSocialHotSpotRedDotInfo=" + t1.a(Ba()));
        } else if (z18) {
            f1Var = f1.f99692g;
            sb6.append("finderRedDotInfo=" + t1.a(ya()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NewDiscoveryRedDotHandler", sb6.toString(), null);
        return new oh5.l(raVarI0, f1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ma(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.s1.ma(java.lang.String):boolean");
    }

    public final void sa() {
        boolean zMa = ma("discoveryExpose");
        ga(true);
        hh0 hh0VarIa = Ia();
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f100105g;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.post(new i1(this, zMa, "discoveryExpose", hh0VarIa));
    }

    public final eb0 ya() {
        return (eb0) ((oh5.n) this.f100112q).getValue();
    }
}
