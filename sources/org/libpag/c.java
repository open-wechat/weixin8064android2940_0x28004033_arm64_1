package org.libpag;

import android.graphics.Matrix;

/* loaded from: classes9.dex */
abstract class c {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f321647a;

        /* renamed from: b, reason: collision with root package name */
        int f321648b;

        /* renamed from: c, reason: collision with root package name */
        long f321649c;

        /* renamed from: d, reason: collision with root package name */
        private PAGDecoder f321650d;

        public synchronized boolean a() {
            return this.f321650d != null;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x000b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean b() {
            /*
                r1 = this;
                monitor-enter(r1)
                int r0 = r1.f321647a     // Catch: java.lang.Throwable -> Le
                if (r0 <= 0) goto Lb
                int r0 = r1.f321648b     // Catch: java.lang.Throwable -> Le
                if (r0 <= 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                monitor-exit(r1)
                return r0
            Le:
                r0 = move-exception
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.b():boolean");
        }

        public synchronized int c() {
            PAGDecoder pAGDecoder;
            pAGDecoder = this.f321650d;
            return pAGDecoder == null ? 0 : pAGDecoder.numFrames();
        }

        public synchronized void d() {
            PAGDecoder pAGDecoder = this.f321650d;
            if (pAGDecoder != null) {
                pAGDecoder.release();
                this.f321650d = null;
            }
        }

        public synchronized void e() {
            d();
            this.f321647a = 0;
            this.f321648b = 0;
            this.f321649c = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean a(int r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                org.libpag.PAGDecoder r0 = r1.f321650d     // Catch: java.lang.Throwable -> L10
                if (r0 == 0) goto Ld
                boolean r2 = r0.checkFrameChanged(r2)     // Catch: java.lang.Throwable -> L10
                if (r2 == 0) goto Ld
                r2 = 1
                goto Le
            Ld:
                r2 = 0
            Le:
                monitor-exit(r1)
                return r2
            L10:
                r2 = move-exception
                monitor-exit(r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(int):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean a(int r2, android.hardware.HardwareBuffer r3) {
            /*
                r1 = this;
                monitor-enter(r1)
                org.libpag.PAGDecoder r0 = r1.f321650d     // Catch: java.lang.Throwable -> L12
                if (r0 == 0) goto Lf
                if (r3 == 0) goto Lf
                boolean r2 = r0.readFrame(r2, r3)     // Catch: java.lang.Throwable -> L12
                if (r2 == 0) goto Lf
                r2 = 1
                goto L10
            Lf:
                r2 = 0
            L10:
                monitor-exit(r1)
                return r2
            L12:
                r2 = move-exception
                monitor-exit(r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(int, android.hardware.HardwareBuffer):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean a(android.graphics.Bitmap r2, int r3) {
            /*
                r1 = this;
                monitor-enter(r1)
                org.libpag.PAGDecoder r0 = r1.f321650d     // Catch: java.lang.Throwable -> L12
                if (r0 == 0) goto Lf
                if (r2 == 0) goto Lf
                boolean r2 = r0.copyFrameTo(r2, r3)     // Catch: java.lang.Throwable -> L12
                if (r2 == 0) goto Lf
                r2 = 1
                goto L10
            Lf:
                r2 = 0
            L10:
                monitor-exit(r1)
                return r2
            L12:
                r2 = move-exception
                monitor-exit(r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(android.graphics.Bitmap, int):boolean");
        }

        public synchronized boolean a(PAGComposition pAGComposition, int i16, int i17, float f16) {
            float f17;
            int iHeight;
            if (pAGComposition == null || i16 <= 0 || i17 <= 0 || f16 <= 0.0f) {
                return false;
            }
            if (pAGComposition.width() >= pAGComposition.height()) {
                f17 = i16 * 1.0f;
                iHeight = pAGComposition.width();
            } else {
                f17 = i17 * 1.0f;
                iHeight = pAGComposition.height();
            }
            PAGDecoder pAGDecoderMake = PAGDecoder.Make(pAGComposition, f16, f17 / iHeight);
            this.f321650d = pAGDecoderMake;
            this.f321647a = pAGDecoderMake.width();
            this.f321648b = this.f321650d.height();
            this.f321649c = pAGComposition.duration();
            return true;
        }
    }

    public static double a(int i16, int i17) {
        if (i17 <= 1 || i16 < 0) {
            return 0.0d;
        }
        if (i16 >= i17 - 1) {
            return 1.0d;
        }
        return ((i16 * 1.0d) + 0.1d) / i17;
    }

    public static Matrix a(int i16, int i17, int i18, int i19, int i26) {
        Matrix matrix = new Matrix();
        if (i16 != 0 && i17 > 0 && i18 > 0 && i19 > 0 && i26 > 0) {
            float f16 = i19;
            float f17 = i17;
            float f18 = (f16 * 1.0f) / f17;
            float f19 = i26;
            float f26 = i18;
            float f27 = (1.0f * f19) / f26;
            if (i16 == 1) {
                matrix.setScale(f18, f27);
            } else if (i16 != 3) {
                float fMin = Math.min(f18, f27);
                matrix.setScale(fMin, fMin);
                if (f18 < f27) {
                    matrix.postTranslate(0.0f, (f19 - (f26 * fMin)) * 0.5f);
                } else {
                    matrix.postTranslate((f16 - (f17 * fMin)) * 0.5f, 0.0f);
                }
            } else {
                float fMax = Math.max(f18, f27);
                matrix.setScale(fMax, fMax);
                if (f18 > f27) {
                    matrix.postTranslate(0.0f, (f19 - (f26 * fMax)) * 0.5f);
                } else {
                    matrix.postTranslate((f16 - (f17 * fMax)) * 0.5f, 0.0f);
                }
            }
        }
        return matrix;
    }

    private static double a(double d16, double d17) {
        return d16 - (((int) Math.floor(d16 / d17)) * d17);
    }

    public static int a(double d16, int i16) {
        if (i16 <= 1) {
            return 0;
        }
        double dA = a(d16, 1.0d);
        if (dA <= 0.0d && d16 != 0.0d) {
            dA += 1.0d;
        }
        int iFloor = (int) Math.floor(dA * i16);
        return iFloor == i16 ? i16 - 1 : iFloor;
    }
}
