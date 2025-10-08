package ei3;

import android.graphics.Point;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import v55.c1;
import v55.y;
import v63.f0;
import v63.w;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a */
    public static final t f221688a = new t();

    /* renamed from: b */
    public static VideoTransPara f221689b = null;

    /* renamed from: c */
    public static int f221690c = -1;

    /* renamed from: d */
    public static boolean f221691d = false;

    /* renamed from: e */
    public static boolean f221692e = false;

    /* renamed from: f */
    public static int f221693f = 0;

    /* renamed from: g */
    public static int f221694g = -1;

    /* renamed from: h */
    public static int f221695h = -1;

    public static final void a(Point cropPreviewSize) {
        kotlin.jvm.internal.o.g(cropPreviewSize, "cropPreviewSize");
        int i16 = cropPreviewSize.x;
        int i17 = cropPreviewSize.y;
        m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen, cropPreviewWidth:" + i16 + ", cropPreviewHeight:" + i17 + ", recorderType:" + w.f379439d.f379369a + ", resolutionLimit:" + f221690c, null);
        VideoTransPara videoTransPara = f221689b;
        if (videoTransPara != null) {
            if (w.f379439d.f379369a == 1) {
                if (i17 > videoTransPara.f66753d) {
                    int i18 = f221690c;
                    if (i18 == 1080) {
                        videoTransPara.f66753d = i17 / 2;
                        m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen ffempg 1080p, videoWidth:" + videoTransPara.f66753d, null);
                    } else if (i18 == 720) {
                        videoTransPara.f66753d = (int) (i17 * 0.75d);
                        m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen ffempg 720p, videoWidth:" + videoTransPara.f66753d, null);
                    }
                    videoTransPara.f66754e = (int) ((i16 / i17) * videoTransPara.f66753d);
                } else {
                    m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen ffmpeg use crop preview size", null);
                    videoTransPara.f66753d = i17;
                    videoTransPara.f66754e = i16;
                }
                int i19 = videoTransPara.f66753d;
                if (i19 % 2 != 0) {
                    videoTransPara.f66753d = i19 - 1;
                }
                int i26 = videoTransPara.f66754e;
                if (i26 % 2 != 0) {
                    videoTransPara.f66754e = i26 - 1;
                }
                m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen ffmpeg final videoSize:" + videoTransPara.f66753d + 'x' + videoTransPara.f66754e, null);
                return;
            }
            int i27 = f221690c;
            if ((i27 == 720 || i27 == 540) && i17 < videoTransPara.f66753d) {
                m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen mediacodec 720p or 540p:" + f221690c + ", adjust video size", null);
                int i28 = f221690c;
                if (i28 == 540) {
                    videoTransPara.f66753d = i17;
                    m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen mediacodec 540p, videoWidth:" + videoTransPara.f66753d, null);
                } else if (i28 == 720) {
                    videoTransPara.f66753d = (int) (i17 * 0.75d);
                    m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen mediacodec 720p, videoWidth:" + videoTransPara.f66753d, null);
                }
                float f16 = i16 / i17;
                int i29 = videoTransPara.f66753d;
                videoTransPara.f66754e = (int) (f16 * i29);
                videoTransPara.f66753d = s63.d.a(i29);
                videoTransPara.f66754e = s63.d.a(videoTransPara.f66754e);
                m2.j("MicroMsg.SightRecordConfig", "afterCameraOpen final adjust video size:" + videoTransPara.f66753d + 'x' + videoTransPara.f66754e, null);
            }
        }
    }

    public final boolean b() {
        f0 f0Var = w.f379439d;
        if (f0Var == null || !f221692e) {
            return false;
        }
        boolean z16 = f0Var.f379369a == 1;
        Object objD = c1.f378898a.d(y.RepairerConfig_Media_CaptureCpuCrop_Int, 0);
        StringBuilder sb6 = new StringBuilder("cpuCrop: recorderTypeCpuCrop:");
        sb6.append(z16);
        sb6.append(", serverConfigUseCpuCrop:");
        sb6.append(f221691d);
        sb6.append(", swEnableHevc:");
        VideoTransPara videoTransPara = f221689b;
        sb6.append(videoTransPara != null ? Integer.valueOf(videoTransPara.K) : null);
        sb6.append(", hwEnableHevc:");
        VideoTransPara videoTransPara2 = f221689b;
        sb6.append(videoTransPara2 != null ? Integer.valueOf(videoTransPara2.f66752J) : null);
        sb6.append(", repairerConfig:");
        sb6.append(objD);
        m2.j("MicroMsg.SightRecordConfig", sb6.toString(), null);
        if (!kotlin.jvm.internal.o.b(objD, 0)) {
            return kotlin.jvm.internal.o.b(objD, 1);
        }
        if (!z16 && !f221691d) {
            VideoTransPara videoTransPara3 = f221689b;
            if (!(videoTransPara3 != null && videoTransPara3.K == 1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x02f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.modelcontrol.VideoTransPara r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.t.c(com.tencent.mm.modelcontrol.VideoTransPara, int, boolean):void");
    }

    public final String d() {
        return "cpuCrop:" + b() + ", recorderType:" + e() + ", resolutionLimit:" + f221690c + ", videoParams:" + f221689b;
    }

    public final int e() {
        Object objD = c1.f378898a.d(y.RepairerConfig_Media_CaptureSoft_Int, 0);
        if (!kotlin.jvm.internal.o.b(objD, 0)) {
            return kotlin.jvm.internal.o.b(objD, 1) ? 1 : 2;
        }
        f0 f0Var = w.f379439d;
        if (f0Var == null || !f221692e) {
            return 2;
        }
        return f0Var.f379369a;
    }
}
