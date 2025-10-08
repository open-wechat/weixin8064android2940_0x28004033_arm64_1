package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import dl.my;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

@ym.c(exportInterface = hx4.x1.class)
/* loaded from: classes7.dex */
public class wi extends a implements hx4.x1, wv0.a, xv0.c, com.tencent.mm.plugin.multitalk.model.x, com.tencent.mm.ui.k9 {

    /* renamed from: e */
    public final IListener f188311e;

    /* renamed from: f */
    public TalkRoomPopupNav f188312f;

    /* renamed from: g */
    public View f188313g;

    /* renamed from: h */
    public final tw4.i9 f188314h;

    public wi() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f188311e = new IListener<VoipEvent>(this, b0Var) { // from class: com.tencent.mm.ui.chatting.component.TrackRoomComponent$2
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent voipEvent = (VoipEvent) iEvent;
                if (!rg0.j1.a()) {
                    return false;
                }
                int i16 = voipEvent.f52286g.f214525b;
                if (i16 == 5 || i16 == 3) {
                    ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
                    exitTrackRoomEvent.f51535g.f214558a = ((x03.v0) xv0.d.b()).f419290u;
                    exitTrackRoomEvent.e();
                }
                return true;
            }
        };
        this.f188314h = new ri(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        TalkRoomPopupNav talkRoomPopupNav = this.f188312f;
        if (talkRoomPopupNav != null) {
            talkRoomPopupNav.i();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        n0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
    }

    @Override // wv0.a
    public void V1(String str, String str2, String str3) throws Resources.NotFoundException {
        nx4.c cVar = this.f186947d;
        if (cVar == null || !str.equals(cVar.v())) {
            return;
        }
        i0(false);
    }

    @Override // com.tencent.mm.plugin.multitalk.model.x
    public void b(String str) throws Resources.NotFoundException {
        nx4.c cVar = this.f186947d;
        if (cVar == null || !str.equals(cVar.v())) {
            return;
        }
        i0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i0(boolean r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.wi.i0(boolean):void");
    }

    @Override // xv0.c
    public void j(String str, String str2, String str3) throws Resources.NotFoundException {
        nx4.c cVar = this.f186947d;
        if (cVar == null || !str.equals(cVar.v())) {
            return;
        }
        i0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j0(java.lang.String r11) {
        /*
            r10 = this;
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            r1 = 0
            r2 = 274436(0x43004, float:3.84567E-40)
            java.lang.Object r0 = r0.l(r2, r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = cv0.c.f(r0)
            java.lang.String r1 = "android.permission.ACCESS_COARSE_LOCATION"
            java.lang.String r2 = "android.permission.ACCESS_FINE_LOCATION"
            java.lang.Class<h70.j> r3 = h70.j.class
            if (r0 == 0) goto La6
            bv4.m r0 = bv4.n0.c(r3)
            h70.j r0 = (h70.j) r0
            nx4.c r4 = r10.f186947d
            android.app.Activity r4 = r4.g()
            g70.f r0 = (g70.f) r0
            r0.getClass()
            r0 = 1
            boolean r4 = pp4.u.d(r4, r2, r0)
            if (r4 == 0) goto L4f
            bv4.m r4 = bv4.n0.c(r3)
            h70.j r4 = (h70.j) r4
            nx4.c r5 = r10.f186947d
            android.app.Activity r5 = r5.g()
            g70.f r4 = (g70.f) r4
            r4.getClass()
            boolean r4 = pp4.u.d(r5, r1, r0)
            if (r4 == 0) goto L4f
            r4 = r0
            goto L50
        L4f:
            r4 = 0
        L50:
            if (r4 != 0) goto Lc4
            rg0.b0 r11 = rg0.j1.u()
            com.tencent.mm.storage.r2 r11 = r11.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.Object r11 = r11.m(r4, r5)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L8b
            nx4.c r11 = r10.f186947d
            android.app.Activity r11 = r11.g()
            nx4.c r1 = r10.f186947d
            android.content.res.Resources r1 = r1.q()
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.k2.d()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131770739(0x7f103d73, float:1.917279E38)
            java.lang.String r1 = r1.getString(r3, r2)
            r2 = 30762(0x782a, float:4.3107E-41)
            c01.b.c(r11, r1, r2, r0)
            goto La5
        L8b:
            bv4.m r11 = bv4.n0.c(r3)
            h70.j r11 = (h70.j) r11
            nx4.c r0 = r10.f186947d
            android.app.Activity r0 = r0.g()
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}
            g70.f r11 = (g70.f) r11
            r11.getClass()
            r11 = 68
            pp4.u.l(r0, r1, r11)
        La5:
            return
        La6:
            bv4.m r0 = bv4.n0.c(r3)
            h70.j r0 = (h70.j) r0
            nx4.c r3 = r10.f186947d
            android.app.Activity r5 = r3.g()
            java.lang.String[] r6 = new java.lang.String[]{r2, r1}
            r7 = 68
            r8 = 0
            r9 = 0
            r4 = r0
            g70.f r4 = (g70.f) r4
            boolean r0 = r4.ga(r5, r6, r7, r8, r9)
            if (r0 != 0) goto Lc4
            return
        Lc4:
            r10.p0(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.wi.j0(java.lang.String):void");
    }

    public void k0(boolean z16) {
        String string;
        int i16;
        boolean z17 = ((g2) ((hx4.n) this.f186947d.f315255c.a(hx4.n.class))).q0() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).M;
        if (com.tencent.mm.storage.d3.E4(this.f186947d.v()) && !z17) {
            tw4.e1.r(this.f186947d.g(), this.f186947d.q().getString(R.string.joi), null);
            return;
        }
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213549a = true;
        talkRoomServerEvent.e();
        my myVar = talkRoomServerEvent.f52223h;
        if (z16) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(myVar.f213620a) || this.f186947d.v().equals(myVar.f213620a)) {
                l0(this.f186947d.v());
                return;
            }
            TalkRoomPopupNav talkRoomPopupNav = this.f188312f;
            if (talkRoomPopupNav == null || talkRoomPopupNav.getVisibility() != 0) {
                tw4.e1.t(this.f186947d.g(), this.f186947d.q().getString(R.string.jo_), null, new ni(this), new oi(this));
                return;
            }
            return;
        }
        if (xv0.d.a() != null) {
            if (((x03.x0) xv0.d.a()).f(this.f186947d.s().h1())) {
                LinkedList linkedListB = ((x03.x0) xv0.d.a()).b(this.f186947d.s().h1());
                if (linkedListB == null || !linkedListB.contains(this.f186947d.r())) {
                    string = this.f186947d.q().getString(R.string.joe);
                    i16 = R.string.g6r;
                } else {
                    string = this.f186947d.q().getString(R.string.jod);
                    i16 = R.string.c0z;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, 19, 0, 0, 0);
                Activity activityG = this.f186947d.g();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198335s = string;
                aVar.f198338v = c05.b.a(activityG).getString(R.string.sg);
                aVar.E = new si(this);
                aVar.f198339w = c05.b.a(activityG).getString(i16);
                aVar.F = new ti(this, z16);
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(activityG, R.style.wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.show();
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(myVar.f213620a) || this.f186947d.v().equals(myVar.f213620a)) {
            l0(this.f186947d.v());
        } else {
            tw4.e1.t(this.f186947d.g(), this.f186947d.q().getString(R.string.jo_), null, new ui(this), new vi(this));
        }
    }

    public final void l0(String str) {
        Intent intent = new Intent();
        intent.putExtra("enter_room_username", str);
        intent.setFlags(268435456);
        oq4.l.j(this.f186947d.g(), "talkroom", ".ui.TalkRoomUI", intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m0(java.lang.String r5, java.lang.String r6, boolean r7) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            nx4.c r5 = r4.f186947d
            android.app.Activity r5 = r5.g()
            boolean r5 = gp.b.C(r5)
            if (r5 != 0) goto Ld1
            nx4.c r5 = r4.f186947d
            android.app.Activity r5 = r5.g()
            boolean r5 = gp.b.v(r5)
            if (r5 != 0) goto Ld1
            nx4.c r5 = r4.f186947d
            android.app.Activity r5 = r5.g()
            boolean r5 = gp.b.e(r5)
            if (r5 == 0) goto L26
            goto Ld1
        L26:
            xv0.a r5 = xv0.d.a()
            if (r5 == 0) goto L42
            xv0.a r5 = xv0.d.a()
            nx4.c r0 = r4.f186947d
            com.tencent.mm.storage.d3 r0 = r0.s()
            java.lang.String r0 = r0.h1()
            x03.x0 r5 = (x03.x0) r5
            boolean r5 = r5.f(r0)
            if (r5 != 0) goto L44
        L42:
            if (r7 == 0) goto Lce
        L44:
            xv0.a r5 = xv0.d.a()
            nx4.c r7 = r4.f186947d
            com.tencent.mm.storage.d3 r7 = r7.s()
            java.lang.String r7 = r7.h1()
            x03.x0 r5 = (x03.x0) r5
            java.util.LinkedList r5 = r5.b(r7)
            nx4.c r7 = r4.f186947d
            java.lang.String r7 = r7.v()
            boolean r7 = com.tencent.mm.storage.d3.E4(r7)
            r0 = 0
            if (r7 != 0) goto L7a
            if (r5 == 0) goto L84
            int r7 = r5.size()
            if (r7 <= 0) goto L84
            nx4.c r7 = r4.f186947d
            java.lang.String r7 = r7.r()
            boolean r7 = r5.contains(r7)
            if (r7 == 0) goto L84
            goto L82
        L7a:
            if (r5 == 0) goto L84
            int r7 = r5.size()
            if (r7 <= 0) goto L84
        L82:
            r7 = 1
            goto L85
        L84:
            r7 = r0
        L85:
            if (r7 == 0) goto L8b
            r4.j0(r6)
            goto Ld1
        L8b:
            com.tencent.mm.plugin.report.service.g0 r7 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r1 = 13
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r0}
            r1 = 10997(0x2af5, float:1.541E-41)
            r7.c(r1, r0)
            com.tencent.mm.ui.base.TalkRoomPopupNav r7 = r4.f188312f
            if (r7 != 0) goto Lb6
            java.lang.String r5 = "MicroMsg.ChattingUI.TrackRoomComponent"
            java.lang.String r6 = "talkRoomPopupNav = null."
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r7)
            return
        Lb6:
            nx4.c r0 = r4.f186947d
            android.content.res.Resources r0 = r0.q()
            r1 = 2131760579(0x7f1015c3, float:1.9152182E38)
            java.lang.String r0 = r0.getString(r1)
            r7.setDialogContent(r0)
            com.tencent.mm.ui.base.TalkRoomPopupNav r7 = r4.f188312f
            r0 = 300(0x12c, double:1.48E-321)
            r7.j(r6, r5, r0)
            goto Ld1
        Lce:
            r4.p0(r6)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.wi.m0(java.lang.String, java.lang.String, boolean):void");
    }

    @Override // com.tencent.mm.ui.k9
    public void n(String str) throws Resources.NotFoundException {
        nx4.c cVar = this.f186947d;
        if (cVar == null || !str.equals(cVar.v())) {
            return;
        }
        i0(false);
    }

    public final void n0() {
        TalkRoomPopupNav talkRoomPopupNav = this.f188312f;
        if (talkRoomPopupNav != null) {
            talkRoomPopupNav.setVisibility(8);
            this.f188312f.a();
            this.f188312f.c(-1, 0);
            this.f188312f.i();
            ((cd) ((hx4.s0) this.f186947d.f315255c.a(hx4.s0.class))).v0(-1, false);
        }
    }

    public boolean o0() {
        TalkRoomPopupNav talkRoomPopupNav = this.f188312f;
        return talkRoomPopupNav != null && talkRoomPopupNav.getVisibility() == 0;
    }

    public void p0(String str) {
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 6);
        intent.putExtra("map_indoor_support", 1);
        intent.putExtra("map_sender_name", this.f186947d.r());
        intent.putExtra("map_talker_name", this.f186947d.v());
        intent.putExtra("fromWhereShare", str);
        oq4.l.j(this.f186947d.g(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TrackRoomComponent", "[onChattingResume]", null);
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).a(this);
        }
        if (xv0.d.a() != null) {
            x03.x0 x0Var = (x03.x0) xv0.d.a();
            synchronized (x0Var) {
                ((LinkedList) x0Var.f419307d).add(this);
            }
        }
        if (bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class) != null) {
            com.tencent.mm.plugin.multitalk.model.d2 d2Var = (com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class));
            synchronized (d2Var) {
                ((ArrayList) d2Var.f141106e).add(this);
            }
        }
        HashSet hashSet = com.tencent.mm.ui.m9.f195954d;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f188311e.alive();
        i0(true);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TrackRoomComponent", "[onChattingPause]", null);
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).f(this);
        }
        if (xv0.d.a() != null) {
            x03.x0 x0Var = (x03.x0) xv0.d.a();
            synchronized (x0Var) {
                ((LinkedList) x0Var.f419307d).remove(this);
            }
        }
        HashSet hashSet = com.tencent.mm.ui.m9.f195954d;
        if (hashSet != null) {
            hashSet.remove(this);
        }
        this.f188311e.dead();
        com.tencent.mm.plugin.multitalk.model.d2 d2Var = (com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class));
        synchronized (d2Var) {
            ((ArrayList) d2Var.f141106e).remove(this);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
    }
}
