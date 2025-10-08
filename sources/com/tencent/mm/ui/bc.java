package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.hp.mmdiff.MMDiffInstallApkService;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class bc implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ HashMap f186285a;

    /* renamed from: b */
    public final /* synthetic */ dc f186286b;

    public bc(dc dcVar, HashMap map) {
        this.f186286b = dcVar;
        this.f186285a = map;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMErrorProcessor", "onDialogClick %s", Boolean.valueOf(z16));
        if (z16) {
            eu.j0 j0Var = (eu.j0) bv4.n0.c(eu.j0.class);
            Activity activity = this.f186286b.f195399d;
            HashMap map = this.f186285a;
            ((du.a) j0Var).getClass();
            int i16 = MMDiffInstallApkService.f133918q;
            try {
                String str2 = (String) map.get("task_name");
                String str3 = (String) map.get("task_url");
                String str4 = (String) map.get("alternative_url");
                long jU = com.tencent.mm.sdk.platformtools.x8.U((String) map.get("task_size"), 0L);
                String str5 = (String) map.get("file_md5");
                String str6 = (String) map.get("extInfo");
                String str7 = (String) map.get("appid");
                String str8 = (String) map.get("package_name");
                String str9 = (String) map.get("thumb_url");
                String str10 = (String) map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                Intent intent = new Intent();
                intent.setClass(activity, MMDiffInstallApkService.class);
                intent.putExtra("task_name", str2);
                intent.putExtra("task_download_type", 1);
                intent.putExtra("app_developer", (String) map.get("developer"));
                intent.putExtra("app_version", (String) map.get("app_version"));
                intent.putExtra("app_desc", (String) map.get("app_desc"));
                intent.putExtra("app_privacy_url", (String) map.get("privacy_agreement_url"));
                intent.putExtra("app_permission_url", (String) map.get("permission_url"));
                intent.putExtra("task_url", str3);
                intent.putExtra("alternative_url", str4);
                intent.putExtra("task_size", jU);
                intent.putExtra("file_md5", str5);
                intent.putExtra("extInfo", str6);
                intent.putExtra("fileType", 1);
                intent.putExtra("appid", str7);
                intent.putExtra("package_name", str8);
                intent.putExtra("thumb_url", str9);
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str10);
                intent.putExtra("page_url", (String) map.get("page_url"));
                intent.putExtra("notify_type_extra", "mmdiff_download_full_apk_notify");
                intent.putExtra("page_scene", 0);
                activity.startService(intent);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "doAddDownloadTask, e = %s", e16);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 35L, 1L, false);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            co.a.makeText(context, context.getString(R.string.lbz), 1).show();
        }
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("update_has_new_package", false);
    }
}
