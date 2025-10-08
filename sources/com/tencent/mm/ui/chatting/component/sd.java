package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CleanStaticMapEvent;
import com.tencent.mm.autogen.events.LocationServerEvent;

@ym.c(exportInterface = hx4.u0.class)
/* loaded from: classes7.dex */
public class sd extends a implements hx4.u0 {
    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        LocationServerEvent locationServerEvent = new LocationServerEvent();
        locationServerEvent.f51828g.f212803a = 2;
        locationServerEvent.e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.LocationComponent", "doDestroy: ", null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        new CleanStaticMapEvent().e();
    }

    @Override // ym.d
    public void e0(int i16, String[] strArr, int[] iArr) {
        if (i16 == 67 || i16 == 68) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                if (ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(this.f186947d.g())) {
                    ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).d(this.f186947d.g());
                    return;
                } else {
                    tw4.e1.B(this.f186947d.g(), this.f186947d.q().getString(R.string.hhm), this.f186947d.q().getString(R.string.hht), this.f186947d.q().getString(R.string.g6z), this.f186947d.q().getString(R.string.aq7), false, new rd(this), null);
                    return;
                }
            }
            if (i16 == 67) {
                j0();
            } else {
                k0();
            }
        }
    }

    public boolean i0(com.tencent.mm.storage.i8 i8Var) {
        if (!i8Var.O2()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendLocation, msgId:%d", Long.valueOf(i8Var.getMsgId()));
        com.tencent.mm.ui.chatting.fb.f(i8Var);
        this.f186947d.H(true);
        return true;
    }

    public void j0() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 1, "");
        Intent intent = new Intent();
        if (this.f186947d.B()) {
            intent.putExtra("type_tag", 2);
        } else {
            intent.putExtra("type_tag", 1);
        }
        intent.putExtra("map_view_type", 0);
        intent.putExtra("map_indoor_support", 1);
        intent.putExtra("map_sender_name", this.f186947d.r());
        intent.putExtra("map_talker_name", this.f186947d.v());
        oq4.l.j(this.f186947d.g(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
        com.tencent.mm.plugin.report.service.c1.e(3, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k0() {
        /*
            r4 = this;
            nx4.c r0 = r4.f186947d
            android.app.Activity r0 = r0.g()
            boolean r0 = gp.b.C(r0)
            if (r0 != 0) goto Led
            nx4.c r0 = r4.f186947d
            android.app.Activity r0 = r0.g()
            boolean r0 = gp.b.v(r0)
            if (r0 != 0) goto Led
            nx4.c r0 = r4.f186947d
            android.app.Activity r0 = r0.g()
            boolean r0 = gp.b.e(r0)
            if (r0 != 0) goto Led
            java.lang.Class<com.tencent.mm.plugin.multitalk.model.y> r0 = com.tencent.mm.plugin.multitalk.model.y.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.multitalk.model.y r0 = (com.tencent.mm.plugin.multitalk.model.y) r0
            nx4.c r1 = r4.f186947d
            java.lang.String r1 = r1.v()
            com.tencent.mm.plugin.multitalk.model.d2 r0 = (com.tencent.mm.plugin.multitalk.model.d2) r0
            boolean r0 = r0.ya(r1)
            r1 = 0
            if (r0 == 0) goto L52
            java.lang.String r0 = "MicroMsg.ChattingUI.LocationComponent"
            java.lang.String r2 = "click share location, but now is in multitalk!"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r1)
            nx4.c r0 = r4.f186947d
            android.app.Activity r0 = r0.g()
            r1 = 2131772107(0x7f1042cb, float:1.9175564E38)
            r2 = 2131756318(0x7f10051e, float:1.914354E38)
            tw4.e1.i(r0, r1, r2)
            return
        L52:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r0 != 0) goto Ld4
            xv0.a r0 = xv0.d.a()
            if (r0 == 0) goto L98
            xv0.a r0 = xv0.d.a()
            nx4.c r2 = r4.f186947d
            com.tencent.mm.storage.d3 r2 = r2.s()
            java.lang.String r2 = r2.h1()
            x03.x0 r0 = (x03.x0) r0
            boolean r0 = r0.f(r2)
            if (r0 == 0) goto L98
            xv0.a r0 = xv0.d.a()
            nx4.c r2 = r4.f186947d
            com.tencent.mm.storage.d3 r2 = r2.s()
            java.lang.String r2 = r2.h1()
            x03.x0 r0 = (x03.x0) r0
            java.util.LinkedList r0 = r0.b(r2)
            if (r0 == 0) goto L98
            nx4.c r2 = r4.f186947d
            java.lang.String r2 = r2.r()
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L98
            r0 = 1
            goto L99
        L98:
            r0 = 0
        L99:
            if (r0 != 0) goto Ld4
            nx4.c r0 = r4.f186947d
            android.app.Activity r0 = r0.g()
            com.tencent.mm.ui.widget.dialog.a r2 = new com.tencent.mm.ui.widget.dialog.a
            r2.<init>()
            r2.f198335s = r1
            android.content.res.Resources r1 = c05.b.a(r0)
            r3 = 2131769737(0x7f103989, float:1.9170757E38)
            java.lang.String r1 = r1.getString(r3)
            r2.f198338v = r1
            com.tencent.mm.ui.chatting.component.qd r1 = new com.tencent.mm.ui.chatting.component.qd
            r1.<init>(r4)
            r2.E = r1
            com.tencent.mm.ui.widget.dialog.g0 r1 = new com.tencent.mm.ui.widget.dialog.g0
            r3 = 2131821904(0x7f110550, float:1.9276564E38)
            r1.<init>(r0, r3)
            r1.e(r2)
            com.tencent.mm.ui.widget.dialog.a0 r0 = r2.f198329m
            if (r0 == 0) goto Ld0
            android.widget.EditText r2 = r1.f198412r
            r0.a(r2)
        Ld0:
            r1.show()
            goto Led
        Ld4:
            nx4.c r0 = r4.f186947d
            com.tencent.mm.ui.chatting.manager.i r0 = r0.f315255c
            java.lang.Class<hx4.x1> r1 = hx4.x1.class
            ym.e r0 = r0.a(r1)
            hx4.x1 r0 = (hx4.x1) r0
            java.lang.String r1 = "fromPluginLocation"
            com.tencent.mm.ui.chatting.component.wi r0 = (com.tencent.mm.ui.chatting.component.wi) r0
            r0.p0(r1)
            r0 = 3
            r1 = 10
            com.tencent.mm.plugin.report.service.c1.e(r0, r1)
        Led:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.sd.k0():void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        LocationServerEvent locationServerEvent = new LocationServerEvent();
        dl.fj fjVar = locationServerEvent.f51828g;
        fjVar.f212803a = 0;
        fjVar.f212804b = com.tencent.mm.sdk.platformtools.k2.d();
        com.tencent.mm.storage.d3.E4(this.f186947d.s().h1());
        locationServerEvent.e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.LocationComponent", "doCreate: ", null);
    }
}
