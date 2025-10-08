package com.tencent.mm.ui.chatting.component;

import android.database.Cursor;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.sdk.event.IListener;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@ym.c(exportInterface = hx4.o.class)
/* loaded from: classes7.dex */
public class i2 extends a implements hx4.o {

    /* renamed from: e */
    public long f187522e;

    /* renamed from: f */
    public long f187523f;

    /* renamed from: g */
    public int f187524g;

    /* renamed from: h */
    public int f187525h;

    /* renamed from: i */
    public String f187526i;

    /* renamed from: m */
    public final Set f187527m = new HashSet();

    /* renamed from: n */
    public final IListener f187528n = new ChattingAppBrandNotifyComponent$1(this, com.tencent.mm.app.b0.f50648d);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (j0()) {
            long jElapsedRealtime = this.f187523f + ((SystemClock.elapsedRealtime() - this.f187522e) / 1000);
            this.f187523f = jElapsedRealtime;
            HashSet hashSet = (HashSet) this.f187527m;
            int size = hashSet.size();
            String str = vn0.a.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6("appbrand_notify_message").j()).f384981a;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            i0(8, jElapsedRealtime, size, str.replaceAll("[_a-zA-Z0-9]", "*"), this.f187524g, 0, SystemClock.elapsedRealtime(), 0, null, null, null);
            String strA = com.tencent.mm.sdk.platformtools.z2.a(this.f187525h + String.valueOf(System.currentTimeMillis()));
            Cursor cursorG1 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().g1("appbrand_notify_message", 0, this.f187524g);
            if (cursorG1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingAppBrandNotifyReportComponent", "[buildShowReportParams] cursor is null!", null);
            } else {
                StringBuilder sb6 = new StringBuilder();
                boolean z17 = false;
                int i16 = 0;
                while (cursorG1.moveToNext()) {
                    try {
                        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                        i8Var.convertFrom(cursorG1);
                        vn0.a aVarA = vn0.a.a(i8Var.j());
                        if (i8Var.J0() != 2) {
                            i16++;
                            sb6.append(String.format(Locale.US, "[%s:%s:%d];", aVarA.f384985e, aVarA.f384983c, Integer.valueOf(i16)));
                            if (sb6.length() > 5000) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAppBrandNotifyReportComponent", "cut off exposed message", null);
                                sb6.setLength(sb6.length() - 1);
                                k0(strA, sb6.toString());
                                sb6.delete(0, sb6.length());
                                z17 = true;
                            }
                        }
                    } catch (Throwable th6) {
                        cursorG1.close();
                        throw th6;
                    }
                }
                cursorG1.close();
                if (sb6.length() > 0) {
                    sb6.setLength(sb6.length() - 1);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(sb6.toString().trim())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAppBrandNotifyReportComponent", "empty msg show report content, skip report", null);
                } else {
                    if (!z17) {
                        strA = null;
                    }
                    k0(strA, sb6.toString());
                }
            }
            hashSet.clear();
            this.f187526i = null;
            com.tencent.mm.plugin.appbrand.service.k4 k4Var = (com.tencent.mm.plugin.appbrand.service.k4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.k4.class);
            if (k4Var != null) {
                com.tencent.mm.plugin.appbrand.app.x xVar = (com.tencent.mm.plugin.appbrand.app.x) k4Var;
                xVar.f70980d = null;
                xVar.f70981e = null;
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (j0()) {
            this.f187525h = rg0.j1.b().h();
            this.f187522e = SystemClock.elapsedRealtime();
            System.currentTimeMillis();
            this.f187523f = 0L;
            this.f187524g = 0;
            ((HashSet) this.f187527m).clear();
        }
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (j0()) {
            this.f187524g = Math.max(this.f187524g, i18 - i16);
        }
    }

    public final void i0(int i16, long j16, int i17, String str, int i18, int i19, long j17, int i26, String str2, String str3, String str4) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19724, 1, Integer.valueOf(i16), Long.valueOf(j16), 0, Integer.valueOf(i17), str, Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), str2, str3, str4, null, 0, null, null, 0, null, null, this.f187526i);
    }

    public final boolean j0() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v())) {
            return false;
        }
        return com.tencent.mm.storage.d3.A3(this.f186947d.v());
    }

    public final void k0(String str, String str2) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19724, 2, 0, 0, 0, 0, null, 0, 0, 0, null, null, null, null, 0, null, null, 0, str2, str, this.f187526i);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (j0()) {
            this.f187522e = SystemClock.elapsedRealtime();
            this.f187528n.alive();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (j0()) {
            this.f187523f += (SystemClock.elapsedRealtime() - this.f187522e) / 1000;
            this.f187528n.dead();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        int i16;
        int i17;
        com.tencent.mm.storage.i8 item;
        if (j0()) {
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().V8("appbrand_notify_message") >= 2 && (item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getItem(0)) != null && item.J0() == 2) {
                ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).D0(1);
            }
            com.tencent.mm.plugin.appbrand.service.k4 k4Var = (com.tencent.mm.plugin.appbrand.service.k4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.k4.class);
            if (k4Var != null) {
                com.tencent.mm.plugin.appbrand.app.x xVar = (com.tencent.mm.plugin.appbrand.app.x) k4Var;
                this.f187526i = xVar.f70980d;
                com.tencent.mm.plugin.appbrand.service.j4 j4Var = xVar.f70981e;
                int i18 = j4Var.f83521b;
                i17 = j4Var.f83520a;
                i16 = i18;
            } else {
                i16 = 0;
                i17 = 0;
            }
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            i0(1, 0L, 0, null, 0, i16, SystemClock.elapsedRealtime(), i17, null, null, null);
        }
    }
}
