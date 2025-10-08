package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class z1 extends z2 {
    public static final HashMap I = new HashMap();
    public final qx3.a B;
    public com.tencent.mm.ui.widget.dialog.r3 C;
    public final y1 D;
    public String E;
    public final String F;
    public final String G;
    public final String H;

    public z1(Context context, qx3.a aVar, ViewGroup viewGroup) {
        super(context, aVar, viewGroup);
        this.E = "0";
        this.B = aVar;
        if (aVar.f340873s1 != null) {
            this.f155650t.b("appointmentId", aVar.f340873s1.f374827a + "");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "appointmentInfo==null", null);
            this.f155650t.b("appointmentId", "");
        }
        this.F = aVar.M;
        this.G = aVar.I;
        this.H = aVar.N;
        this.D = new y1(context, this, aVar.f340873s1.f374827a);
    }

    public static void e0(z1 z1Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        z1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doCancelReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        try {
            JSONObject jSONObject = new JSONObject();
            nx3.n0 n0VarS = z1Var.s();
            jSONObject.put("snsid", n0VarS.j());
            jSONObject.put("uxinfo", n0VarS.o());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, n0VarS.l());
            JSONObject jSONObject2 = new JSONObject();
            uq3.a aVar = z1Var.B.f340873s1;
            jSONObject2.put("appointmentId", aVar == null ? 0L : aVar.f374827a);
            jSONObject.put("extInfo", jSONObject2);
            pw3.l0.a("canvas_ad_appointment_cancel_action", jSONObject.toString());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "doCancelReport, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doCancelReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    public static void f0(z1 z1Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        z1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("showSuccHalfDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        qx3.a aVar = z1Var.B;
        if (aVar.f340873s1 == null) {
            SnsMethodCalculate.markEndTimeMs("showSuccHalfDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        } else {
            try {
                nx3.n0 n0VarS = z1Var.s();
                String strO = n0VarS.o();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (strO == null) {
                    strO = "";
                }
                new cv3.c(z1Var.f155306d, 2).h(n0VarS.j(), strO, aVar.f340873s1, z1Var.E);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "showSuccHalfDialog exp=" + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("showSuccHalfDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        }
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g0(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z1 r5, int r6, boolean r7) {
        /*
            java.lang.String r0 = "access$500"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r5.getClass()
            java.lang.String r2 = "showResultToast"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            qx3.a r3 = r5.B
            uq3.a r3 = r3.f340873s1
            if (r3 != 0) goto L1a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L5d
        L1a:
            if (r6 != 0) goto L21
            if (r7 != 0) goto L2c
            java.lang.String r6 = r3.f374837k
            goto L2e
        L21:
            r4 = 1
            if (r6 != r4) goto L2c
            if (r7 == 0) goto L29
            java.lang.String r6 = r3.f374838l
            goto L2e
        L29:
            java.lang.String r6 = r3.f374839m
            goto L2e
        L2c:
            java.lang.String r6 = ""
        L2e:
            boolean r3 = android.text.TextUtils.isEmpty(r6)
            if (r3 != 0) goto L5a
            android.content.Context r5 = r5.f155306d
            if (r7 == 0) goto L3c
            tw4.u7.h(r5, r6)     // Catch: java.lang.Throwable -> L40
            goto L5a
        L3c:
            tw4.u7.g(r5, r6)     // Catch: java.lang.Throwable -> L40
            goto L5a
        L40:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "showResultToast, exp="
            r6.<init>(r7)
            java.lang.String r5 = r5.toString()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = 0
            java.lang.String r7 = "ADAppointment.AdLandingPageAppointmentBtnComp"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r5, r6)
        L5a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L5d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z1.g0(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z1, int, boolean):void");
    }

    public static void h0(z1 z1Var, String str) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        z1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onAppointmentStatusChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        qx3.a aVar = z1Var.B;
        if (aVar.f340873s1 == null) {
            SnsMethodCalculate.markEndTimeMs("onAppointmentStatusChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", "onStatusChange, old=" + z1Var.E + ", new=" + str, null);
            z1Var.E = str;
            z1Var.m0();
            AdLandingPagesProxy.getInstance().setAdValue(z1Var.s().j(), nr3.d.e(aVar.f340873s1.f374827a), str);
            SnsMethodCalculate.markEndTimeMs("onAppointmentStatusChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        }
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        qx3.a aVar = this.B;
        if (aVar.f340873s1 == null) {
            SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", "onBtnClick, status=" + this.E, null);
        boolean zEquals = "0".equals(this.E);
        Context context = this.f155306d;
        if (zEquals) {
            nx3.n0 n0VarS = s();
            uq3.a aVar2 = aVar.f340873s1;
            boolean z16 = (aVar2.f374842p != 1 || com.tencent.mm.sdk.platformtools.x8.K0(aVar2.f374844r) || com.tencent.mm.sdk.platformtools.x8.K0(aVar.f340873s1.f374843q)) ? false : true;
            String phoneNumber = z16 ? AdLandingPagesProxy.getInstance().getPhoneNumber() : "";
            if (z16 && !com.tencent.mm.sdk.platformtools.x8.K0(phoneNumber) && (context instanceof MMActivity)) {
                SnsMethodCalculate.markStartTimeMs("requestPhoneNumberInHfScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
                rx3.d dVar = rx3.d.f350616a;
                uq3.a aVar3 = aVar.f340873s1;
                dVar.a((MMActivity) context, phoneNumber, aVar3.f374843q, aVar3.f374844r, new u1(this, n0VarS, phoneNumber));
                SnsMethodCalculate.markEndTimeMs("requestPhoneNumberInHfScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            } else {
                j0(n0VarS.o(), aVar.f340873s1.f374827a, 0);
            }
            this.f155650t.a("opType", 0L);
        } else if ("1".equals(this.E)) {
            SnsMethodCalculate.markStartTimeMs("showCancelSheet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            if (aVar.f340873s1 == null) {
                SnsMethodCalculate.markEndTimeMs("showCancelSheet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
                i1Var.f198461i = new v1(this);
                i1Var.O1 = true;
                i1Var.f198469q = new w1(this);
                i1Var.u();
                SnsMethodCalculate.markEndTimeMs("showCancelSheet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            }
            this.f155650t.a("opType", 1L);
        }
        N();
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    public void i0() {
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        try {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.C;
            if (r3Var != null && r3Var.isShowing()) {
                this.C.dismiss();
            }
            Context context = this.f155306d;
            if (context instanceof SnsAdNativeLandingPagesUI) {
                ka.f((SnsAdNativeLandingPagesUI) context);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "showLoading exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        super.j();
        qx3.a aVar = this.B;
        uq3.a aVar2 = aVar.f340873s1;
        if (aVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "fillItem,appointmentInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            return;
        }
        long j16 = aVar2.f374827a;
        nx3.n0 n0VarS = s();
        String strJ = n0VarS.j();
        nr3.d.e(j16);
        String strD = nr3.d.d(strJ, aVar.f340873s1);
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", "fillItem, snsId=" + strJ + ", cacheStatus=" + strD, null);
        this.E = strD;
        m0();
        if (!"1000".equals(this.E)) {
            HashMap map = I;
            long jLongValue = map.containsKey(Long.valueOf(j16)) ? ((Long) map.get(Long.valueOf(j16))).longValue() : 0L;
            if (jLongValue == 0 || System.currentTimeMillis() - jLongValue > 30000) {
                j0(n0VarS.o(), j16, 2);
                map.put(Long.valueOf(j16), Long.valueOf(System.currentTimeMillis()));
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    public final void j0(String str, long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        k0(str, j16, i16, "");
        SnsMethodCalculate.markEndTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    public final void k0(String str, long j16, int i16, String str2) {
        SnsMethodCalculate.markStartTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", "sendAppointmentReq, opType=" + i16 + ", id=" + j16 + ", uxInfo=" + str, null);
        if (TextUtils.isEmpty(str) || j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            return;
        }
        if (i16 == 0 || i16 == 1) {
            l0();
        }
        AdLandingPagesProxy.getInstance().sendAppointmentReq(str, j16, i16, str2, this.D);
        SnsMethodCalculate.markEndTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    public void l0() {
        Context context = this.f155306d;
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        try {
            String string = context.getString(R.string.f46576zq);
            if (this.C == null) {
                this.C = com.tencent.mm.ui.widget.dialog.r3.d(context, string, true, 0, null);
            }
            if (!this.C.isShowing()) {
                this.C.show();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "showLoading exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }

    public void m0() {
        Button button;
        SnsMethodCalculate.markStartTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
        qx3.a aVar = this.B;
        if (aVar.f340873s1 == null) {
            SnsMethodCalculate.markEndTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", "updateBtnUI, status=" + this.E, null);
        Button button2 = this.f156137v;
        if (button2 != null) {
            button2.setEnabled(true);
        }
        boolean zEquals = "0".equals(this.E);
        String str = this.H;
        String str2 = this.G;
        String str3 = this.F;
        if (zEquals) {
            aVar.M = str3;
            aVar.I = str2;
            aVar.N = str;
        } else {
            int iA1 = (int) (com.tencent.mm.sdk.platformtools.x8.A1("0.6") * 255.0d);
            if (!TextUtils.isEmpty(str3)) {
                V().M = String.format("#%02x%s", Integer.valueOf(iA1), str3.substring(1));
            }
            if (!TextUtils.isEmpty(str2)) {
                V().I = String.format("#%02x%s", Integer.valueOf(iA1), str2.substring(1));
            }
            if (!TextUtils.isEmpty(str)) {
                V().N = String.format("#%02x%s", Integer.valueOf(iA1), str.substring(1));
            }
            if ("1000".equals(this.E) && (button = this.f156137v) != null) {
                button.setEnabled(false);
            }
        }
        Z();
        if ("1".equals(this.E)) {
            this.f156137v.setText(aVar.f340873s1.f374835i);
        } else if ("1000".equals(this.E)) {
            this.f156137v.setText(aVar.f340873s1.f374841o);
        }
        SnsMethodCalculate.markEndTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
    }
}
