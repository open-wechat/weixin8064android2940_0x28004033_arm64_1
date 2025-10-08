package hy2;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.app.q6;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.hp.mmdiff.MMDiffPatchResultService;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import v55.c1;
import wq4.c96;

/* loaded from: classes9.dex */
public class d0 implements g1 {

    /* renamed from: d */
    public final TinkerSyncResponse f265627d;

    /* renamed from: e */
    public long f265628e;

    /* renamed from: f */
    public final boolean f265629f;

    /* renamed from: g */
    public final HashMap f265630g = new HashMap();

    /* renamed from: h */
    public final HashMap f265631h = new HashMap();

    /* renamed from: i */
    public final HashMap f265632i = new HashMap();

    /* renamed from: m */
    public volatile boolean f265633m = false;

    /* renamed from: n */
    public volatile boolean f265634n = false;

    public d0(TinkerSyncResponse tinkerSyncResponse) {
        this.f265629f = false;
        this.f265627d = tinkerSyncResponse;
        com.tencent.mm.plugin.downloader.model.r0.i().a(this);
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if (!((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) || x8.K0(c1.f378898a.l(v55.y.RepairerConfig_Updater_MMdiffCgi_String, ""))) {
            return;
        }
        this.f265629f = true;
    }

    public final void a(TinkerSyncResponse tinkerSyncResponse, boolean z16) {
        Context context = a3.f181960a;
        String string = x8.K0(tinkerSyncResponse.f133950s) ? context.getString(R.string.xu) : tinkerSyncResponse.f133950s;
        String str = tinkerSyncResponse.f133951t;
        if (x8.K0(str)) {
            str = "";
        }
        String str2 = tinkerSyncResponse.f133952u;
        if (x8.K0(str2)) {
            str2 = "http://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=page/android_exp__index";
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setClassName(a3.f181961b, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        intent.putExtra("rawUrl", str2);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.setFlags(872415232);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, eo.g0.a(268435456));
        s3.j0 j0Var = new s3.j0(context, "reminder_channel_id");
        j0Var.m(null);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(string);
        j0Var.f(str);
        j0Var.f351597g = activity;
        j0Var.B.icon = R.drawable.c7v;
        Notification notificationC = j0Var.c();
        notificationC.flags |= 16;
        if (z16) {
            ((NotificationManager) context.getSystemService("notification")).notify(19841110, notificationC);
        } else {
            m2.j("Tinker.SyncResponseProcessor", "ignore action when load from cache,when response is alpha version", null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        m2.s("Tinker.SyncResponseProcessor", "onTaskFailed", null);
        long j17 = this.f265628e;
        if (j17 != j16) {
            m2.j("Tinker.SyncResponseProcessor", "onTaskFailed ignore. id is no equal. download id :%s callback id:%s", Long.valueOf(j17), Long.valueOf(j16));
            return;
        }
        q.b(2);
        TinkerSyncResponse tinkerSyncResponse = this.f265627d;
        if (tinkerSyncResponse.e() == 3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 51L, 1L, false);
        } else if (tinkerSyncResponse.e() == 4) {
            m2.j("Tinker.SyncResponseProcessor", "HdiffApk, onTaskFailed taskId:%d", Long.valueOf(j16));
            fy2.f.k(126);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 126L, 1L, false);
        }
        com.tencent.mm.plugin.downloader.model.r0.i().s(this);
    }

    public final void c(File file) throws Throwable {
        boolean zVerifyPatchMetaSignature;
        ShareSecurityCheck shareSecurityCheck = new ShareSecurityCheck(a3.f181960a);
        try {
            zVerifyPatchMetaSignature = shareSecurityCheck.verifyPatchMetaSignature(file);
        } catch (Exception e16) {
            m2.n("Tinker.SyncResponseProcessor", e16, "verify patch signature failed.", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 39L, 1L, false);
            zVerifyPatchMetaSignature = false;
        }
        if (!zVerifyPatchMetaSignature) {
            m2.j("Tinker.SyncResponseProcessor", "verify patch signature failed, tinker.", null);
            q.b(2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 31L, 1L, false);
            return;
        }
        m2.j("Tinker.SyncResponseProcessor", "onReceiveUpgradePatch. try to start apply", null);
        if (a3.u()) {
            return;
        }
        if (vs4.c.f385909e) {
            m2.s("Tinker.SyncResponseProcessor", "[tomys] patch applying is blocked by assist.", null);
            return;
        }
        if (!q6.f51146a.a()) {
            m2.s("Tinker.SyncResponseProcessor", "patch applying is blocked by TinkerEnsuranceOnFault, update basepack with different clientver to recover.", null);
            return;
        }
        HashMap<String, String> packagePropertiesIfPresent = shareSecurityCheck.getPackagePropertiesIfPresent();
        if (packagePropertiesIfPresent != null) {
            String str = packagePropertiesIfPresent.get("patch.client.ver");
            if (TextUtils.isEmpty(str)) {
                m2.e("Tinker.SyncResponseProcessor", "[-] Fail to get patch clientversion.", null);
            } else {
                ky2.i iVar = new ky2.i(vj0.a.f383343c, str);
                iVar.f(iVar.a(2));
            }
        }
        af5.d.a(a3.f181960a, file.getAbsolutePath());
    }

    public final void d(File file, long j16) {
        String str = (String) this.f265632i.get(Long.valueOf(j16));
        HashMap map = this.f265631h;
        if (str == null || map.get(str) == null || ((Boolean) map.get(str)).booleanValue()) {
            map.remove(str);
            TinkerSyncResponse tinkerSyncResponse = this.f265627d;
            tinkerSyncResponse.f133953v = true;
            if (tinkerSyncResponse.f133955x) {
                fy2.a.e("mmdiff_apk_has_update_notify", tinkerSyncResponse.c(), 4);
            }
            Map map2 = ly2.e.f301311a;
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_force_stop_auto_update, 0) == 1;
            m2.j("Tinker.SyncResponseProcessor", "isForceStopAutoMerge = %s, syncResponse = %s.", Boolean.valueOf(z16), tinkerSyncResponse);
            if (z16) {
                return;
            }
            if (this.f265629f) {
                Toast.makeText(a3.f181960a, "finish download, and start merge patch", 1).show();
            }
            ly2.e.b(tinkerSyncResponse);
            ((gy2.h) gy2.d.a(a3.f181960a).f257036b).a(file.getAbsolutePath(), tinkerSyncResponse, false);
            MMDiffPatchResultService.f133930f = new k0(this);
        }
    }

    public final void e() {
        boolean zEquals = eo.m.c().equals("mounted");
        TinkerSyncResponse tinkerSyncResponse = this.f265627d;
        if (!zEquals) {
            m2.e("Tinker.SyncResponseProcessor", "no sdcard.", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 50L, 1L, false);
            fy2.f.i(10, tinkerSyncResponse.e(), 103);
            return;
        }
        if (!(tinkerSyncResponse.f133940f.intValue() == 4 ? eo.i.c(((int) new File(ly2.e.i(a3.f181960a)).length()) * 4) : eo.i.c(tinkerSyncResponse.f133945n))) {
            m2.e("Tinker.SyncResponseProcessor", "sdcard is full.", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(614L, 51L, 1L, false);
            if (tinkerSyncResponse.e() == 3 || tinkerSyncResponse.e() == 4) {
                g0Var.idkeyStat(614L, 55L, 1L, false);
                fy2.f.i(10, tinkerSyncResponse.e(), 104);
                return;
            }
            return;
        }
        boolean z16 = this.f265629f;
        if (z16) {
            Toast.makeText(a3.f181960a, "start download patch.", 0).show();
        }
        ly2.e.c(tinkerSyncResponse.f133940f.intValue(), 1);
        fy2.f.h(1, tinkerSyncResponse.f133940f.intValue());
        if (tinkerSyncResponse.e() == 4) {
            m2.j("Tinker.SyncResponseProcessor", "hdiffApk syncResponse, newApkMd5 = " + tinkerSyncResponse.f133946o + ", oldApkMd5 = " + tinkerSyncResponse.f133947p, null);
        }
        if (tinkerSyncResponse.e() == 3 || tinkerSyncResponse.e() == 4) {
            String strL = ly2.e.l(tinkerSyncResponse.f133946o);
            if (!x8.K0(tinkerSyncResponse.f133946o) && ly2.e.n(strL) && yj.b.a(strL)) {
                Context context = a3.f181960a;
                if (z16) {
                    Toast.makeText(context, "apk hase merge success can not megre, Switch wechat from background to foreground..", 0).show();
                }
                String string = x8.K0(tinkerSyncResponse.b()) ? context.getString(R.string.k3k) : tinkerSyncResponse.b();
                c96 c96Var = new c96();
                c96Var.f396244d = tinkerSyncResponse.f133944m;
                c96Var.f396249i = context.getString(R.string.fdx);
                c96Var.f396251n = context.getString(R.string.g1e);
                c96Var.f396252o = context.getString(R.string.k33);
                c96Var.f396247g = tinkerSyncResponse.f133946o;
                c96Var.f396248h = tinkerSyncResponse.f133947p;
                c96Var.f396246f = tinkerSyncResponse.f133945n;
                c96Var.f396253p = tinkerSyncResponse.f133942h;
                c96Var.f396254q = tinkerSyncResponse.f133943i;
                c96Var.f396257t = tinkerSyncResponse.f133940f.intValue();
                c96Var.f396255r = tinkerSyncResponse.f133948q;
                c96Var.f396245e = strL;
                try {
                    c96Var.f396256s = ly2.e.q(tinkerSyncResponse.f133949r);
                } catch (Exception unused) {
                }
                c96Var.f396250m = string;
                ly2.e.a(c96Var, tinkerSyncResponse);
                ly2.e.t(c96Var);
                m2.j("Tinker.SyncResponseProcessor", "HdiffApk, file is exist. need no to download. newApkMd5:%s", tinkerSyncResponse.f133946o);
                fy2.f.h(13, tinkerSyncResponse.e());
                return;
            }
        }
        ly2.e.f(a3.f181960a);
        ((rd5.t0) rd5.t0.f344539d).g(new ly2.d());
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        t0Var.f91787a = tinkerSyncResponse.f133942h;
        t0Var.f91790d = tinkerSyncResponse.f133944m;
        t0Var.f91791e = tinkerSyncResponse.f133943i;
        t0Var.f91795i = false;
        t0Var.f91797k = true;
        t0Var.f91792f = 2;
        t0Var.f91796j = false;
        long jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        this.f265628e = jB;
        m2.j("Tinker.SyncResponseProcessor", "Download task id is :%d", Long.valueOf(jB));
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.idkeyStat(614L, 2L, 1L, false);
        if (w4.y(a3.f181960a)) {
            g0Var2.idkeyStat(614L, 7L, 1L, false);
        } else {
            g0Var2.idkeyStat(614L, 8L, 1L, false);
        }
        if (tinkerSyncResponse.f133940f.intValue() == 2 && !x8.K0(tinkerSyncResponse.f133949r)) {
            ky2.i iVar = new ky2.i(vj0.a.f383343c, tinkerSyncResponse.f133949r);
            iVar.f(iVar.a(1));
            iVar.c(6, 0L);
        }
        if (tinkerSyncResponse.f133940f.intValue() == 3) {
            g0Var2.idkeyStat(614L, 56L, 1L, false);
        }
        if (tinkerSyncResponse.f133940f.intValue() == 4) {
            fy2.f.k(124);
            g0Var2.idkeyStat(614L, 124L, 1L, false);
            ((gy2.h) gy2.d.a(a3.f181960a).f257036b).a("", tinkerSyncResponse, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01a3  */
    @Override // com.tencent.mm.plugin.downloader.model.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(long r17, java.lang.String r19, boolean r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.d0.f(long, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(boolean r21) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.d0.g(boolean):boolean");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        if (this.f265627d.e() == 4) {
            this.f265630g.put(Long.valueOf(j16), Long.valueOf(j17));
            String str2 = (String) this.f265632i.get(Long.valueOf(j16));
            try {
                File file = new File(w6.i(str2, false));
                m2.j("Tinker.SyncResponseProcessor", "onTaskProgressChanged = filePath = " + str2 + "\uff0c is file exist = " + file.exists() + "\uff0c \u957f\u5ea6 " + file.length() + ", recvLen = " + ((j17 / 1024) / 1024) + "MB, totalLen = " + j18, null);
                if (j18 > fy2.a.f234069a * 2) {
                    fy2.a.f234069a = j18 / 2;
                }
                if (this.f265633m || j17 <= fy2.a.f234069a || !file.exists()) {
                    return;
                }
                if (this.f265629f) {
                    Toast.makeText(a3.f181960a, "read OldDeltaFriendFile and download 50%", 0).show();
                }
                this.f265633m = true;
                this.f265631h.put(str2, Boolean.FALSE);
                fy2.a.a(file.getAbsolutePath(), new l0(this, str2, file, j16));
            } catch (Exception e16) {
                m2.j("Tinker.SyncResponseProcessor", "onTaskProgressChanged = filePath = " + str2 + "\uff0c is file exist = " + e16, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        m2.j("Tinker.SyncResponseProcessor", "HdiffApk, onTaskStarted taskId: savedFilePath = " + str, null);
        if (this.f265627d.e() == 4) {
            this.f265632i.put(Long.valueOf(j16), str);
            this.f265630g.put(Long.valueOf(j16), Long.valueOf(Long.parseLong("0")));
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        m2.j("Tinker.SyncResponseProcessor", "onTaskRemoved taskId:%d", Long.valueOf(j16));
        com.tencent.mm.plugin.downloader.model.r0.i().s(this);
        TinkerSyncResponse tinkerSyncResponse = this.f265627d;
        if (tinkerSyncResponse == null || tinkerSyncResponse.e() != 4) {
            return;
        }
        m2.j("Tinker.SyncResponseProcessor", "HdiffApk, onTaskRemoved taskId:%d", Long.valueOf(j16));
        fy2.f.k(127);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 127L, 1L, false);
    }
}
