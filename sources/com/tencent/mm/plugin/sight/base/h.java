package com.tencent.mm.plugin.sight.base;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import rj.w;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: b */
    public static final g f152661b = new g(null);

    /* renamed from: c */
    public static final Object f152662c = new Object();

    /* renamed from: a */
    public final int f152663a;

    public h(int i16) {
        this.f152663a = i16;
    }

    public static final h a(int i16, int i17, int i18, float f16, boolean z16, boolean z17) {
        h hVar;
        synchronized (f152662c) {
            hVar = new h(SightVideoJNI.initDataBufferForCapture(i16, i17, true, i18, f16, z16 ? 5 : 1, 8, 2, 23.0f, 0, true, z16, z17, c.b()));
        }
        return hVar;
    }

    public final int b(String str, int i16, float f16, boolean z16, int i17, int i18) throws Throwable {
        long jElapsedRealtime;
        synchronized (f152662c) {
            try {
                boolean z17 = x8.f182599a;
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                int iMuxVideo = SightVideoJNI.muxVideo(this.f152663a, w.a(str, false), i16, f16, z16, i17, i18);
                c.f(iMuxVideo, jElapsedRealtime);
                return iMuxVideo;
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (f152662c) {
            SightVideoJNI.releaseBigSightDataBuffer(this.f152663a);
        }
    }

    public final void d(ByteBuffer byteBuffer, int i16, long j16, int i17, int i18, int i19) {
        synchronized (f152662c) {
            if (i17 != -1 || i18 != -1) {
                SightVideoJNI.writeAACDataWithADTS(this.f152663a, byteBuffer, i16, j16, i17, i18, i19);
            } else if (i19 == -1) {
                SightVideoJNI.writeAACData(this.f152663a, byteBuffer, i16, j16);
            } else {
                SightVideoJNI.writeAACDataWithADTS(this.f152663a, byteBuffer, i16, j16, i17, i18, i19);
            }
        }
    }

    public final void f(long j16) {
        synchronized (f152662c) {
            SightVideoJNI.writeDtsData(this.f152663a, j16);
        }
    }

    public String toString() {
        String str = String.format("bufId:%s", Arrays.copyOf(new Object[]{Integer.valueOf(this.f152663a)}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
