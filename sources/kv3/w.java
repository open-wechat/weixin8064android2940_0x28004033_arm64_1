package kv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class w {
    public static void a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("d", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
        SnsMethodCalculate.markEndTimeMs("d", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
    }

    public static void b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("e", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
        m2.e("AlphaPlayer_" + str, String.valueOf(str2), null);
        SnsMethodCalculate.markEndTimeMs("e", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
    }

    public static void c(String str, String str2, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("e", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
        m2.e("AlphaPlayer_" + str, String.valueOf(str2), th6);
        SnsMethodCalculate.markEndTimeMs("e", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
    }

    public static void d(String str, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("e", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
        m2.e("AlphaPlayer_", String.valueOf(str), th6);
        SnsMethodCalculate.markEndTimeMs("e", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
    }

    public static void e(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("i", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
        m2.j("AlphaPlayer_" + str, String.valueOf(str2), null);
        SnsMethodCalculate.markEndTimeMs("i", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
    }
}
