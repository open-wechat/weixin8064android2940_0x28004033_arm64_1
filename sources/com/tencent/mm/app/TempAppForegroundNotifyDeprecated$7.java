package com.tencent.mm.app;

import android.content.SharedPreferences;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.dy;
import nt0.n8;
import nt0.ub;

/* loaded from: classes10.dex */
class TempAppForegroundNotifyDeprecated$7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f50633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m6 f50634f;

    public TempAppForegroundNotifyDeprecated$7(m6 m6Var, String str, long j16) {
        this.f50634f = m6Var;
        this.f50632d = str;
        this.f50633e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m6 m6Var = this.f50634f;
        long j16 = this.f50633e;
        ((hr.a) ((ir.e) bv4.n0.c(ir.e.class))).getClass();
        if (!com.tencent.mm.plugin.ai.data.business.tools_mp.a.f70284d.a()) {
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        }
        com.tencent.mm.modelsimple.a0.K(true);
        nu0.b.e(true);
        if (dv0.v1.a("")) {
            dv0.r1 r1Var = dv0.r1.f216407d;
            dv0.t1 t1Var = new dv0.t1();
            t1Var.f216441l = r1Var;
            t1Var.b();
        } else {
            dv0.r1 r1Var2 = dv0.r1.f216407d;
            dv0.t1 t1Var2 = new dv0.t1();
            t1Var2.f216441l = r1Var2;
            t1Var2.a().a();
        }
        ((lv0.b0) n8.b().x()).f(null);
        com.tencent.mm.modelstat.l0.h(true);
        SyncOfflineTokenEvent syncOfflineTokenEvent = new SyncOfflineTokenEvent();
        dy dyVar = syncOfflineTokenEvent.f52214g;
        dyVar.f212662a = true;
        dyVar.f212663b = 1;
        syncOfflineTokenEvent.e();
        com.tencent.mm.modelavatar.z0.f66473b = 0;
        com.tencent.mm.modelavatar.z0.f66474c.d();
        ub.d().a(19, 1);
        AppActiveEvent appActiveEvent = new AppActiveEvent();
        appActiveEvent.f51323g.f213887a = true;
        appActiveEvent.e();
        ActivateEvent activateEvent = new ActivateEvent();
        activateEvent.f51310g.f212526a = true;
        activateEvent.e();
        com.tencent.mm.booter.g3 g3Var = com.tencent.mm.booter.g3.f60464q;
        long j17 = g3Var.f60476l;
        String str = this.f50632d;
        if (j17 == -1) {
            com.tencent.mm.storage.n2 n2Var = g3Var.f60465a;
            if (n2Var.c(3, 0) == 0) {
                n2Var.h(1, x8.i1());
            }
            g3Var.f60476l = x8.i1();
            Object[] objArr = new Object[2];
            com.tencent.mm.booter.f3 f3Var = g3Var.f60469e;
            objArr[0] = f3Var == null ? "null" : f3Var.f60449a;
            objArr[1] = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "onAppResume chatUser:%s, class:%s", objArr);
            if (g3Var.f60469e != null) {
                g3Var.f60473i = SystemClock.elapsedRealtime();
                if (str != null && str.contains("WebViewUI")) {
                    g3Var.f60474j = SystemClock.elapsedRealtime();
                }
            }
        }
        ActiveStatusChangedForDataReportEvent activeStatusChangedForDataReportEvent = new ActiveStatusChangedForDataReportEvent();
        dl.e eVar = activeStatusChangedForDataReportEvent.f51311g;
        eVar.f212665a = true;
        eVar.f212666b = str;
        activeStatusChangedForDataReportEvent.e();
        try {
            if (m6.A) {
                return;
            }
            m6.A = true;
            if (!m6Var.f50926d) {
                m6Var.f50926d = true;
                return;
            }
            wp4.a.a();
            if (wp4.b.b() || m6Var.f50927e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "SdcardUsableDetectionEvent pass tipCountAboutSdcardDisable=%s ifSdcardDialogShow=%s", Integer.valueOf(m6.f50925z), Boolean.valueOf(m6Var.f50927e));
                m6.f50925z = -1;
                if (m6Var.f50927e) {
                    return;
                }
                SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sdcard_usable_report", 4);
                int i16 = sharedPreferences.getInt("mm_process_pid", -1);
                int iMyPid = Process.myPid();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "SdcardUsableDetectionEvent pass mmPid=%s mmCurPid=%s", Integer.valueOf(i16), Integer.valueOf(iMyPid));
                boolean z16 = x8.f182599a;
                if (i16 == -1) {
                    return;
                }
                if (i16 == iMyPid) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(951, 22);
                } else {
                    if (!(i16 == iMyPid)) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(951, 21);
                    }
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt("mm_process_pid", -1);
                editorEdit.apply();
                return;
            }
            int i17 = m6.f50925z + 1;
            m6.f50925z = i17;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "tipCountAboutSdcardDisable:%d", Integer.valueOf(i17));
            int i18 = m6.f50925z;
            if (i18 <= 0) {
                return;
            }
            m6Var.f50927e = true;
            if (i18 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(951, 0);
                SharedPreferences.Editor editorEdit2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sdcard_usable_report", 4).edit();
                editorEdit2.putInt("mm_process_pid", Process.myPid());
                editorEdit2.apply();
            } else if (i18 == 3) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(951, 1);
            } else if (i18 == 5) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(951, 2);
            } else if (i18 == 10) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(951, 3);
            }
            m6Var.f50929g.post(new Runnable() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$7.1
                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.ui.widget.dialog.r1 r1Var3 = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    r1Var3.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.iby));
                    r1Var3.t(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f46545yv));
                    r1Var3.a(false);
                    r1Var3.l(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated.7.1.1
                        @Override // com.tencent.mm.ui.widget.dialog.t1
                        public void a(boolean z17, String str2) {
                            m6 m6Var2 = TempAppForegroundNotifyDeprecated$7.this.f50634f;
                            m6Var2.f50926d = false;
                            m6Var2.f50927e = false;
                        }
                    });
                    r1Var3.o();
                }
            });
        } catch (Throwable th6) {
            try {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "check sdcard failed, message = %s", th6.getMessage());
            } finally {
                m6.A = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "[onAppForeground] cost:%s", Long.valueOf(SystemClock.uptimeMillis() - j16));
            }
        }
    }
}
