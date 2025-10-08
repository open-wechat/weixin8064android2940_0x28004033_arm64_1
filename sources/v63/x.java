package v63;

import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class x {
    public static void a() {
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markCapture", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(440L, 0L, 1L, false);
        f0 f0Var = w.f379439d;
        if (f0Var != null) {
            int i16 = f0Var.f379369a == 1 ? 39 : 36;
            int i17 = f0Var.f379375g;
            if (i17 == 720) {
                i16++;
            } else {
                if (f0Var.f379370b.f66753d < i17) {
                    i16 += 2;
                }
            }
            g0Var.idkeyStat(440L, i16, 1L, false);
        }
    }

    public static void b(boolean z16, long j16) {
        int intExtra;
        int i16;
        int intExtra2;
        b.b().G = j16;
        b bVarB = b.b();
        bVarB.getClass();
        tv0.x xVar = new tv0.x();
        tv0.x xVar2 = new tv0.x();
        StringBuilder sb6 = new StringBuilder();
        String str = bVarB.f379321a;
        sb6.append(str);
        sb6.append(",");
        xVar.b("model", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        String str2 = bVarB.f379322b;
        sb7.append(str2);
        sb7.append(",");
        xVar.b("apiLevel", sb7.toString());
        xVar.b("memoryClass", bVarB.f379323c + ",");
        xVar.b("totalMemory", bVarB.f379324d + ",");
        xVar.b("maxCpu", bVarB.f379325e + ",");
        xVar.b("screenW", bVarB.f379326f + ",");
        xVar.b("screenH", bVarB.f379327g + ",");
        xVar2.b("model", str + ",");
        xVar2.b("apiLevel", str2 + ",");
        xVar2.b("memoryClass", bVarB.f379323c + ",");
        xVar2.b("totalMemory", bVarB.f379324d + ",");
        xVar2.b("maxCpu", bVarB.f379325e + ",");
        xVar2.b("screenW", bVarB.f379326f + ",");
        xVar2.b("screenH", bVarB.f379327g + ",");
        xVar.b("cropx", bVarB.f379332l + ",");
        xVar.b("cropy", bVarB.f379333m + ",");
        xVar.b("previewx", bVarB.f379334n + ",");
        xVar.b("previewy", bVarB.f379335o + ",");
        xVar.b("encoderx", bVarB.f379336p + ",");
        xVar.b("encodery", bVarB.f379337q + ",");
        xVar.b(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, bVarB.f379338r + ",");
        xVar.b("deviceoutfps", bVarB.f379339s + ",");
        xVar.b("recordfps", bVarB.f379340t + ",");
        xVar.b("recordertype", bVarB.f379341u + ",");
        xVar.b("videoBitrate", bVarB.f379342v + ",");
        xVar.b("needRotateEachFrame", bVarB.f379343w + ",");
        xVar.b("isNeedRealtimeScale", bVarB.f379344x + ",");
        xVar.b("resolutionLimit", bVarB.f379345y + ",");
        xVar.b("outfps", bVarB.f379346z + ",");
        xVar.b("recordTime", bVarB.A + ",");
        xVar.b("avgcpu", bVarB.B + ",");
        xVar.b("outx", bVarB.C + ",");
        xVar.b("outy", bVarB.D + ",");
        xVar.b("outbitrate", bVarB.E + ",");
        xVar.b("fileSize", bVarB.F + ",");
        xVar.b("wait2playtime", bVarB.G + ",");
        xVar.b("useback", bVarB.H + ",");
        Intent intentRegisterReceiver = a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
            i16 = (intExtra3 == 2 || intExtra3 == 5) ? 1 : 0;
            intExtra2 = intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1);
            intExtra = intentRegisterReceiver.getIntExtra("scale", -1);
        } else {
            intExtra = 0;
            i16 = 0;
            intExtra2 = 0;
        }
        m2.j("MicroMsg.CaptureStatistics", "battery %s %s %s", Integer.valueOf(i16), Integer.valueOf(intExtra2), Integer.valueOf(intExtra));
        xVar.b("mIsCharging", i16 + ",");
        xVar.b(oa.b.LEVEL, intExtra2 + ",");
        xVar.b("scale", intExtra + ",");
        xVar.b("createTime", System.currentTimeMillis() + ",");
        xVar2.b("prewViewlist1", bVarB.f379328h + ",");
        xVar2.b("pictureSize1", bVarB.f379329i + ",");
        xVar2.b("prewViewlist2", bVarB.f379330j + ",");
        xVar2.b("pictureSize2", bVarB.f379331k + ",");
        StringBuilder sb8 = new StringBuilder("report ");
        sb8.append(xVar.c());
        m2.j("MicroMsg.CaptureStatistics", sb8.toString(), null);
        xVar2.c();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.kvStat(13947, xVar.toString());
        g0Var.kvStat(13949, xVar2.toString());
        if (!z16) {
            g0Var.idkeyStat(440L, 124L, 1L, false);
            g0Var.idkeyStat(440L, 125L, j16, false);
            if (w.f379439d.f379369a == 1) {
                g0Var.idkeyStat(440L, 127L, j16, false);
                g0Var.idkeyStat(440L, 131L, j16, false);
                return;
            } else {
                g0Var.idkeyStat(440L, 126L, j16, false);
                g0Var.idkeyStat(440L, 130L, j16, false);
                return;
            }
        }
        g0Var.idkeyStat(440L, 119L, 1L, false);
        g0Var.idkeyStat(440L, 120L, j16, false);
        f0 f0Var = w.f379439d;
        int i17 = f0Var.f379375g;
        if (i17 == 720) {
            g0Var.idkeyStat(440L, 122L, j16, false);
            return;
        }
        if (f0Var.f379370b.f66753d < i17) {
            g0Var.idkeyStat(440L, 123L, j16, false);
        } else {
            g0Var.idkeyStat(440L, 121L, j16, false);
        }
    }

    public static void c() {
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markFFMpegInitError", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 7L, 1L, false);
    }

    public static void d() {
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecInitError", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 8L, 1L, false);
    }

    public static void e() {
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecMuxError", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 31L, 1L, false);
    }

    public static void f() {
        m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markMediaCodecYUVInitError", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 16L, 1L, false);
    }

    public static void g(String str, int i16, int i17) {
        try {
            if (w.f379439d != null) {
                int iOptInt = new JSONObject(SightVideoJNI.getSimpleMp4InfoVFS(str)).optInt("videoBitrate");
                if (i17 == 1) {
                    if (i16 == 1) {
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.idkeyStat(440L, 189L, iOptInt, false);
                        g0Var.idkeyStat(440L, 190L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var2.idkeyStat(440L, 184L, iOptInt, false);
                        g0Var2.idkeyStat(440L, 185L, 1L, false);
                    }
                } else if (i17 == 2) {
                    if (i16 == 1) {
                        com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var3.idkeyStat(440L, 194L, iOptInt, false);
                        g0Var3.idkeyStat(440L, 195L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var4.idkeyStat(440L, 199L, iOptInt, false);
                        g0Var4.idkeyStat(440L, 200L, 1L, false);
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightRecorderIDKeyStat", "markAfterCaptureFinish error: %s", e16.getMessage());
        }
    }
}
