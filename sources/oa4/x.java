package oa4;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.app.q6;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.internal.m0;
import rd5.t0;
import s3.j0;
import wq4.jm3;

/* loaded from: classes9.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f317587a = new x();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f317588b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f317589c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f317590d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static f f317591e;

    public static final void b() {
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "cancelNotification, hdiff", null);
        Object systemService = a3.f181960a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(9342);
    }

    public static final void c() {
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "cancelNotification", null);
        Object systemService = a3.f181960a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(8341);
    }

    public static final void i(TinkerSyncResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        c();
        ql3.f.INSTANCE.idkeyStat(1429L, 23L, 1L, false);
        ((t0) t0.f344539d).B(new s(response));
    }

    public static final void j(String title, String text, PendingIntent pendingIntent) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(text, "text");
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "showNotification, title = %s, text = %s", title, text);
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(null);
        j0Var.h(16, true);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(title);
        j0Var.f(text);
        j0Var.f351597g = pendingIntent;
        j0Var.B.icon = R.drawable.c7v;
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        Object systemService = a3.f181960a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(8341, notificationC);
    }

    public final void a(String str, TinkerSyncResponse tinkerSyncResponse) throws Throwable {
        ShareSecurityCheck shareSecurityCheck = new ShareSecurityCheck(a3.f181960a);
        boolean zVerifyPatchMetaSignature = false;
        try {
            zVerifyPatchMetaSignature = shareSecurityCheck.verifyPatchMetaSignature(new File(w6.i(str, false)));
        } catch (Exception e16) {
            m2.n("MicroMsg.Updater.ManualUpdaterProcessor", e16, "verifyPatchMetaSignature", new Object[0]);
        }
        if (!zVerifyPatchMetaSignature) {
            k();
            ql3.f.INSTANCE.idkeyStat(1429L, 17L, 1L, false);
            m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "hot patch verfiy signature error", null);
            return;
        }
        if (!q6.f51146a.a()) {
            k();
            ql3.f.INSTANCE.idkeyStat(1429L, 20L, 1L, false);
            m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "patch applying is blocked by TinkerEnsuranceOnFault, update basepack with different clientversion to recover.", null);
            return;
        }
        HashMap<String, String> packagePropertiesIfPresent = shareSecurityCheck.getPackagePropertiesIfPresent();
        if (packagePropertiesIfPresent != null) {
            String str2 = packagePropertiesIfPresent.get("patch.client.ver");
            if (TextUtils.isEmpty(str2)) {
                m2.e("MicroMsg.Updater.ManualUpdaterProcessor", "Fail to get patch clientversion.", null);
            } else {
                ky2.i iVar = new ky2.i(vj0.a.f383343c, str2);
                iVar.f(iVar.a(2));
            }
        }
        TinkerPatchResultService.f133934d = new g(tinkerSyncResponse);
        int iA = ((we5.b) af5.b.c(a3.f181960a).f2945c).a(str);
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "start to run patch. ret = " + iA, null);
        if (iA == -6) {
            i(tinkerSyncResponse);
            ql3.f.INSTANCE.idkeyStat(1429L, 30L, 1L, false);
        } else if (iA == -3 || iA == 0) {
            ql3.f.INSTANCE.idkeyStat(1429L, 22L, 1L, false);
        } else {
            k();
            ql3.f.INSTANCE.idkeyStat(1429L, 21L, 1L, false);
        }
    }

    public final boolean d(String str) {
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "HdiffApk checkAndShowInstallPatchDialog, newApkMd5 = " + str, null);
        String strL = ly2.e.l(str);
        if (!w6.k(strL) || !yj.b.a(strL) || !ly2.e.n(strL)) {
            return false;
        }
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "checkAndShowInstallPatchDialog apk ready " + strL, null);
        o1.d(a3.f181960a, strL, null, false);
        ql3.f.INSTANCE.idkeyStat(1429L, 5L, 1L, false);
        return true;
    }

    public final void e(r6 patchFile, long j16, TinkerSyncResponse response) {
        kotlin.jvm.internal.o.g(patchFile, "patchFile");
        kotlin.jvm.internal.o.g(response, "response");
        String str = (String) f317590d.get(Long.valueOf(j16));
        if (str != null) {
            HashMap map = f317589c;
            if (map.get(str) != null) {
                Object obj = map.get(str);
                kotlin.jvm.internal.o.d(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return;
                }
            }
        }
        m0.c(f317589c).remove(str);
        ql3.f.INSTANCE.idkeyStat(1429L, 8L, 1L, false);
        ((t0) t0.f344539d).h(new k(response, patchFile), "Updater");
    }

    public final String f(int i16) {
        String string = a3.f181960a.getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void g(TinkerSyncResponse tinkerSyncResponse) {
        boolean zC;
        x1 x1VarM;
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "prepare to download fileMd5:" + tinkerSyncResponse.f133943i + " fileSize:" + tinkerSyncResponse.f133945n + " cdnUrl:" + tinkerSyncResponse.f133942h, null);
        if (!kotlin.jvm.internal.o.b(eo.m.c(), "mounted")) {
            m2.e("MicroMsg.Updater.ManualUpdaterProcessor", "no sdcard.", null);
            ql3.f.INSTANCE.idkeyStat(1429L, 9L, 1L, false);
            Integer packageType = tinkerSyncResponse.f133940f;
            kotlin.jvm.internal.o.f(packageType, "packageType");
            fy2.f.i(10, packageType.intValue(), 103);
            return;
        }
        Integer num = tinkerSyncResponse.f133940f;
        if (num != null && num.intValue() == 4) {
            z7 z7VarA = z7.a(ly2.e.i(a3.f181960a));
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            zC = eo.i.c(((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L) * 4);
        } else {
            zC = eo.i.c(tinkerSyncResponse.f133945n);
        }
        if (!zC) {
            m2.e("MicroMsg.Updater.ManualUpdaterProcessor", "sdcard is full.", null);
            ((t0) t0.f344539d).B(p.f317576d);
            ql3.f.INSTANCE.idkeyStat(1429L, 10L, 1L, false);
            g0.INSTANCE.idkeyStat(614L, 55L, 1L, false);
            Integer packageType2 = tinkerSyncResponse.f133940f;
            kotlin.jvm.internal.o.f(packageType2, "packageType");
            fy2.f.i(10, packageType2.intValue(), 104);
            return;
        }
        ly2.e.f(a3.f181960a);
        ((t0) t0.f344539d).g(new ly2.d());
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        t0Var.f91787a = tinkerSyncResponse.f133942h;
        t0Var.f91790d = tinkerSyncResponse.f133944m;
        t0Var.f91791e = tinkerSyncResponse.f133943i;
        t0Var.f91795i = false;
        t0Var.f91797k = true;
        t0Var.f91811y = true;
        t0Var.f91796j = false;
        t0Var.f91792f = 2;
        Integer num2 = tinkerSyncResponse.f133940f;
        if (num2 != null && num2.intValue() == 2 && !x8.K0(tinkerSyncResponse.f133949r)) {
            ky2.i iVar = new ky2.i(vj0.a.f383343c, tinkerSyncResponse.f133949r);
            iVar.f(iVar.a(5));
            iVar.c(7, 0L);
        }
        long jB = r0.i().b(t0Var);
        f317591e = new f(tinkerSyncResponse, jB, f317588b, f317589c, f317590d);
        r0 r0VarI = r0.i();
        f fVar = f317591e;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("downloadCallbackListener");
            throw null;
        }
        r0VarI.a(fVar);
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "download start", null);
        ql3.f.INSTANCE.idkeyStat(1429L, 11L, 1L, false);
        Integer num3 = tinkerSyncResponse.f133940f;
        if (num3 != null && num3.intValue() == 4) {
            jm3 jm3Var = new jm3();
            jm3Var.f402532d = String.valueOf(jB);
            jm3Var.f402533e = tinkerSyncResponse.f133942h;
            jm3Var.f402536h = System.currentTimeMillis();
            jm3Var.f402535g = "2";
            ly2.e.s(jm3Var);
            ((gy2.h) gy2.d.a(a3.f181960a).f257036b).a("", tinkerSyncResponse, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.plugin.hp.util.TinkerSyncResponse r18) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oa4.x.h(com.tencent.mm.plugin.hp.util.TinkerSyncResponse):void");
    }

    public final void k() {
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "updateFailToast", null);
        ((t0) t0.f344539d).B(w.f317586d);
    }
}
