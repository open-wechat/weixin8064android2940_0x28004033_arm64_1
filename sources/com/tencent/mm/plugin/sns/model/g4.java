package com.tencent.mm.plugin.sns.model;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g4 implements aw0.g0 {

    /* renamed from: e */
    public aw0.f0 f154418e;

    /* renamed from: d */
    public String f154417d = "";

    /* renamed from: f */
    public final dm.m f154419f = new f4(this);

    public static /* synthetic */ aw0.f0 e(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        aw0.f0 f0Var = g4Var.f154418e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        return f0Var;
    }

    public static /* synthetic */ String f(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        String str = g4Var.f154417d;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        return str;
    }

    @Override // aw0.g0
    public void a(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("requestVideoData", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        if (this.f154417d.equals(str)) {
            aw0.m2.ga().n(str, i16, i17, 0);
        }
        SnsMethodCalculate.markEndTimeMs("requestVideoData", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
    }

    @Override // aw0.g0
    public void b(aw0.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("setIEngineCallback", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        this.f154418e = f0Var;
        SnsMethodCalculate.markEndTimeMs("setIEngineCallback", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
    }

    @Override // aw0.g0
    public void c(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("startHttpStream", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        this.f154417d = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoProxy", "%s start http stream[%s, %s, %s]", Integer.valueOf(hashCode()), str, str3, str2);
        boolean z16 = false;
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sns_ad_download_resource_preferences", 0);
        boolean z17 = sharedPreferences.getBoolean(str, false);
        if (com.tencent.mm.vfs.w6.k(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoProxy", "is already download %s", Boolean.valueOf(z17));
            if (z17) {
                ((f4) this.f154419f).e(str, 0, null);
                SnsMethodCalculate.markEndTimeMs("startHttpStream", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
                return;
            }
        } else if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoProxy", "last download file was deleted", null);
            sharedPreferences.edit().putBoolean(str, false).commit();
        }
        m0 m0VarZb = l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("checkAdVideoDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (m0VarZb.f154687h) {
            try {
                if (m0VarZb.f154687h.containsKey(str)) {
                    SnsMethodCalculate.markEndTimeMs("checkAdVideoDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("checkAdVideoDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("checkAdVideoDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("%s is already in downloading", str3, null);
            SnsMethodCalculate.markEndTimeMs("startHttpStream", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        } else {
            l4.Zb().i(str, str3, str2, 0, false, -1, true, this.f154419f);
            SnsMethodCalculate.markEndTimeMs("startHttpStream", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        }
    }

    @Override // aw0.g0
    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoProxy", "%s, stop stream[%s]", Integer.valueOf(hashCode()), str);
        if (this.f154417d.equals(str)) {
            l4.Zb().x(str, null);
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
    }

    @Override // aw0.g0
    public boolean g(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isVideoDataAvailable", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        boolean zM = this.f154417d.equals(str) ? aw0.m2.ga().m(str, i16, i17) : false;
        SnsMethodCalculate.markEndTimeMs("isVideoDataAvailable", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy");
        return zM;
    }
}
