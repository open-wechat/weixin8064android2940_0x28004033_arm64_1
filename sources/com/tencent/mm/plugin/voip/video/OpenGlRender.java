package com.tencent.mm.plugin.voip.video;

import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.m0;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import eo.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import od4.a0;
import od4.m;
import od4.q;
import od4.w;
import od4.x;
import od4.y;
import od4.z;
import oy1.e;
import sd4.b;
import td4.g;
import um0.n;
import wm4.k4;

/* loaded from: classes13.dex */
public final class OpenGlRender implements q {
    public static int B;
    public static final Object C = new Object();
    public static final Object D = new Object();
    public static final Object E = new Object();
    public static boolean F;

    /* renamed from: e */
    public final WeakReference f167015e;

    /* renamed from: f */
    public final int f167016f;

    /* renamed from: g */
    public byte[] f167017g;

    /* renamed from: i */
    public int f167019i;

    /* renamed from: j */
    public int f167020j;

    /* renamed from: k */
    public int f167021k;

    /* renamed from: l */
    public final b f167022l;

    /* renamed from: m */
    public final g f167023m;

    /* renamed from: o */
    public byte[] f167025o;

    /* renamed from: p */
    public int f167026p;

    /* renamed from: q */
    public int f167027q;

    /* renamed from: r */
    public boolean f167028r;

    /* renamed from: s */
    public final int f167029s;

    /* renamed from: t */
    public final int f167030t;

    /* renamed from: u */
    public boolean f167031u;

    /* renamed from: v */
    public int f167032v;

    /* renamed from: a */
    public boolean f167011a = false;

    /* renamed from: b */
    public boolean f167012b = false;

    /* renamed from: c */
    public int f167013c = 0;

    /* renamed from: d */
    public int f167014d = 0;

    /* renamed from: h */
    public int[] f167018h = null;

    /* renamed from: n */
    public k4 f167024n = null;

    /* renamed from: w */
    public int f167033w = 0;

    /* renamed from: x */
    public int f167034x = 0;

    /* renamed from: y */
    public int f167035y = 0;

    /* renamed from: z */
    public boolean f167036z = false;
    public boolean A = false;

    public OpenGlRender(OpenGlView openGlView, a0 a0Var, int i16) {
        this.f167016f = 0;
        this.f167017g = null;
        this.f167022l = null;
        this.f167028r = false;
        if (!F) {
            OpenGlRender.class.getClassLoader();
            d0.n("mm_gl_disp");
            F = true;
        }
        this.f167016f = i16;
        this.f167015e = new WeakReference(openGlView);
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            new z(this, looperMyLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                new z(this, mainLooper);
            }
        }
        if (a0Var != null) {
            new WeakReference(a0Var);
        }
        if (e() == 2) {
            this.f167022l = new b();
        }
        this.f167023m = new g();
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(iw1.d0.wevis_android_ilink_voip_skin_smooth_weight, 0);
        this.f167029s = iSa;
        int iSa2 = ((e) ((e0) n0.c(e0.class))).sa(iw1.d0.wevis_android_ilink_voip_skin_bright_weight, 0);
        this.f167030t = iSa2;
        if (iSa < 0) {
            this.f167029s = 0;
        }
        if (this.f167029s >= 100) {
            this.f167029s = 100;
        }
        if (iSa2 < 0) {
            this.f167030t = 0;
        }
        if (this.f167030t >= 100) {
            this.f167030t = 100;
        }
        if (this.f167029s != 0 && this.f167030t != 0) {
            this.f167028r = true;
        }
        this.f167017g = null;
    }

    private native void Init(int i16, Object obj, int i17);

    private native void Uninit(int i16);

    public static int e() {
        if (B == 0) {
            B = 2;
            m2.j("OpenGlRender", "init gl version: %s", 2);
        }
        return B;
    }

    private native void render32(int[] iArr, int i16, int i17, int i18, int i19);

    private native void render8(byte[] bArr, int i16, int i17, int i18, int i19);

    private native void setMode(int i16, int i17, int i18, int i19);

    private native void setParam(float f16, float f17, float f18, int i16);

    public final void a(boolean z16) {
        WeakReference weakReference = this.f167015e;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        if (z16) {
            if (this.f167036z) {
                m2.j("OpenGlRender", "attachGLContext", null);
                this.f167036z = !this.f167023m.a();
                this.f167017g = null;
                this.f167018h = null;
                m2.j("OpenGlRender", "attach finish", null);
                return;
            }
            return;
        }
        OpenGlView openGlView = (OpenGlView) this.f167015e.get();
        m2.j("OpenGlRender", "attachGLContext:%s", openGlView);
        openGlView.b(new y(this));
        Object obj = D;
        synchronized (obj) {
            try {
                obj.wait(100L);
                m2.j("OpenGlRender", "attachGLContext wait finish, bNeedAttach:%s", Boolean.valueOf(this.f167036z));
            } catch (Exception e16) {
                m2.n("OpenGlRender", e16, "", new Object[0]);
            }
        }
    }

    public final void b(boolean z16) {
        WeakReference weakReference = this.f167015e;
        if (weakReference == null || weakReference.get() == null) {
            if (this.A) {
                ((OpenGlView) this.f167015e.get()).b(new x(this));
            }
        } else {
            if (z16) {
                return;
            }
            OpenGlView openGlView = (OpenGlView) this.f167015e.get();
            m2.j("OpenGlRender", "detachGLContext:%s", openGlView);
            openGlView.b(new w(this));
            Object obj = C;
            synchronized (obj) {
                try {
                    obj.wait(100L);
                    m2.j("OpenGlRender", "detachGLContext wait finish, bNeedDetach:%s", Boolean.valueOf(this.A));
                } catch (Exception e16) {
                    m2.n("OpenGlRender", e16, "", new Object[0]);
                }
            }
        }
    }

    public void c(byte[] bArr, int i16, int i17, int i18, boolean z16, int i19) {
        if (this.f167011a && this.f167017g == null) {
            this.f167019i = i16;
            this.f167020j = i17;
            this.f167021k = i18;
            this.f167017g = bArr;
            this.f167031u = z16;
            this.f167032v = i19;
            j();
        }
    }

    public void d(int[] iArr, int i16, int i17, int i18, boolean z16) {
        if (this.f167011a && this.f167018h == null) {
            this.f167019i = i16;
            this.f167020j = i17;
            this.f167021k = i18;
            this.f167018h = iArr;
            this.f167031u = z16;
            j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0286 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:207:0x0189, B:210:0x0191, B:212:0x019e, B:214:0x01a1, B:216:0x01a5, B:218:0x01a9, B:224:0x01c7, B:227:0x01cd, B:228:0x0202, B:229:0x022c, B:231:0x0235, B:232:0x025d, B:234:0x0260, B:236:0x026a, B:240:0x0275, B:242:0x0279, B:243:0x027b, B:249:0x0286, B:250:0x02bc, B:251:0x02e4), top: B:274:0x0189 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02bc A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:207:0x0189, B:210:0x0191, B:212:0x019e, B:214:0x01a1, B:216:0x01a5, B:218:0x01a9, B:224:0x01c7, B:227:0x01cd, B:228:0x0202, B:229:0x022c, B:231:0x0235, B:232:0x025d, B:234:0x0260, B:236:0x026a, B:240:0x0275, B:242:0x0279, B:243:0x027b, B:249:0x0286, B:250:0x02bc, B:251:0x02e4), top: B:274:0x0189 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(javax.microedition.khronos.opengles.GL10 r28) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.video.OpenGlRender.f(javax.microedition.khronos.opengles.GL10):void");
    }

    public void g() {
        m2.j("OpenGlRender", "%s onStop, renderMode: %s", Integer.valueOf(hashCode()), Integer.valueOf(this.f167016f));
        this.f167012b = false;
    }

    public void h(GL10 gl10, int i16, int i17) {
        m2.j("OpenGlRender", "%s onSurfaceChanged, width: %s, height: %s, self:%b, UI:%dx%d,mode:%d, lastHWDecSize:%dx%d", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(this.f167031u), Integer.valueOf(this.f167013c), Integer.valueOf(this.f167014d), Integer.valueOf(this.f167016f), Integer.valueOf(this.f167034x), Integer.valueOf(this.f167035y));
        if (this.f167013c != i16 || this.f167014d != i17) {
            gl10.glViewport(0, 0, i16, i17);
            this.f167013c = i16;
            this.f167014d = i17;
        }
        b bVar = this.f167022l;
        if (bVar != null) {
            bVar.getClass();
            bVar.getClass();
        }
        g gVar = this.f167023m;
        if (gVar != null) {
            gVar.onSurfaceChanged(gl10, i16, i17);
        }
        if (this.f167024n == null) {
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(iw1.d0.clicfg_voip_xsetting_allow_checkgpu, true);
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_voip_facebeauty_gpu_rating_limited, 50);
            if (zNa) {
                int i18 = -1;
                try {
                    int iC = n.f374270d.c();
                    if (iC == -1) {
                        new n().a();
                    }
                    i18 = iC;
                } catch (Exception e16) {
                    m2.o("MicroMsg.GpuDetectorUtil", "error happened " + e16, new Object[0]);
                }
                if (i18 < iSa) {
                    this.f167028r = false;
                }
            }
        }
        if (this.f167028r) {
            if (this.f167024n == null) {
                k4 k4Var = new k4(1);
                this.f167024n = k4Var;
                k4Var.B(this.f167029s, -1, -1, this.f167030t, -1);
                this.f167024n.I(false);
                this.f167024n.L(true);
            }
            k4 k4Var2 = this.f167024n;
            if (k4Var2 != null) {
                k4Var2.K(i16, i17);
                this.f167026p = i16;
                this.f167027q = i17;
            }
        }
        int i19 = this.f167033w;
        this.f167033w = i19;
        if (gVar != null) {
            m2.o("OpenGlRender", "setShowMode, mode:%d, uiWidth: %s, uiHeight: %s", Integer.valueOf(i19), Integer.valueOf(this.f167013c), Integer.valueOf(this.f167014d));
            if (i19 != 1) {
                this.A = true;
                b(false);
            } else {
                if (this.A) {
                    m2.j("OpenGlRender", "is need to detach", null);
                    b(false);
                }
                this.f167036z = true;
                a(false);
            }
            gVar.f(this.f167033w);
        }
        int i26 = this.f167034x;
        int i27 = this.f167035y;
        m2.j("OpenGlRender", "video=" + i26 + "x" + i27, null);
        if (i26 <= 0 || i27 <= 0) {
            m2.e("OpenGlRender", "ERROR video size:%dx%d, lastviddeosize:%dx%d ", Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(this.f167034x), Integer.valueOf(this.f167035y));
            return;
        }
        this.f167034x = i26;
        this.f167035y = i27;
        if (gVar != null) {
            m2.j("MicroMsg.VoipRenderer", "setHWDecVideoSize: width:%s, height:%s", Integer.valueOf(i26), Integer.valueOf(i27));
            gVar.f363764g = i26;
            gVar.f363765h = i27;
            gVar.b(i26, i27, td4.b.f363721f, td4.b.f363722g);
        }
    }

    public void i(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("OpenGlRender", "onSurfaceCreated...", null);
        if (e() == 2) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glDisable(2929);
        }
        g gVar = this.f167023m;
        if (gVar != null) {
            gVar.onSurfaceCreated(gl10, eGLConfig);
        }
        if (v2protocal.f166779p2 == null) {
            td4.e eVarB = td4.e.b();
            eVarB.getClass();
            try {
                eVarB.f363756c = eVarB.a();
                eVarB.f363754a.set(false);
                Surface surface = new Surface(eVarB.f363756c);
                v2protocal.f166781r2 = eVarB.f363756c;
                v2protocal.f166780q2 = null;
                v2protocal.f166779p2 = surface;
                ((m0) eVarB.f363757d).a();
            } catch (Exception e16) {
                m2.n("MicroMsg.VoipHardDecodeUtil", e16, "initSurfaceTexutre error", new Object[0]);
            }
        }
    }

    public void j() {
        if (this.f167015e.get() != null) {
            m mVar = ((OpenGlView) this.f167015e.get()).f166989e;
            mVar.getClass();
            od4.n nVar = GLTextureView.f166987r;
            synchronized (nVar) {
                mVar.f318832r = true;
                nVar.notifyAll();
            }
        }
    }
}
