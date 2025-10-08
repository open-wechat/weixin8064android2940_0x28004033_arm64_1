package td4;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import k65.n;
import kotlin.jvm.internal.o;
import um0.i;

/* loaded from: classes13.dex */
public class g implements GLSurfaceView.Renderer {

    /* renamed from: a, reason: collision with root package name */
    public volatile c f363758a;

    /* renamed from: b, reason: collision with root package name */
    public volatile b f363759b;

    /* renamed from: q, reason: collision with root package name */
    public boolean f363774q;

    /* renamed from: r, reason: collision with root package name */
    public int f363775r;

    /* renamed from: x, reason: collision with root package name */
    public n f363781x;

    /* renamed from: c, reason: collision with root package name */
    public int f363760c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f363761d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f363762e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f363763f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f363764g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f363765h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f363766i = 0;

    /* renamed from: j, reason: collision with root package name */
    public boolean f363767j = false;

    /* renamed from: k, reason: collision with root package name */
    public int f363768k = 3;

    /* renamed from: l, reason: collision with root package name */
    public ByteBuffer f363769l = ByteBuffer.allocate(0);

    /* renamed from: m, reason: collision with root package name */
    public ByteBuffer f363770m = ByteBuffer.allocate(0);

    /* renamed from: n, reason: collision with root package name */
    public ByteBuffer f363771n = ByteBuffer.allocate(0);

    /* renamed from: o, reason: collision with root package name */
    public ByteBuffer f363772o = ByteBuffer.allocate(0);

    /* renamed from: p, reason: collision with root package name */
    public ByteBuffer f363773p = ByteBuffer.allocate(0);

    /* renamed from: s, reason: collision with root package name */
    public int f363776s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f363777t = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f363778u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f363779v = false;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f363780w = false;

    /* renamed from: y, reason: collision with root package name */
    public int f363782y = 5;

    /* renamed from: z, reason: collision with root package name */
    public float f363783z = 0.0f;
    public int A = 0;
    public int B = 0;
    public int C = 0;

    public boolean a() {
        m2.o("MicroMsg.VoipRenderer", "attachGLContext isContextAttached:%b, mHProgram:%s", Boolean.valueOf(this.f363767j), this.f363759b);
        if (!this.f363767j && this.f363759b != null) {
            try {
                this.f363759b.a();
                this.f363767j = true;
                m2.j("MicroMsg.VoipRenderer", "attachGLContext done!", null);
            } catch (Exception e16) {
                this.f363767j = false;
                m2.n("MicroMsg.VoipRenderer", e16, "attachGLContext error!", new Object[0]);
            }
        }
        return this.f363767j;
    }

    public void b(int i16, int i17, float[] fArr, float[] fArr2) {
        float f16;
        int i18 = this.f363760c;
        int i19 = i17 * i18;
        int i26 = this.f363761d;
        float f17 = 0.0f;
        if (i19 < i16 * i26) {
            f16 = 0.5f - (((i17 * 1.0f) * i18) / ((i16 * 2.0f) * i26));
        } else {
            f17 = 0.5f - (((i16 * 1.0f) * i26) / ((i17 * 2.0f) * i18));
            f16 = 0.0f;
        }
        fArr2[0] = f17;
        float f18 = 1.0f - f16;
        fArr2[1] = f18;
        float f19 = 1.0f - f17;
        fArr2[2] = f19;
        fArr2[3] = f18;
        fArr2[4] = f17;
        fArr2[5] = f16;
        fArr2[6] = f19;
        fArr2[7] = f16;
        fArr[0] = -1.0f;
        fArr[1] = 1.0f;
        fArr[2] = -1.0f;
        fArr[3] = -1.0f;
        fArr[4] = 1.0f;
        fArr[5] = 1.0f;
        fArr[6] = 1.0f;
        fArr[7] = -1.0f;
        if (this.f363759b != null) {
            b bVar = this.f363759b;
            bVar.getClass();
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            bVar.f363724b = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(fArr);
            bVar.f363724b.position(0);
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            bVar.f363725c = floatBufferAsFloatBuffer2;
            floatBufferAsFloatBuffer2.put(fArr2);
            bVar.f363725c.position(0);
        }
    }

    public final void c(int i16, int i17, boolean z16, float[] textureCoords, float[] fArr, int i18) {
        int i19;
        float f16;
        float f17;
        float f18;
        float f19;
        float f26;
        float f27;
        float f28;
        float f29;
        float f36 = 0.5f;
        if (i18 == 90 || i18 == 270) {
            if (z16) {
                float f37 = i16;
                f19 = ((0.0f / f37) / 2.0f) + 0.005f;
                float f38 = i17;
                float f39 = ((0.0f / f38) / 2.0f) + 0.005f;
                int i26 = i16 - 0;
                int i27 = i17 - 0;
                int i28 = this.f363761d;
                int i29 = i26 * i28;
                int i36 = this.f363760c;
                if (i29 < i27 * i36) {
                    f27 = (0.5f - (((i26 * 1.0f) * i28) / ((f38 * 2.0f) * i36))) + 0.005f;
                    f26 = 0.0f;
                } else {
                    f26 = (0.5f - (((i27 * 1.0f) * i36) / ((f37 * 2.0f) * i28))) + 0.005f;
                    f27 = 0.0f;
                }
                if (f26 > f19) {
                    f19 = f26;
                }
                if (f27 > f39) {
                    f39 = f27;
                }
                f28 = f39;
            } else {
                i19 = this.f363761d;
                int i37 = i16 * i19;
                int i38 = this.f363760c;
                if (i37 < i17 * i38) {
                    f18 = ((i16 * 1.0f) * i19) / ((i17 * 2.0f) * i38);
                    f36 = 0.5f;
                    f28 = f36 - f18;
                    f19 = 0.0f;
                } else {
                    f36 = 0.5f;
                    f16 = i17 * 1.0f;
                    f17 = i38;
                    f19 = f36 - ((f16 * f17) / ((i16 * 2.0f) * i19));
                    f28 = 0.0f;
                }
            }
        } else if (z16) {
            float f46 = i16;
            float f47 = ((0.0f / f46) / 2.0f) + 0.005f;
            float f48 = i17;
            float f49 = ((0.0f / f48) / 2.0f) + 0.005f;
            int i39 = i16 - 0;
            int i46 = i17 - 0;
            int i47 = this.f363760c;
            int i48 = i39 * i47;
            int i49 = this.f363761d;
            if (i48 < i46 * i49) {
                f29 = (0.5f - (((i39 * 1.0f) * i47) / ((f48 * 2.0f) * i49))) + 0.005f;
                f19 = 0.0f;
            } else {
                f19 = (0.5f - (((i46 * 1.0f) * i49) / ((f46 * 2.0f) * i47))) + 0.005f;
                f29 = 0.0f;
            }
            if (f19 <= f47) {
                f19 = f47;
            }
            if (f29 > f49) {
                f49 = f29;
            }
            f28 = f49;
        } else {
            i19 = this.f363760c;
            int i56 = i16 * i19;
            int i57 = this.f363761d;
            if (i56 < i17 * i57) {
                f18 = ((i16 * 1.0f) * i19) / ((i17 * 2.0f) * i57);
                f28 = f36 - f18;
                f19 = 0.0f;
            } else {
                f16 = i17 * 1.0f;
                f17 = i57;
                f19 = f36 - ((f16 * f17) / ((i16 * 2.0f) * i19));
                f28 = 0.0f;
            }
        }
        int i58 = this.f363775r;
        if (i58 == 1) {
            textureCoords[0] = f19;
            boolean z17 = this.f363774q;
            textureCoords[1] = z17 ? 1.0f - f28 : f28;
            float f56 = 1.0f - f19;
            textureCoords[2] = f56;
            textureCoords[3] = z17 ? 1.0f - f28 : f28;
            textureCoords[4] = f19;
            textureCoords[5] = z17 ? f28 : 1.0f - f28;
            textureCoords[6] = f56;
            if (!z17) {
                f28 = 1.0f - f28;
            }
            textureCoords[7] = f28;
            fArr[0] = 1.0f;
            fArr[1] = 1.0f;
            fArr[2] = 1.0f;
            fArr[3] = -1.0f;
            fArr[4] = -1.0f;
            fArr[5] = 1.0f;
            fArr[6] = -1.0f;
            fArr[7] = -1.0f;
        } else if (i58 == 3) {
            textureCoords[0] = f19;
            boolean z18 = this.f363774q;
            textureCoords[1] = z18 ? 1.0f - f28 : f28;
            float f57 = 1.0f - f19;
            textureCoords[2] = f57;
            textureCoords[3] = z18 ? 1.0f - f28 : f28;
            textureCoords[4] = f19;
            textureCoords[5] = z18 ? f28 : 1.0f - f28;
            textureCoords[6] = f57;
            if (!z18) {
                f28 = 1.0f - f28;
            }
            textureCoords[7] = f28;
            fArr[0] = -1.0f;
            fArr[1] = -1.0f;
            fArr[2] = -1.0f;
            fArr[3] = 1.0f;
            fArr[4] = 1.0f;
            fArr[5] = -1.0f;
            fArr[6] = 1.0f;
            fArr[7] = 1.0f;
        }
        um0.g gVar = i.f374260a;
        o.g(textureCoords, "textureCoords");
        if (i18 == 90) {
            float f58 = textureCoords[0];
            float f59 = textureCoords[1];
            textureCoords[0] = textureCoords[4];
            textureCoords[1] = textureCoords[5];
            textureCoords[4] = textureCoords[6];
            textureCoords[5] = textureCoords[7];
            textureCoords[6] = textureCoords[2];
            textureCoords[7] = textureCoords[3];
            textureCoords[2] = f58;
            textureCoords[3] = f59;
        } else if (i18 == 180) {
            gVar.u(textureCoords, 0, 6);
            gVar.u(textureCoords, 1, 7);
            gVar.u(textureCoords, 2, 4);
            gVar.u(textureCoords, 3, 5);
        } else if (i18 == 270) {
            float f66 = textureCoords[0];
            float f67 = textureCoords[1];
            textureCoords[0] = textureCoords[2];
            textureCoords[1] = textureCoords[3];
            textureCoords[2] = textureCoords[6];
            textureCoords[3] = textureCoords[7];
            textureCoords[6] = textureCoords[4];
            textureCoords[7] = textureCoords[5];
            textureCoords[4] = f66;
            textureCoords[5] = f67;
        }
        if (this.f363758a != null) {
            this.f363758a.b(fArr, textureCoords);
        }
    }

    public void d(int i16, int i17, int i18) {
        if (this.f363766i == 1 || this.f363758a == null) {
            return;
        }
        int i19 = this.f363768k;
        if (i19 == 0 || i19 == 1) {
            c(i16, i17, true, this.f363758a.f363750w, this.f363758a.f363749v, 0);
        } else {
            c(i16, i17, false, this.f363758a.f363750w, this.f363758a.f363749v, i18);
        }
    }

    public boolean e() {
        m2.o("MicroMsg.VoipRenderer", "detachGLContext isContextAttached:%b!", Boolean.valueOf(this.f363767j));
        if (this.f363767j && this.f363759b != null) {
            try {
                this.f363759b.b();
                this.f363767j = false;
                m2.j("MicroMsg.VoipRenderer", "detachGLContext done!", null);
            } catch (Exception e16) {
                this.f363767j = true;
                m2.n("MicroMsg.VoipRenderer", e16, "detachGLContext error!", new Object[0]);
            }
        }
        return this.f363767j;
    }

    public void f(int i16) {
        int i17;
        int i18;
        if (this.f363766i != i16) {
            m2.j("MicroMsg.VoipRenderer", "setRenderType: %s, screenWidth: %s, screenHeight: %s", Integer.valueOf(i16), Integer.valueOf(this.f363760c), Integer.valueOf(this.f363761d));
            this.f363766i = i16;
            if (i16 != 1 && (i17 = this.f363762e) > 0 && (i18 = this.f363763f) > 0) {
                d(i17, i18, this.C);
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            GLES20.glViewport(0, 0, this.f363760c, this.f363761d);
            GLES20.glClear(16640);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            if (this.f363766i == 0) {
                if (!this.f363780w || this.f363758a == null) {
                    m2.e("MicroMsg.VoipRenderer", "render soft draw error, cannot draw yuv now", null);
                } else {
                    if (this.f363770m.capacity() == this.f363763f * this.f363762e) {
                        this.f363770m.position(0);
                        int i16 = (this.f363763f * this.f363762e) / 4;
                        if (this.f363768k == 3) {
                            if (this.f363773p.capacity() == i16 * 2) {
                                this.f363773p.position(0);
                                c cVar = this.f363758a;
                                ByteBuffer byteBuffer = this.f363770m;
                                ByteBuffer byteBuffer2 = this.f363773p;
                                int i17 = this.f363762e;
                                int i18 = this.f363763f;
                                cVar.g(byteBuffer, i17, i18, 0);
                                cVar.f363729b[1].a(i17 / 2, i18 / 2, 6410, byteBuffer2, 9729, 33071);
                            } else {
                                m2.e("MicroMsg.VoipRenderer", "RENDER_NV21 draw error, uv buffer size not match, uv.capacity:%s, videoSize:%sx%s", Integer.valueOf(this.f363773p.capacity()), Integer.valueOf(this.f363762e), Integer.valueOf(this.f363763f));
                            }
                        } else if (this.f363771n.capacity() == i16 && this.f363772o.capacity() == i16) {
                            this.f363771n.position(0);
                            this.f363772o.position(0);
                            c cVar2 = this.f363758a;
                            ByteBuffer byteBuffer3 = this.f363770m;
                            ByteBuffer byteBuffer4 = this.f363771n;
                            ByteBuffer byteBuffer5 = this.f363772o;
                            int i19 = this.f363762e;
                            int i26 = this.f363763f;
                            cVar2.g(byteBuffer3, i19, i26, 0);
                            int i27 = i19 / 2;
                            int i28 = i26 / 2;
                            cVar2.g(byteBuffer4, i27, i28, 1);
                            cVar2.g(byteBuffer5, i27, i28, 2);
                        } else {
                            m2.e("MicroMsg.VoipRenderer", "RENDER_YV12/RENDER_YV12Edge draw error, uv buffer size not match, u.capacity:%s, v.capacity:%s, videoSize:%sx%s", Integer.valueOf(this.f363771n.capacity()), Integer.valueOf(this.f363772o.capacity()), Integer.valueOf(this.f363762e), Integer.valueOf(this.f363763f));
                        }
                    } else {
                        m2.e("MicroMsg.VoipRenderer", "draw error, y buffer size not match, y.capacity:%s, videoSize:%sx%s", Integer.valueOf(this.f363770m.capacity()), Integer.valueOf(this.f363762e), Integer.valueOf(this.f363763f));
                    }
                    try {
                        if (this.f363777t == 1) {
                            c cVar3 = this.f363758a;
                            int i29 = this.f363782y;
                            float f16 = this.f363783z;
                            if (cVar3.f363740m) {
                                k65.f fVar = cVar3.f363734g;
                                k65.e eVar = fVar.f286644l;
                                k65.d dVar = fVar.f286643k;
                                if (i29 >= 4) {
                                    dVar.g(new k65.a(dVar, dVar.f286637q, 1));
                                    eVar.g(new k65.a(eVar, eVar.f286642t, 1));
                                } else {
                                    dVar.g(new k65.a(dVar, dVar.f286637q, 0));
                                    eVar.g(new k65.a(eVar, eVar.f286642t, 0));
                                }
                                k65.d dVar2 = cVar3.f363734g.f286643k;
                                dVar2.f286636p = f16;
                                dVar2.g(new k65.b(dVar2, dVar2.f286639s, f16));
                            }
                        }
                        this.f363758a.d(this.f363768k, this.f363776s, this.f363775r, this.f363779v);
                    } catch (Exception e16) {
                        m2.s("MicroMsg.VoipRenderer", e16.getMessage(), null);
                    }
                }
                this.f363780w = false;
            } else if (this.f363759b != null) {
                int i36 = this.B + 1;
                this.B = i36;
                if (i36 % 100 == 0) {
                    m2.j("MicroMsg.VoipRenderer", "steve: remote HW texture videoSize:%sx%s, mHardDrawCnt:%d", Integer.valueOf(this.f363764g), Integer.valueOf(this.f363765h), Integer.valueOf(this.B));
                }
                b(this.f363764g, this.f363765h, b.f363721f, b.f363722g);
                this.f363759b.c();
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        int i18;
        m2.j("MicroMsg.VoipRenderer", "onSurfaceChanged and render type is %s, dataType is %s ", Integer.valueOf(this.f363766i), Integer.valueOf(this.f363768k));
        GLES20.glViewport(0, 0, i16, i17);
        if (this.f363758a == null) {
            this.f363758a = new c();
        }
        if (this.f363759b == null) {
            this.f363759b = new b();
        }
        this.f363761d = i17;
        this.f363760c = i16;
        int i19 = this.f363762e;
        if (i19 > 0 && (i18 = this.f363763f) > 0) {
            d(i19, i18, this.C);
        }
        if (this.f363758a != null) {
            c cVar = this.f363758a;
            m2.j("MicroMsg.VoipGLSProgram", "onSurfaceChanged, width: %s, height: %s, surfaceWidth: %s, surfaceHeight: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(cVar.f363742o), Integer.valueOf(cVar.f363743p));
            if (i16 != cVar.f363742o || cVar.f363743p != i17) {
                cVar.f363742o = i16;
                cVar.f363743p = i17;
                a aVar = cVar.f363733f;
                aVar.getClass();
                m2.j("MicroMsg.VoipGLSProgram", "onSurfaceChanged: %s %s", Integer.valueOf(i16), Integer.valueOf(i17));
                aVar.f363704d = i16;
                aVar.f363705e = i17;
                k65.f fVar = cVar.f363734g;
                fVar.f286657y = i16;
                fVar.f286658z = i17;
            }
        }
        this.f363778u = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("MicroMsg.VoipRenderer", "onSurfaceCreated and render type is %s", Integer.valueOf(this.f363766i));
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        if (this.f363758a == null) {
            this.f363758a = new c();
        }
        if (this.f363759b == null) {
            this.f363759b = new b();
        }
        this.f363781x = new n();
        this.A = 0;
        this.B = 0;
    }
}
