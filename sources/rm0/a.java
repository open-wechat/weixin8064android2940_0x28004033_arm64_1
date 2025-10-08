package rm0;

import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import di5.q;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.o;
import um0.i;

/* loaded from: classes13.dex */
public abstract class a {
    public Point A;
    public Point B;

    /* renamed from: a */
    public int f346931a;

    /* renamed from: b */
    public int f346932b;

    /* renamed from: c */
    public int f346933c;

    /* renamed from: d */
    public int f346934d;

    /* renamed from: e */
    public int f346935e;

    /* renamed from: f */
    public int f346936f;

    /* renamed from: g */
    public final FloatBuffer f346937g;

    /* renamed from: h */
    public final FloatBuffer f346938h;

    /* renamed from: i */
    public lm0.c f346939i;

    /* renamed from: j */
    public lm0.a f346940j;

    /* renamed from: k */
    public ByteBuffer f346941k;

    /* renamed from: l */
    public final float[] f346942l;

    /* renamed from: m */
    public l f346943m;

    /* renamed from: n */
    public int f346944n;

    /* renamed from: o */
    public boolean f346945o;

    /* renamed from: p */
    public boolean f346946p;

    /* renamed from: q */
    public Rect f346947q;

    /* renamed from: r */
    public l f346948r;

    /* renamed from: s */
    public l f346949s;

    /* renamed from: t */
    public q f346950t;

    /* renamed from: u */
    public boolean f346951u;

    /* renamed from: v */
    public volatile boolean f346952v;

    /* renamed from: w */
    public boolean f346953w;

    /* renamed from: x */
    public int f346954x;

    /* renamed from: y */
    public int f346955y;

    /* renamed from: z */
    public final LinkedBlockingQueue f346956z;

    public a(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f346931a = i16;
        this.f346932b = i17;
        this.f346933c = i18;
        this.f346934d = i19;
        this.f346935e = i26;
        this.f346936f = i27;
        um0.g gVar = i.f374260a;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        o.f(floatBufferAsFloatBuffer, "asFloatBuffer(...)");
        this.f346937g = floatBufferAsFloatBuffer;
        um0.g gVar2 = i.f374260a;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        o.f(floatBufferAsFloatBuffer2, "asFloatBuffer(...)");
        this.f346938h = floatBufferAsFloatBuffer2;
        this.f346942l = new float[16];
        this.f346951u = true;
        this.f346954x = -1;
        this.f346955y = -1;
        this.f346956z = new LinkedBlockingQueue();
        this.A = new Point(0, this.f346932b);
        this.B = new Point(this.f346931a, 0);
        int i28 = this.f346935e;
        if (i28 == 2) {
            this.f346939i = lm0.b.b(true, 3L);
            this.f346940j = lm0.b.f298742a.a(3L);
        } else if (i28 == 3) {
            h();
        }
    }

    public void f() {
        IntBuffer intBufferAsIntBuffer;
        if (!this.f346952v || !this.f346953w) {
            int i16 = this.f346935e;
            if (i16 == 3) {
                if (this.f346941k == null) {
                    h();
                }
                ByteBuffer byteBuffer = this.f346941k;
                if (byteBuffer != null) {
                    if (byteBuffer != null) {
                        byteBuffer.clear();
                    }
                    GLES20.glReadPixels(0, 0, this.f346933c, this.f346934d, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f346941k);
                    GLES20.glFinish();
                    l lVar = this.f346948r;
                    if (lVar != null) {
                        ByteBuffer byteBuffer2 = this.f346941k;
                        intBufferAsIntBuffer = byteBuffer2 != null ? byteBuffer2.asIntBuffer() : null;
                        o.d(intBufferAsIntBuffer);
                        lVar.invoke(intBufferAsIntBuffer);
                    }
                }
            } else if (i16 == 2) {
                GLES20.glBindFramebuffer(36160, 0);
            }
            GLES20.glUseProgram(0);
            GLES20.glBindFramebuffer(36160, 0);
            return;
        }
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        this.f346953w = false;
        if (this.f346956z.size() < 2 && this.f346954x > 0 && this.f346955y > 0) {
            LinkedBlockingQueue linkedBlockingQueue = this.f346956z;
            if (linkedBlockingQueue.size() < 2) {
                if (this.f346951u) {
                    int size = 2 - linkedBlockingQueue.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        linkedBlockingQueue.add(ByteBuffer.allocateDirect(this.f346954x * this.f346955y * 4).order(ByteOrder.nativeOrder()));
                    }
                } else {
                    int size2 = 2 - linkedBlockingQueue.size();
                    for (int i18 = 0; i18 < size2; i18++) {
                        linkedBlockingQueue.add(ByteBuffer.allocate(this.f346954x * this.f346955y * 4).order(ByteOrder.nativeOrder()));
                    }
                }
            }
        }
        if (this.f346956z.size() < 2 || this.f346954x < 0 || this.f346955y < 0) {
            this.f346952v = false;
            return;
        }
        lm0.a aVar = this.f346940j;
        if (aVar != null) {
            GLES20.glBindFramebuffer(36160, aVar.f298738e);
        }
        ByteBuffer byteBufferOrder = this.f346956z.size() > 0 ? (ByteBuffer) this.f346956z.take() : ByteBuffer.allocate(this.f346954x * this.f346955y * 4).order(ByteOrder.nativeOrder());
        if (byteBufferOrder != null) {
            byteBufferOrder.position(0);
        }
        GLES20.glReadPixels(0, 0, this.f346954x, this.f346955y, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, byteBufferOrder);
        GLES20.glFinish();
        l lVar2 = this.f346949s;
        if (lVar2 != null) {
            o.d(byteBufferOrder);
            lVar2.invoke(byteBufferOrder);
        }
        q qVar = this.f346950t;
        if (qVar != null) {
            o.d(byteBufferOrder);
            qVar.invoke(byteBufferOrder, Integer.valueOf(this.f346954x), Integer.valueOf(this.f346955y));
        }
        l lVar3 = this.f346948r;
        if (lVar3 != null) {
            intBufferAsIntBuffer = byteBufferOrder != null ? byteBufferOrder.asIntBuffer() : null;
            o.d(intBufferAsIntBuffer);
            lVar3.invoke(intBufferAsIntBuffer);
        }
        GLES20.glBindFramebuffer(36160, 0);
        this.f346952v = false;
        if (this.f346956z.size() < 2) {
            this.f346956z.add(byteBufferOrder);
        }
    }

    public void g() {
        float[] fArr = this.f346942l;
        Matrix.setIdentityM(fArr, 0);
        l lVar = this.f346943m;
        if (lVar != null) {
            lVar.invoke(fArr);
        }
        Matrix.rotateM(this.f346942l, 0, this.f346944n, 0.0f, 0.0f, -1.0f);
        if (this.f346945o || this.f346935e == 3) {
            int i16 = this.f346944n;
            if (i16 == 90 || i16 == 270) {
                Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            } else {
                Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
            }
        } else {
            Matrix.scaleM(fArr, 0, 1.0f, 1.0f, 1.0f);
        }
        if (this.f346946p) {
            Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        }
        if (this.f346936f == 5) {
            i(this.f346933c / this.f346934d, this.f346931a / this.f346932b);
        }
        m();
        v();
    }

    public final void h() {
        int i16;
        int i17 = this.f346933c;
        if (i17 <= 0 || (i16 = this.f346934d) <= 0 || this.f346941k != null) {
            return;
        }
        this.f346941k = ByteBuffer.allocateDirect(i17 * i16 * 4).order(ByteOrder.nativeOrder());
    }

    public final void i(float f16, float f17) {
        float f18;
        float f19;
        float f26;
        float f27;
        if (f17 > f16) {
            float f28 = f17 / f16;
            f26 = -f28;
            f27 = f28;
            f18 = -1.0f;
            f19 = 1.0f;
        } else {
            float f29 = (-f16) / f17;
            f18 = f29;
            f19 = -f29;
            f26 = -1.0f;
            f27 = 1.0f;
        }
        Matrix.orthoM(this.f346942l, 0, f18, f19, f26, f27, 1.0f, -1.0f);
    }

    public void j(boolean z16) {
        this.f346946p = z16;
    }

    public final String k() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f346933c);
        sb6.append(',');
        sb6.append(this.f346934d);
        return sb6.toString();
    }

    public final String l() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f346931a);
        sb6.append(',');
        sb6.append(this.f346932b);
        return sb6.toString();
    }

    public void m() {
        float f16;
        float f17;
        float f18;
        if (this.f346936f == 2) {
            int i16 = this.f346944n;
            boolean z16 = i16 == 90 || i16 == 270;
            Point point = this.B;
            int i17 = point.x;
            Point point2 = this.A;
            int i18 = i17 - point2.x;
            int i19 = point2.y - point.y;
            int i26 = z16 ? i19 : i18;
            if (!z16) {
                i18 = i19;
            }
            int i27 = this.f346933c;
            float f19 = i26;
            float f26 = i27 / f19;
            int i28 = this.f346934d;
            float f27 = i18;
            float f28 = i28 / f27;
            float f29 = 0.0f;
            if (f26 < f28) {
                f18 = 0.0f;
                f29 = f19 - (i27 / f28);
            } else {
                f18 = f26 > f28 ? f27 - (i28 / f26) : 0.0f;
            }
            this.f346954x = i26 - ((int) f29);
            this.f346955y = i18 - ((int) f18);
        }
        FloatBuffer floatBuffer = this.f346937g;
        floatBuffer.position(0);
        floatBuffer.put(tm0.b.f365755a.a(this.f346936f, this.f346931a, this.f346932b, this.A, this.B, this.f346944n, this.f346933c, this.f346934d, this.f346947q));
        floatBuffer.position(0);
        FloatBuffer floatBuffer2 = this.f346938h;
        floatBuffer2.position(0);
        int i29 = this.f346936f;
        Point textureValidLTPoint = this.A;
        Point textureValidRBPoint = this.B;
        int i36 = this.f346944n;
        int i37 = this.f346933c;
        int i38 = this.f346934d;
        o.g(textureValidLTPoint, "textureValidLTPoint");
        o.g(textureValidRBPoint, "textureValidRBPoint");
        float[] fArrCopyOf = Arrays.copyOf(i.f374262c, 8);
        o.f(fArrCopyOf, "copyOf(...)");
        float f36 = -1.0f;
        float f37 = 1.0f;
        if (i29 == 6) {
            boolean z17 = i36 == 90 || i36 == 270;
            int i39 = textureValidRBPoint.x - textureValidLTPoint.x;
            int i46 = textureValidLTPoint.y - textureValidRBPoint.y;
            int i47 = z17 ? i46 : i39;
            if (!z17) {
                i39 = i46;
            }
            float f38 = i37;
            float f39 = i47;
            float f46 = f38 / f39;
            float f47 = i38;
            float f48 = i39;
            float f49 = f47 / f48;
            if (f46 > f49) {
                float f56 = (((f46 - f49) * f39) * 1.0f) / f38;
                f17 = 1.0f - f56;
                f16 = f56 - 1.0f;
            } else {
                float f57 = (((f49 - f46) * f48) * 1.0f) / f47;
                f16 = -1.0f;
                f36 = f57 - 1.0f;
                f17 = 1.0f;
                f37 = 1.0f - f57;
            }
        } else {
            f16 = -1.0f;
            f17 = 1.0f;
        }
        fArrCopyOf[0] = f36;
        fArrCopyOf[1] = f16;
        fArrCopyOf[2] = f37;
        fArrCopyOf[3] = f16;
        fArrCopyOf[4] = f36;
        fArrCopyOf[5] = f17;
        fArrCopyOf[6] = f37;
        fArrCopyOf[7] = f17;
        floatBuffer2.put(fArrCopyOf);
        floatBuffer2.position(0);
    }

    public void n() {
        m2.j("MicroMsg.GLTextureRenderProc", hashCode() + " release renderOutputTexture:" + this.f346939i + ", renderOutputTextureFbo:" + this.f346940j + ", drawWidth:" + this.f346933c + ", drawHeight:" + this.f346934d, null);
        lm0.c cVar = this.f346939i;
        if (cVar != null) {
            cVar.close();
        }
        lm0.a aVar = this.f346940j;
        if (aVar != null) {
            aVar.close();
        }
    }

    public void o() {
        g();
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        p();
        f();
    }

    public abstract void p();

    public void q(byte[] frame) {
        o.g(frame, "frame");
    }

    public void r(int i16) {
    }

    public void s(int i16) {
        this.f346944n = i16;
    }

    public final void t(int i16, int i17) {
        if (i16 != this.f346954x || i17 != this.f346955y) {
            this.f346956z.clear();
        }
        this.f346954x = i16;
        this.f346955y = i17;
    }

    public void u(int i16, int i17) {
        if (this.f346933c != i16 || this.f346934d != i17) {
            m2.j("MicroMsg.GLTextureRenderProc", "updateDrawViewSize: current width=" + this.f346933c + ", height=" + this.f346934d + ". new width=" + i16 + ", height=" + i17, null);
        }
        this.f346934d = i17;
        this.f346933c = i16;
        t(i16, i17);
        if (this.f346935e == 3) {
            h();
        }
    }

    public final void v() {
        if (this.f346935e == 2) {
            if (this.f346939i == null) {
                this.f346939i = lm0.b.b(true, 3L);
                this.f346940j = lm0.b.f298742a.a(3L);
            }
            i.f374260a.b(this.f346940j, this.f346939i, this.f346933c, this.f346934d);
        }
        GLES20.glViewport(0, 0, this.f346933c, this.f346934d);
        if (this.f346952v) {
            if (this.f346939i == null) {
                this.f346939i = lm0.b.b(true, 3L);
                this.f346940j = lm0.b.f298742a.a(3L);
            }
            i.f374260a.b(this.f346940j, this.f346939i, this.f346954x, this.f346955y);
            GLES20.glViewport(0, 0, this.f346954x, this.f346955y);
            int i16 = this.f346944n;
            if (i16 == 90 || i16 == 270) {
                Matrix.scaleM(this.f346942l, 0, -1.0f, 1.0f, 1.0f);
            } else {
                Matrix.scaleM(this.f346942l, 0, 1.0f, -1.0f, 1.0f);
            }
            this.f346953w = true;
        }
    }

    public void w(int i16, int i17) {
        this.f346931a = i16;
        this.f346932b = i17;
        Point point = this.A;
        point.x = 0;
        point.y = i17;
        Point point2 = this.B;
        point2.x = i16;
        point2.y = 0;
    }
}
