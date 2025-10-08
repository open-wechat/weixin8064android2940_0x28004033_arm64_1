package com.tencent.mm.plugin.scanner.util;

import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wechat.aff.iam_scan.w;
import go3.a1;
import go3.z0;
import iw1.c0;
import iw1.e0;
import java.util.Arrays;
import oy1.e;
import wd5.f;
import wd5.i;

/* loaded from: classes13.dex */
public class ScanCameraLightDetector {

    /* renamed from: l */
    public static final ScanCameraLightDetector f150460l = new ScanCameraLightDetector();

    /* renamed from: b */
    public String f150462b;

    /* renamed from: c */
    public int f150463c;

    /* renamed from: e */
    public HandlerThread f150465e;

    /* renamed from: f */
    public q3 f150466f;

    /* renamed from: a */
    public int f150461a = 50;

    /* renamed from: d */
    public long f150464d = -1;

    /* renamed from: g */
    public boolean f150467g = false;

    /* renamed from: h */
    public int f150468h = 72;

    /* renamed from: i */
    public int f150469i = 0;

    /* renamed from: j */
    public long f150470j = 0;

    /* renamed from: k */
    public boolean f150471k = false;

    public static boolean a(ScanCameraLightDetector scanCameraLightDetector, byte[] bArr, int i16, int i17) {
        int i18;
        boolean z16;
        int i19;
        boolean z17;
        int i26;
        int i27;
        int i28;
        int i29;
        scanCameraLightDetector.getClass();
        if (x8.M0(bArr) || bArr.length <= (i18 = i16 * i17)) {
            return false;
        }
        int iCalcLumNative = calcLumNative(bArr, i16, i17);
        boolean z18 = iCalcLumNative < scanCameraLightDetector.f150461a;
        if (scanCameraLightDetector.f150467g) {
            if (bArr.length < i18) {
                m2.e("MicroMsg.ScanCameraLightDetector", "YUV data too small", null);
                z17 = z18;
                z16 = false;
                i19 = 0;
            } else {
                double[] dArr = new double[4];
                int i36 = 0;
                for (int i37 = 4; i36 < i37; i37 = 4) {
                    if (i36 < 2) {
                        i27 = (i36 * i16) / 2;
                        i28 = ((i36 + 1) * i16) / 2;
                        i29 = i17 / 2;
                        i26 = 0;
                    } else {
                        i26 = i17 / 2;
                        i27 = ((i36 - 2) * i16) / 2;
                        i28 = ((i36 - 1) * i16) / 2;
                        i29 = i17;
                    }
                    int i38 = 0;
                    boolean z19 = z18;
                    long j16 = 0;
                    while (i26 < i29) {
                        int i39 = i27;
                        while (i39 < i28) {
                            j16 += bArr[(i26 * i16) + i39] & 255;
                            i38++;
                            i39++;
                            i27 = i27;
                            i28 = i28;
                        }
                        i26++;
                    }
                    dArr[i36] = Math.round((i38 > 0 ? j16 / i38 : 0.0d) * 100.0d) / 100.0d;
                    i36++;
                    z18 = z19;
                }
                z17 = z18;
                m2.j("MicroMsg.ScanCameraLightDetector", "lum light chunking: " + Arrays.toString(dArr), null);
                z16 = false;
                double d16 = dArr[0];
                for (int i46 = 1; i46 < 4; i46++) {
                    double d17 = dArr[i46];
                    if (d17 < d16) {
                        d16 = d17;
                    }
                }
                i19 = (int) d16;
            }
            z18 = i19 < scanCameraLightDetector.f150461a ? true : z17;
        } else {
            z16 = false;
            i19 = 0;
        }
        if (iCalcLumNative < scanCameraLightDetector.f150468h) {
            z16 = true;
        }
        long j17 = scanCameraLightDetector.f150470j;
        int i47 = scanCameraLightDetector.f150469i;
        long j18 = (j17 * i47) + iCalcLumNative;
        int i48 = i47 + 1;
        scanCameraLightDetector.f150469i = i48;
        long j19 = j18 / i48;
        scanCameraLightDetector.f150470j = j19;
        int i49 = (int) j19;
        if (scanCameraLightDetector.f150471k) {
            w.f202924b.e(true, i49);
        } else {
            w.f202924b.e(z16, i49);
        }
        m2.j("MicroMsg.ScanCameraLightDetector", "lum light: %s, lum new light: %s(%s), darkMode: %s, lum avg: %s", Integer.valueOf(iCalcLumNative), Integer.valueOf(i19), Boolean.valueOf(scanCameraLightDetector.f150467g), Boolean.valueOf(z16), Integer.valueOf(i49));
        return z18;
    }

    private static native int calcLumNative(byte[] bArr, int i16, int i17);

    public void b(byte[] bArr, int i16, int i17) {
        HandlerThread handlerThread;
        long j16 = this.f150464d;
        if (j16 >= 0) {
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 < 1000) {
                return;
            }
        }
        if (this.f150466f == null || (handlerThread = this.f150465e) == null || !handlerThread.isAlive()) {
            return;
        }
        a1 a1Var = new a1(this, null);
        a1Var.f254815a = bArr;
        a1Var.f254816b = i16;
        a1Var.f254817c = i17;
        Message messageObtain = Message.obtain();
        messageObtain.what = 233;
        messageObtain.obj = a1Var;
        this.f150466f.sendMessage(messageObtain);
        boolean z17 = x8.f182599a;
        this.f150464d = SystemClock.elapsedRealtime();
    }

    public final void c() {
        m2.j("MicroMsg.ScanCameraLightDetector", "initDetectThread", null);
        d();
        this.f150469i = 0;
        this.f150470j = 0L;
        this.f150471k = false;
        this.f150467g = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_scan_service_torch_chunking_opt, false);
        this.f150461a = ((e) ((e0) n0.c(e0.class))).sa(c0.clicfg_scan_service_yuv_dark_threshold, 50);
        this.f150468h = ((e) ((e0) n0.c(e0.class))).sa(c0.clicfg_scan_service_dark_mode_threshold, 72);
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = f.a("ScanCameraLightDetector_detectThread", 5);
        this.f150465e = handlerThreadA;
        handlerThreadA.start();
        this.f150466f = new z0(this, this.f150465e.getLooper());
    }

    public void d() {
        try {
            this.f150464d = -1L;
            HandlerThread handlerThread = this.f150465e;
            if (handlerThread != null) {
                handlerThread.quit();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCameraLightDetector", e16, "stop error: %s", e16.getMessage());
        }
    }
}
