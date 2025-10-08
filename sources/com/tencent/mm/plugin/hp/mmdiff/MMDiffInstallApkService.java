package com.tencent.mm.plugin.hp.mmdiff;

import ab0.q;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import ca4.t;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import fy2.a;
import gy2.e;
import gy2.f;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes9.dex */
public class MMDiffInstallApkService extends IntentService {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f133918q = 0;

    /* renamed from: d, reason: collision with root package name */
    public f f133919d;

    /* renamed from: e, reason: collision with root package name */
    public long f133920e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f133921f;

    /* renamed from: g, reason: collision with root package name */
    public int f133922g;

    /* renamed from: h, reason: collision with root package name */
    public Context f133923h;

    /* renamed from: i, reason: collision with root package name */
    public int f133924i;

    /* renamed from: m, reason: collision with root package name */
    public int f133925m;

    /* renamed from: n, reason: collision with root package name */
    public int f133926n;

    /* renamed from: o, reason: collision with root package name */
    public String f133927o;

    /* renamed from: p, reason: collision with root package name */
    public final g1 f133928p;

    public MMDiffInstallApkService() {
        super("MMDiffInstallApkService");
        this.f133928p = new e(this);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onDestroy hasCallback=%b", Boolean.valueOf(this.f133921f));
        if (!this.f133921f) {
            this.f133921f = true;
        }
        r0.i().s(this.f133928p);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Map mapC;
        int iO;
        int i16;
        long jB;
        if (intent == null) {
            ShareTinkerLog.e("Tinker.MMDiffInstallApkService.HdiffApk", "AbstractResultService received a null intent, ignoring.", new Object[0]);
            stopSelf();
            return;
        }
        String stringExtra = intent.getStringExtra("notify_type_extra");
        if ("mmdiff_apk_has_ready".equals(stringExtra)) {
            Map map = ly2.e.f301311a;
            a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putLong(ly2.e.f301313c, System.currentTimeMillis()).apply();
            a.e("mmdiff_goto_apk_install", 0, 0);
            stopSelf();
            return;
        }
        if ("mmdiff_apk_has_update_notify".equals(stringExtra)) {
            Intent intent2 = new Intent();
            intent2.putExtra("mmdiff_udpate_maunal_cgi", true);
            intent2.setClassName(a3.f181960a, "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMicroMsgUI").addFlags(268435456);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/hp/mmdiff/MMDiffInstallApkService", "onHandleIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/hp/mmdiff/MMDiffInstallApkService", "onHandleIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            fy2.f.h(103, 4);
            stopSelf();
            return;
        }
        if ("mmdiff_download_full_apk_notify".equals(stringExtra)) {
            this.f133923h = a3.f181960a;
            f fVar = f.TO_DOWNLOAD;
            m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "setDownloadState old=%s new=%s", this.f133919d, fVar);
            this.f133919d = fVar;
            String stringExtra2 = intent.getStringExtra("task_name");
            String stringExtra3 = intent.getStringExtra("task_url");
            String stringExtra4 = intent.getStringExtra("alternative_url");
            long longExtra = intent.getLongExtra("task_size", 0L);
            String stringExtra5 = intent.getStringExtra("file_md5");
            String stringExtra6 = intent.getStringExtra("extInfo");
            String stringExtra7 = intent.getStringExtra("fileType");
            String stringExtra8 = intent.getStringExtra("appid");
            this.f133927o = intent.getStringExtra("package_name");
            String stringExtra9 = intent.getStringExtra("thumb_url");
            String stringExtra10 = intent.getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String stringExtra11 = intent.getStringExtra("page_url");
            int intExtra = intent.getIntExtra("task_scene", 0);
            this.f133924i = intent.getIntExtra("page_scene", 0);
            this.f133926n = intent.getIntExtra("from_scene", 0);
            this.f133925m = intent.getIntExtra("task_download_type", 0);
            String str6 = stringExtra10;
            String str7 = stringExtra8;
            String str8 = stringExtra4;
            m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onCreate: md5=%s, url=%s, extInfo=%s, fileType=%s, appId=%s, packageName=%s, taskSize=%d, thumbUrl=%s, pageScene=%s", stringExtra5, stringExtra3, stringExtra6, stringExtra7, stringExtra8, this.f133927o, Long.valueOf(longExtra), stringExtra9, Integer.valueOf(this.f133924i));
            g0.INSTANCE.c(14217, str7, 1, stringExtra11, stringExtra3, Integer.valueOf(this.f133926n));
            this.f133922g = x8.O(stringExtra7, 1);
            String stringExtra12 = intent.getStringExtra("app_developer");
            String stringExtra13 = intent.getStringExtra("app_version");
            String stringExtra14 = intent.getStringExtra("app_privacy_url");
            String stringExtra15 = intent.getStringExtra("app_permission_url");
            if (x8.K0(stringExtra12) || x8.K0(stringExtra13) || x8.K0(this.f133927o)) {
                try {
                    mapC = da.c(x8.d(getAssets().open("app_info_arrays.xml")), "apps", null);
                    iO = x8.O((String) mapC.get(".apps.$count"), 0);
                    i16 = 0;
                } catch (IOException unused) {
                }
                while (i16 < iO) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(".apps.app");
                    sb6.append(i16 > 0 ? Integer.valueOf(i16) : "");
                    String string = sb6.toString();
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(string);
                    int i17 = iO;
                    sb7.append(".$name");
                    String str9 = (String) mapC.get(sb7.toString());
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(string);
                    str2 = str8;
                    try {
                        sb8.append(".$package");
                        String str10 = (String) mapC.get(sb8.toString());
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(string);
                        str = str7;
                        try {
                            sb9.append(".$task");
                            String str11 = (String) mapC.get(sb9.toString());
                            str3 = str6;
                            try {
                                if (!str9.equalsIgnoreCase(str3) && !str9.equalsIgnoreCase(stringExtra2) && !str10.equalsIgnoreCase(this.f133927o) && !str11.equalsIgnoreCase(stringExtra2)) {
                                    i16++;
                                    str6 = str3;
                                    iO = i17;
                                    str8 = str2;
                                    str7 = str;
                                }
                                if (x8.K0(stringExtra13)) {
                                    stringExtra13 = (String) mapC.get(string + ".$version");
                                }
                                if (x8.K0(stringExtra12)) {
                                    stringExtra12 = (String) mapC.get(string + ".$developer");
                                }
                                if (x8.K0(this.f133927o)) {
                                    this.f133927o = str10;
                                }
                            } catch (IOException unused2) {
                            }
                        } catch (IOException unused3) {
                        }
                    } catch (IOException unused4) {
                        str = str7;
                    }
                    str4 = stringExtra12;
                    str5 = stringExtra13;
                }
                str = str7;
                str2 = str8;
                str3 = str6;
                str4 = stringExtra12;
                str5 = stringExtra13;
            } else {
                str = str7;
                str2 = str8;
                str4 = stringExtra12;
                str5 = stringExtra13;
                str3 = str6;
            }
            m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "title:%s taskName:%s, package:%s, version:%s, developer:%s, permissionUrl:%s, privacyAgreementUrl:%s", str3, stringExtra2, this.f133927o, str5, str4, stringExtra15, stringExtra14);
            if (!w4.s(this.f133923h)) {
                co.a.makeText(this.f133923h, getString(R.string.f48053fm1), 0).show();
                m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "startDownload fail, network not ready", null);
                return;
            }
            if (w4.y(this.f133923h)) {
                String str12 = this.f133927o;
                String str13 = str;
                g0.INSTANCE.c(14217, str13, 2, stringExtra11, stringExtra3, Integer.valueOf(this.f133926n));
                t0 t0Var = new t0(null);
                t0Var.f91787a = stringExtra3;
                t0Var.f91788b = str2;
                t0Var.f91790d = stringExtra2;
                t0Var.f91791e = stringExtra5;
                t0Var.f91793g = str13;
                t0Var.f91794h = str12;
                t0Var.f91795i = true;
                t0Var.f91792f = this.f133922g;
                t0Var.f91803q = stringExtra6;
                t0Var.f91798l = intExtra;
                boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_webview_download_use_mars, 1) == 1;
                int i18 = this.f133925m;
                if (i18 == 1 && z16) {
                    t0Var.f91808v = i18;
                    jB = r0.i().c(t0Var);
                } else {
                    jB = r0.i().b(t0Var);
                }
                m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "downloadOpBtn.onClick, lastDownloadId = %d, downloadId=%d, useMars=%b, downloadType=%d", Long.valueOf(this.f133920e), Long.valueOf(jB), Boolean.valueOf(z16), Integer.valueOf(this.f133925m));
                this.f133920e = jB;
                this.f133921f = true;
                if (jB <= 0) {
                    co.a.makeText(a3.f181960a, getString(R.string.ceh), 1).show();
                    stopSelf();
                } else {
                    f fVar2 = f.DOWNLOADING;
                    m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "setDownloadState old=%s new=%s", this.f133919d, fVar2);
                    this.f133919d = fVar2;
                    ((t) ((q) n0.c(q.class))).aa("WebViewDownloadUI_startDownload");
                }
            }
            r0.i().a(this.f133928p);
        }
    }
}
