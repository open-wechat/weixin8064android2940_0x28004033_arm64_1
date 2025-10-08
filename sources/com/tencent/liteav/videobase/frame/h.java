package com.tencent.liteav.videobase.frame;

import android.opengl.GLES20;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static final float[] f28306a = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: b, reason: collision with root package name */
    private static final float[] f28307b = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: c, reason: collision with root package name */
    private static final float[] f28308c = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};

    /* renamed from: d, reason: collision with root package name */
    private static final float[] f28309d = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: e, reason: collision with root package name */
    private int f28310e;

    /* renamed from: f, reason: collision with root package name */
    private int f28311f;

    /* renamed from: g, reason: collision with root package name */
    private final FloatBuffer f28312g;

    /* renamed from: h, reason: collision with root package name */
    private final FloatBuffer f28313h;

    /* renamed from: j, reason: collision with root package name */
    private GLConstants.GLScaleType f28315j;

    /* renamed from: n, reason: collision with root package name */
    private c f28319n;

    /* renamed from: i, reason: collision with root package name */
    private final com.tencent.liteav.videobase.a.a[] f28314i = new com.tencent.liteav.videobase.a.a[GLConstants.PixelFormatType.values().length];

    /* renamed from: k, reason: collision with root package name */
    private PixelFrame f28316k = null;

    /* renamed from: l, reason: collision with root package name */
    private com.tencent.liteav.videobase.b.a f28317l = null;

    /* renamed from: m, reason: collision with root package name */
    private com.tencent.liteav.videobase.a.a f28318m = null;

    /* renamed from: com.tencent.liteav.videobase.frame.h$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28320a;

        static {
            int[] iArr = new int[k.values().length];
            f28320a = iArr;
            try {
                iArr[k.ROTATION_90.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28320a[k.ROTATION_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28320a[k.ROTATION_270.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28320a[k.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public h(int i16, int i17) {
        this.f28310e = i16;
        this.f28311f = i17;
        float[] fArr = GLConstants.f28174d;
        this.f28312g = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr);
        this.f28313h = OpenGlUtils.createTextureCoordsBuffer(k.NORMAL, false, false);
    }

    private static float a(float f16) {
        return f16 == 0.0f ? 1.0f : 0.0f;
    }

    private void b() {
        PixelFrame pixelFrame = this.f28316k;
        if (pixelFrame == null) {
            return;
        }
        boolean z16 = pixelFrame.getRotation() == k.ROTATION_90 || this.f28316k.getRotation() == k.ROTATION_270;
        float fMax = Math.max((this.f28310e * 1.0f) / this.f28316k.getWidth(), (this.f28311f * 1.0f) / this.f28316k.getHeight());
        float fRound = (Math.round(r2 * fMax) * 1.0f) / this.f28310e;
        float fRound2 = (Math.round(r5 * fMax) * 1.0f) / this.f28311f;
        float[] fArr = GLConstants.f28174d;
        float[] fArr2 = new float[8];
        if (this.f28316k.getPixelBufferType() == GLConstants.a.TEXTURE_OES) {
            a(fArr2, this.f28316k.getRotation(), this.f28316k.isMirrorHorizontal(), this.f28316k.isMirrorVertical());
        } else {
            OpenGlUtils.initTextureCoordsBuffer(fArr2, this.f28316k.getRotation(), this.f28316k.isMirrorHorizontal(), this.f28316k.isMirrorVertical());
        }
        GLConstants.GLScaleType gLScaleType = this.f28315j;
        if (gLScaleType == GLConstants.GLScaleType.CENTER_CROP) {
            float f16 = (1.0f - (z16 ? 1.0f / fRound2 : 1.0f / fRound)) / 2.0f;
            float f17 = (1.0f - (z16 ? 1.0f / fRound : 1.0f / fRound2)) / 2.0f;
            fArr2[0] = a(fArr2[0], f16);
            fArr2[1] = a(fArr2[1], f17);
            fArr2[2] = a(fArr2[2], f16);
            fArr2[3] = a(fArr2[3], f17);
            fArr2[4] = a(fArr2[4], f16);
            fArr2[5] = a(fArr2[5], f17);
            fArr2[6] = a(fArr2[6], f16);
            fArr2[7] = a(fArr2[7], f17);
        } else if (gLScaleType == GLConstants.GLScaleType.FIT_CENTER) {
            fArr = new float[]{fArr[0] / fRound2, fArr[1] / fRound, fArr[2] / fRound2, fArr[3] / fRound, fArr[4] / fRound2, fArr[5] / fRound, fArr[6] / fRound2, fArr[7] / fRound};
        }
        this.f28312g.clear();
        this.f28312g.put(fArr).position(0);
        this.f28313h.clear();
        this.f28313h.put(fArr2).position(0);
    }

    private void c() {
        if (this.f28318m != null) {
            return;
        }
        com.tencent.liteav.videobase.a.a aVar = new com.tencent.liteav.videobase.a.a();
        this.f28318m = aVar;
        aVar.a();
    }

    private void d() {
        com.tencent.liteav.videobase.b.a aVar = this.f28317l;
        if (aVar != null) {
            aVar.c();
            this.f28317l = null;
        }
        com.tencent.liteav.videobase.a.a aVar2 = this.f28318m;
        if (aVar2 != null) {
            aVar2.c();
            this.f28318m = null;
        }
        c cVar = this.f28319n;
        if (cVar != null) {
            cVar.d();
            this.f28319n = null;
        }
        int i16 = 0;
        while (true) {
            com.tencent.liteav.videobase.a.a[] aVarArr = this.f28314i;
            if (i16 >= aVarArr.length) {
                LiteavLog.i("PixelFrameRenderer", "uninitialize GL components");
                return;
            }
            com.tencent.liteav.videobase.a.a aVar3 = aVarArr[i16];
            if (aVar3 != null) {
                aVar3.c();
                this.f28314i[i16] = null;
            }
            i16++;
        }
    }

    private static float a(float f16, float f17) {
        return f16 == 0.0f ? f17 : 1.0f - f17;
    }

    public final void a(PixelFrame pixelFrame, GLConstants.GLScaleType gLScaleType, d dVar) {
        if (pixelFrame != null && pixelFrame.isFrameDataValid()) {
            if (this.f28316k == null || a(pixelFrame, gLScaleType)) {
                this.f28315j = gLScaleType;
                this.f28316k = new PixelFrame(pixelFrame);
                d();
                b();
            }
            if (gLScaleType == GLConstants.GLScaleType.FIT_CENTER) {
                a(dVar);
            }
            if (this.f28316k.getPixelBufferType() == GLConstants.a.BYTE_BUFFER) {
                if (this.f28316k.getPixelFormatType() != GLConstants.PixelFormatType.RGBA) {
                    a(this.f28316k.getPixelFormatType(), dVar, pixelFrame.getBuffer(), pixelFrame.getColorRange(), pixelFrame.getColorSpace());
                    return;
                } else {
                    a(dVar, pixelFrame.getBuffer());
                    return;
                }
            }
            if (this.f28316k.getPixelBufferType() == GLConstants.a.BYTE_ARRAY) {
                if (this.f28316k.getPixelFormatType() != GLConstants.PixelFormatType.RGBA) {
                    a(this.f28316k.getPixelFormatType(), dVar, ByteBuffer.wrap(pixelFrame.getData()), pixelFrame.getColorRange(), pixelFrame.getColorSpace());
                    return;
                } else {
                    a(dVar, ByteBuffer.wrap(pixelFrame.getData()));
                    return;
                }
            }
            if (this.f28316k.getPixelBufferType() == GLConstants.a.TEXTURE_OES) {
                a(dVar, pixelFrame.getTextureId(), pixelFrame.getMatrix());
                return;
            } else {
                if (this.f28316k.getPixelBufferType() == GLConstants.a.TEXTURE_2D) {
                    a(dVar, pixelFrame.getTextureId());
                    return;
                }
                return;
            }
        }
        LiteavLog.w("PixelFrameRenderer", "renderFrame: pixelFrame is not valid");
    }

    public final void a() {
        this.f28316k = null;
        d();
    }

    private boolean a(PixelFrame pixelFrame, GLConstants.GLScaleType gLScaleType) {
        return (gLScaleType == this.f28315j && pixelFrame.getWidth() == this.f28316k.getWidth() && pixelFrame.getHeight() == this.f28316k.getHeight() && pixelFrame.getPixelBufferType() == this.f28316k.getPixelBufferType() && pixelFrame.getPixelFormatType() == this.f28316k.getPixelFormatType() && pixelFrame.isMirrorHorizontal() == this.f28316k.isMirrorHorizontal() && pixelFrame.isMirrorVertical() == this.f28316k.isMirrorVertical() && pixelFrame.getRotation() == this.f28316k.getRotation()) ? false : true;
    }

    private void a(d dVar, Buffer buffer) {
        int iOrdinal = GLConstants.PixelFormatType.RGBA.ordinal();
        com.tencent.liteav.videobase.a.a[] aVarArr = this.f28314i;
        if (aVarArr[iOrdinal] == null) {
            aVarArr[iOrdinal] = new com.tencent.liteav.videobase.b.b();
            this.f28314i[iOrdinal].a();
        }
        com.tencent.liteav.videobase.b.b bVar = (com.tencent.liteav.videobase.b.b) this.f28314i[iOrdinal];
        bVar.a(this.f28310e, this.f28311f);
        OpenGlUtils.glViewport(0, 0, this.f28310e, this.f28311f);
        if (this.f28316k.getRotation() != k.ROTATION_90 && this.f28316k.getRotation() != k.ROTATION_270) {
            bVar.a(buffer, this.f28316k.getWidth(), this.f28316k.getHeight());
        } else {
            bVar.a(buffer, this.f28316k.getHeight(), this.f28316k.getWidth());
        }
        bVar.a(-1, dVar, this.f28312g, this.f28313h);
    }

    private void a(GLConstants.PixelFormatType pixelFormatType, d dVar, ByteBuffer byteBuffer, GLConstants.ColorRange colorRange, GLConstants.ColorSpace colorSpace) {
        int iOrdinal = pixelFormatType.ordinal();
        com.tencent.liteav.videobase.a.a[] aVarArr = this.f28314i;
        if (aVarArr[iOrdinal] == null) {
            if (pixelFormatType == GLConstants.PixelFormatType.I420) {
                aVarArr[iOrdinal] = new com.tencent.liteav.videobase.c.a(colorRange, colorSpace);
            } else if (pixelFormatType == GLConstants.PixelFormatType.NV21) {
                aVarArr[iOrdinal] = new com.tencent.liteav.videobase.c.d();
            } else {
                aVarArr[iOrdinal] = new com.tencent.liteav.videobase.c.c();
            }
            this.f28314i[iOrdinal].a();
        }
        com.tencent.liteav.videobase.c.e eVar = (com.tencent.liteav.videobase.c.e) this.f28314i[iOrdinal];
        eVar.a(this.f28310e, this.f28311f);
        OpenGlUtils.glViewport(0, 0, this.f28310e, this.f28311f);
        if (this.f28316k.getRotation() != k.ROTATION_90 && this.f28316k.getRotation() != k.ROTATION_270) {
            eVar.a(byteBuffer, this.f28316k.getWidth(), this.f28316k.getHeight());
        } else {
            eVar.a(byteBuffer, this.f28316k.getHeight(), this.f28316k.getWidth());
        }
        eVar.a(-1, dVar, this.f28312g, this.f28313h);
    }

    private void a(d dVar, int i16, float[] fArr) {
        if (this.f28317l == null) {
            com.tencent.liteav.videobase.b.a aVar = new com.tencent.liteav.videobase.b.a();
            this.f28317l = aVar;
            aVar.a();
        }
        OpenGlUtils.glViewport(0, 0, this.f28310e, this.f28311f);
        com.tencent.liteav.videobase.b.a aVar2 = this.f28317l;
        aVar2.f28163h = fArr;
        aVar2.a(this.f28310e, this.f28311f);
        this.f28317l.a(i16, dVar, this.f28312g, this.f28313h);
    }

    private void a(d dVar, int i16) {
        c();
        OpenGlUtils.glViewport(0, 0, this.f28310e, this.f28311f);
        this.f28318m.a(this.f28310e, this.f28311f);
        this.f28318m.a(i16, dVar, this.f28312g, this.f28313h);
    }

    private void a(d dVar) {
        if (this.f28319n == null) {
            c cVar = new c();
            this.f28319n = cVar;
            cVar.a();
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        if (dVar == null) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glClear(16640);
            return;
        }
        this.f28319n.a(dVar.a());
        this.f28319n.b();
        GLES20.glClear(16640);
        OpenGlUtils.bindFramebuffer(36160, 0);
        this.f28319n.c();
    }

    private static void a(float[] fArr, k kVar, boolean z16, boolean z17) {
        float[] fArr2 = f28306a;
        if (kVar != null) {
            int i16 = AnonymousClass1.f28320a[kVar.ordinal()];
            if (i16 == 1) {
                fArr2 = f28307b;
            } else if (i16 == 2) {
                fArr2 = f28309d;
            } else if (i16 == 3) {
                fArr2 = f28308c;
            }
        }
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        if (z16) {
            fArr[0] = a(fArr[0]);
            fArr[2] = a(fArr[2]);
            fArr[4] = a(fArr[4]);
            fArr[6] = a(fArr[6]);
        }
        if (z17) {
            fArr[1] = a(fArr[1]);
            fArr[3] = a(fArr[3]);
            fArr[5] = a(fArr[5]);
            fArr[7] = a(fArr[7]);
        }
    }
}
