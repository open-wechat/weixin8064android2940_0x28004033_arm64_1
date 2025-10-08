package w63;

import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class y0 {

    /* renamed from: d */
    public final int f389392d;

    /* renamed from: e */
    public final int f389393e;

    /* renamed from: f */
    public final boolean f389394f;

    /* renamed from: g */
    public boolean f389395g;

    /* renamed from: h */
    public final int f389396h;

    /* renamed from: a */
    public int f389389a = -1;

    /* renamed from: b */
    public volatile int f389390b = 0;

    /* renamed from: c */
    public long f389391c = 0;

    /* renamed from: i */
    public int f389397i = -1;

    public y0(boolean z16, int i16, int i17, int i18, boolean z17) {
        this.f389396h = -1;
        this.f389394f = z16;
        this.f389396h = i16;
        this.f389392d = i17;
        this.f389393e = i18;
        this.f389395g = z17;
        m2.j("MicroMsg.MMSightX264YUVRecorder", "create MMSightX264YUVRecorder, needRotateEachFrame: %s, initRotate: %s, targetWidth: %s, targetHeight: %s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public long a() {
        if (0 != this.f389391c) {
            return System.currentTimeMillis() - this.f389391c;
        }
        m2.s("MicroMsg.MMSightX264YUVRecorder", "do not start record", null);
        return 0L;
    }

    public int b(int i16, int i17) {
        if (i16 < 0) {
            m2.e("MicroMsg.MMSightX264YUVRecorder", "init error, yuv buffer id error", null);
            return -1;
        }
        this.f389389a = i16;
        synchronized (y0.class) {
            this.f389390b = 0;
        }
        this.f389391c = 0L;
        return 0;
    }

    public void c() {
        synchronized (y0.class) {
            this.f389390b = 0;
        }
        this.f389391c = 0L;
    }

    public void d(byte[] bArr, int i16, int i17, int i18) {
        boolean z16;
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        if (this.f389389a < 0) {
            m2.e("MicroMsg.MMSightX264YUVRecorder", "write data error, yuv buffer id error", null);
            return;
        }
        synchronized (y0.class) {
            this.f389390b++;
        }
        int iMax = this.f389396h;
        boolean z18 = this.f389394f;
        if (z18) {
            int i19 = this.f389397i;
            if (i19 != -1) {
                iMax = i19;
            }
            z16 = z18;
        } else {
            int i26 = this.f389397i;
            if (i26 == -1 || i26 == iMax) {
                z16 = false;
            } else {
                iMax = Math.max(0, iMax <= 180 ? i26 - iMax : i26 + (360 - iMax));
                z16 = true;
                if (iMax >= 360) {
                    iMax = 0;
                }
            }
        }
        SightVideoJNI.setRotateForBufId(this.f389389a, iMax);
        int i27 = (!z16 ? !(iMax == 0 || iMax == 180) : iMax == 0 || iMax == 180) ? this.f389393e : this.f389392d;
        int i28 = (!z16 ? !(iMax == 0 || iMax == 180) : iMax == 0 || iMax == 180) ? this.f389392d : this.f389393e;
        int i29 = (!z16 ? !(iMax == 0 || iMax == 180) : iMax == 0 || iMax == 180) ? i18 : i17;
        int i36 = (!z16 ? !(iMax == 0 || iMax == 180) : iMax == 0 || iMax == 180) ? i17 : i18;
        boolean z19 = (i29 == i27 && i36 == i28) ? false : true;
        if (this.f389395g) {
            SightVideoJNI.mirrorCameraData(bArr, i29, i36, true);
        }
        SightVideoJNI.writeYuvDataForMMSight(this.f389389a, bArr, i16, i27, i28, z16, z19, i29, i36);
        SystemClock.elapsedRealtime();
    }
}
