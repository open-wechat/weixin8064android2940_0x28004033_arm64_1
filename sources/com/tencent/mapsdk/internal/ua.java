package com.tencent.mapsdk.internal;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.opengl.GLUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.la;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public class ua extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    public static final String f33725a = "tms-gl";

    /* renamed from: b, reason: collision with root package name */
    public static final int f33726b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final int f33727c = 1;

    /* renamed from: d, reason: collision with root package name */
    public static final int f33728d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f33729e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f33730f = 60;

    /* renamed from: j, reason: collision with root package name */
    private static final String f33731j = "GLSurfaceView";

    /* renamed from: k, reason: collision with root package name */
    private static final boolean f33732k = false;

    /* renamed from: l, reason: collision with root package name */
    private static final boolean f33733l = false;

    /* renamed from: m, reason: collision with root package name */
    private static final boolean f33734m = false;

    /* renamed from: n, reason: collision with root package name */
    private static final boolean f33735n = false;

    /* renamed from: o, reason: collision with root package name */
    private static final boolean f33736o = false;

    /* renamed from: p, reason: collision with root package name */
    private static final boolean f33737p = true;

    /* renamed from: q, reason: collision with root package name */
    private static final boolean f33738q = false;

    /* renamed from: r, reason: collision with root package name */
    private static final j f33739r = new j(0);
    private int A;
    private boolean B;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f33740g;

    /* renamed from: h, reason: collision with root package name */
    protected int f33741h;

    /* renamed from: i, reason: collision with root package name */
    i f33742i;

    /* renamed from: s, reason: collision with root package name */
    private final WeakReference<ua> f33743s;

    /* renamed from: t, reason: collision with root package name */
    private m f33744t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f33745u;

    /* renamed from: v, reason: collision with root package name */
    private e f33746v;

    /* renamed from: w, reason: collision with root package name */
    private f f33747w;

    /* renamed from: x, reason: collision with root package name */
    private g f33748x;

    /* renamed from: y, reason: collision with root package name */
    private k f33749y;

    /* renamed from: z, reason: collision with root package name */
    private int f33750z;

    public static class d implements g {
        private d() {
        }

        public /* synthetic */ d(byte b16) {
            this();
        }

        @Override // com.tencent.mapsdk.internal.ua.g
        public final EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException | OutOfMemoryError unused) {
                return null;
            }
        }

        @Override // com.tencent.mapsdk.internal.ua.g
        public final void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    public interface e {
        EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    public interface f {
        EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    public interface g {
        EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    public static class i extends Thread {

        /* renamed from: a, reason: collision with root package name */
        boolean f33769a;

        /* renamed from: b, reason: collision with root package name */
        boolean f33770b;

        /* renamed from: c, reason: collision with root package name */
        boolean f33771c;

        /* renamed from: d, reason: collision with root package name */
        boolean f33772d;

        /* renamed from: e, reason: collision with root package name */
        boolean f33773e;

        /* renamed from: f, reason: collision with root package name */
        boolean f33774f;

        /* renamed from: g, reason: collision with root package name */
        boolean f33775g;

        /* renamed from: h, reason: collision with root package name */
        boolean f33776h;

        /* renamed from: m, reason: collision with root package name */
        boolean f33781m;

        /* renamed from: p, reason: collision with root package name */
        private long f33784p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f33785q;

        /* renamed from: r, reason: collision with root package name */
        private boolean f33786r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f33787s;

        /* renamed from: u, reason: collision with root package name */
        private h f33789u;

        /* renamed from: v, reason: collision with root package name */
        private WeakReference<ua> f33790v;

        /* renamed from: n, reason: collision with root package name */
        ArrayList<Runnable> f33782n = new ArrayList<>();

        /* renamed from: o, reason: collision with root package name */
        boolean f33783o = true;

        /* renamed from: t, reason: collision with root package name */
        private float f33788t = 60.0f;

        /* renamed from: i, reason: collision with root package name */
        int f33777i = 0;

        /* renamed from: j, reason: collision with root package name */
        int f33778j = 0;

        /* renamed from: l, reason: collision with root package name */
        boolean f33780l = true;

        /* renamed from: k, reason: collision with root package name */
        int f33779k = 1;

        public i(WeakReference<ua> weakReference) {
            this.f33790v = weakReference;
            setName(ua.a("SV"));
            LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " create");
        }

        public static /* synthetic */ boolean a(i iVar) {
            iVar.f33769a = true;
            return true;
        }

        private void h() {
            if (this.f33774f) {
                this.f33774f = false;
                this.f33789u.a();
                LogUtil.a(g()).c(la.a.f31704g, "stopEglSurfaceLocked");
            }
        }

        private void i() {
            if (this.f33773e) {
                this.f33789u.b();
                this.f33773e = false;
                ua.f33739r.c(this);
                LogUtil.a(g()).c(la.a.f31704g, "stopEglContextLocked");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:111:0x01db A[Catch: all -> 0x03f6, TryCatch #6 {, blocks: (B:5:0x0021, B:7:0x0025, B:9:0x002f, B:10:0x0036, B:19:0x0047, B:21:0x004f, B:121:0x020a, B:22:0x005c, B:24:0x0062, B:26:0x006d, B:28:0x0071, B:30:0x007d, B:33:0x0088, B:35:0x008c, B:37:0x0091, B:39:0x0095, B:41:0x009f, B:46:0x00aa, B:48:0x00b4, B:50:0x00b9, B:52:0x00c3, B:53:0x00c8, B:55:0x00cc, B:57:0x00d0, B:59:0x00d4, B:60:0x00d7, B:61:0x00e4, B:63:0x00e8, B:65:0x00ec, B:67:0x00f8, B:68:0x0104, B:70:0x010a, B:109:0x01d7, B:111:0x01db, B:113:0x01df, B:114:0x01e5, B:116:0x01e9, B:118:0x01ed, B:120:0x01fc, B:246:0x03e8, B:74:0x0117, B:76:0x0121, B:79:0x013a, B:81:0x0144, B:83:0x014e, B:87:0x0176, B:89:0x017a, B:94:0x018f, B:107:0x01c7, B:93:0x0181, B:84:0x0156, B:86:0x015e, B:106:0x01b1, B:95:0x0192, B:96:0x019b, B:99:0x019e, B:100:0x01a9), top: B:281:0x0021 }] */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0285 A[Catch: all -> 0x03f9, Exception -> 0x03fb, TryCatch #5 {Exception -> 0x03fb, blocks: (B:3:0x001c, B:4:0x0020, B:123:0x020d, B:125:0x0216, B:127:0x021c, B:129:0x0220, B:131:0x0224, B:133:0x0231, B:135:0x0256, B:137:0x025a, B:140:0x025f, B:142:0x026b, B:147:0x0285, B:148:0x0289, B:173:0x02d6, B:175:0x02e8, B:177:0x02ee, B:178:0x02f6, B:180:0x02fe, B:184:0x0309, B:186:0x0311, B:188:0x0318, B:189:0x031c, B:191:0x0329, B:193:0x0333, B:196:0x0341, B:198:0x034b, B:200:0x0353, B:202:0x035b, B:203:0x035e, B:205:0x0372, B:207:0x037c, B:209:0x0384, B:211:0x0394, B:216:0x03a2, B:217:0x03ad, B:231:0x03c8, B:233:0x03d2, B:242:0x03dd, B:224:0x03bc, B:155:0x0299, B:156:0x029a, B:157:0x029e, B:164:0x02b4, B:144:0x027a, B:134:0x024d, B:165:0x02b5, B:166:0x02bc, B:167:0x02bd, B:168:0x02c4, B:169:0x02c5, B:170:0x02cc, B:249:0x03f8), top: B:280:0x001c, outer: #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:156:0x029a A[Catch: all -> 0x03f9, Exception -> 0x03fb, TryCatch #5 {Exception -> 0x03fb, blocks: (B:3:0x001c, B:4:0x0020, B:123:0x020d, B:125:0x0216, B:127:0x021c, B:129:0x0220, B:131:0x0224, B:133:0x0231, B:135:0x0256, B:137:0x025a, B:140:0x025f, B:142:0x026b, B:147:0x0285, B:148:0x0289, B:173:0x02d6, B:175:0x02e8, B:177:0x02ee, B:178:0x02f6, B:180:0x02fe, B:184:0x0309, B:186:0x0311, B:188:0x0318, B:189:0x031c, B:191:0x0329, B:193:0x0333, B:196:0x0341, B:198:0x034b, B:200:0x0353, B:202:0x035b, B:203:0x035e, B:205:0x0372, B:207:0x037c, B:209:0x0384, B:211:0x0394, B:216:0x03a2, B:217:0x03ad, B:231:0x03c8, B:233:0x03d2, B:242:0x03dd, B:224:0x03bc, B:155:0x0299, B:156:0x029a, B:157:0x029e, B:164:0x02b4, B:144:0x027a, B:134:0x024d, B:165:0x02b5, B:166:0x02bc, B:167:0x02bd, B:168:0x02c4, B:169:0x02c5, B:170:0x02cc, B:249:0x03f8), top: B:280:0x001c, outer: #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:226:0x03c0  */
        /* JADX WARN: Removed duplicated region for block: B:229:0x03c5  */
        /* JADX WARN: Removed duplicated region for block: B:230:0x03c6  */
        /* JADX WARN: Removed duplicated region for block: B:233:0x03d2 A[Catch: all -> 0x03f9, Exception -> 0x03fb, TRY_LEAVE, TryCatch #5 {Exception -> 0x03fb, blocks: (B:3:0x001c, B:4:0x0020, B:123:0x020d, B:125:0x0216, B:127:0x021c, B:129:0x0220, B:131:0x0224, B:133:0x0231, B:135:0x0256, B:137:0x025a, B:140:0x025f, B:142:0x026b, B:147:0x0285, B:148:0x0289, B:173:0x02d6, B:175:0x02e8, B:177:0x02ee, B:178:0x02f6, B:180:0x02fe, B:184:0x0309, B:186:0x0311, B:188:0x0318, B:189:0x031c, B:191:0x0329, B:193:0x0333, B:196:0x0341, B:198:0x034b, B:200:0x0353, B:202:0x035b, B:203:0x035e, B:205:0x0372, B:207:0x037c, B:209:0x0384, B:211:0x0394, B:216:0x03a2, B:217:0x03ad, B:231:0x03c8, B:233:0x03d2, B:242:0x03dd, B:224:0x03bc, B:155:0x0299, B:156:0x029a, B:157:0x029e, B:164:0x02b4, B:144:0x027a, B:134:0x024d, B:165:0x02b5, B:166:0x02bc, B:167:0x02bd, B:168:0x02c4, B:169:0x02c5, B:170:0x02cc, B:249:0x03f8), top: B:280:0x001c, outer: #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:305:0x01e9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:307:0x03e8 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void j() {
            /*
                Method dump skipped, instructions count: 1067
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ua.i.j():void");
        }

        private boolean k() {
            return this.f33773e && this.f33774f && a();
        }

        private void l() {
            synchronized (ua.f33739r) {
                this.f33771c = true;
                this.f33775g = false;
                ua.f33739r.notifyAll();
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " surfaceCreated begin, wait: " + this.f33772d + ", finish: " + this.f33775g + ", exit: " + this.f33769a);
                while (this.f33772d && !this.f33775g && !this.f33769a) {
                    try {
                        ua.f33739r.wait();
                    } catch (InterruptedException e16) {
                        Thread.currentThread().interrupt();
                        LogUtil.a(g()).e(la.a.f31704g, ua.a("SV") + " surfaceCreated exception", e16);
                    }
                }
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " surfaceCreated end");
            }
        }

        private void m() {
            synchronized (ua.f33739r) {
                this.f33771c = false;
                ua.f33739r.notifyAll();
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " surfaceDestroyed begin, wait: " + this.f33772d + ", exit: " + this.f33769a);
                while (!this.f33772d && !this.f33769a) {
                    try {
                        ua.f33739r.wait();
                    } catch (InterruptedException e16) {
                        Thread.currentThread().interrupt();
                        LogUtil.a(g()).e(la.a.f31704g, ua.a("SV") + " surfaceDestroyed exception", e16);
                    }
                }
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " surfaceDestroyed end");
            }
        }

        private void n() {
            synchronized (ua.f33739r) {
                this.f33776h = true;
                ua.f33739r.notifyAll();
            }
        }

        public final int b() {
            int i16;
            synchronized (ua.f33739r) {
                i16 = this.f33779k;
            }
            return i16;
        }

        public final void c() {
            synchronized (ua.f33739r) {
                this.f33780l = true;
                ua.f33739r.notifyAll();
            }
        }

        public final void d() {
            synchronized (ua.f33739r) {
                this.f33786r = true;
                ua.f33739r.notifyAll();
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " pause begin, exit: " + this.f33769a + ", pause: " + this.f33770b);
                while (!this.f33769a && !this.f33770b) {
                    try {
                        ua.f33739r.wait();
                    } catch (InterruptedException e16) {
                        Thread.currentThread().interrupt();
                        LogUtil.a(g()).e(la.a.f31704g, ua.a("SV") + " pause exception", e16);
                    }
                }
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " pause end");
            }
        }

        public final void e() {
            synchronized (ua.f33739r) {
                this.f33786r = false;
                this.f33780l = true;
                this.f33781m = false;
                ua.f33739r.notifyAll();
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " resume begin, exit: " + this.f33769a + ", pause: " + this.f33770b + ", render: " + this.f33781m);
                while (!this.f33769a && this.f33770b && !this.f33781m) {
                    try {
                        ua.f33739r.wait();
                    } catch (InterruptedException e16) {
                        Thread.currentThread().interrupt();
                        LogUtil.a(g()).e(la.a.f31704g, ua.a("SV") + " resume exception", e16);
                    }
                }
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " resume end");
            }
        }

        public final void f() {
            synchronized (ua.f33739r) {
                this.f33785q = true;
                ua.f33739r.notifyAll();
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " requestExitAndWait begin, exit: " + this.f33769a);
                while (!this.f33769a) {
                    try {
                        ua.f33739r.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " requestExitAndWait end");
            }
        }

        public final int g() {
            WeakReference<ua> weakReference = this.f33790v;
            if (weakReference == null || weakReference.get() == null) {
                return -1;
            }
            return this.f33790v.get().getMapId();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " start");
            try {
                try {
                    j();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } finally {
                ua.f33739r.a(this);
            }
        }

        public final boolean a() {
            if (this.f33770b || !this.f33771c || this.f33787s || this.f33777i <= 0 || this.f33778j <= 0) {
                return false;
            }
            return this.f33780l || this.f33779k == 1;
        }

        private void a(int i16) {
            if (i16 >= 0 && i16 <= 1) {
                synchronized (ua.f33739r) {
                    this.f33779k = i16;
                    ua.f33739r.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        private void a(int i16, int i17) {
            synchronized (ua.f33739r) {
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " onWindowResize try begin, width: " + this.f33777i + ", height: " + this.f33778j);
                if (this.f33777i == i16 && this.f33778j == i17) {
                    this.f33783o = false;
                    ua.f33739r.notifyAll();
                    return;
                }
                this.f33777i = i16;
                this.f33778j = i17;
                this.f33783o = true;
                this.f33780l = true;
                this.f33781m = false;
                ua.f33739r.notifyAll();
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " onWindowResize begin, exit: " + this.f33769a + ", pause: " + this.f33770b + ", render: " + this.f33781m);
                while (!this.f33769a && !this.f33770b && !this.f33781m) {
                    if (!(this.f33773e && this.f33774f && a())) {
                        break;
                    }
                    try {
                        ua.f33739r.wait();
                    } catch (InterruptedException e16) {
                        Thread.currentThread().interrupt();
                        LogUtil.a(g()).e(la.a.f31704g, ua.a("SV") + " onWindowResize exception", e16);
                    }
                }
                LogUtil.a(g()).c(la.a.f31704g, ua.a("SV") + " onWindowResize end");
            }
        }

        private void a(Runnable runnable) {
            if (runnable != null) {
                synchronized (ua.f33739r) {
                    this.f33782n.add(runnable);
                    ua.f33739r.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }

        public final void a(float f16) {
            if (f16 <= 1.0f) {
                LogUtil.e(kx.f31650m, "\u5e27\u7387\u8bbe\u7f6e\u4e0d\u5728\u6709\u6548\u503c\u8303\u56f4\u5185");
            } else {
                this.f33788t = f16;
            }
        }
    }

    public interface k {
        GL a();
    }

    public static class l extends Writer {

        /* renamed from: a, reason: collision with root package name */
        private StringBuilder f33800a = new StringBuilder();

        private void a() {
            if (this.f33800a.length() > 0) {
                this.f33800a.toString();
                StringBuilder sb6 = this.f33800a;
                sb6.delete(0, sb6.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            a();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i16, int i17) {
            for (int i18 = 0; i18 < i17; i18++) {
                char c16 = cArr[i16 + i18];
                if (c16 == '\n') {
                    a();
                } else {
                    this.f33800a.append(c16);
                }
            }
        }
    }

    public interface m {
        void a(GL10 gl10, int i16, int i17);

        void a(GL10 gl10, EGLConfig eGLConfig);

        boolean a(GL10 gl10);

        void ae();
    }

    public class n extends b {
        public n(boolean z16) {
            super(0, z16 ? 16 : 0, 0);
        }
    }

    public ua(Context context) {
        super(context);
        this.f33741h = -1;
        this.f33743s = new WeakReference<>(this);
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMapId() {
        return this.f33741h;
    }

    public void b() {
        this.f33742i.d();
    }

    public void finalize() throws Throwable {
        try {
            i iVar = this.f33742i;
            if (iVar != null) {
                iVar.f();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f33750z;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.B;
    }

    public int getRenderMode() {
        return this.f33742i.b();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f33745u) {
            this.f33742i.e();
        }
        this.f33745u = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        i iVar = this.f33742i;
        if (iVar != null) {
            iVar.d();
        }
        this.f33745u = true;
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i16) {
        this.f33750z = i16;
    }

    public void setEGLConfigChooser(e eVar) {
        i();
        this.f33746v = eVar;
    }

    public void setEGLContextClientVersion(int i16) {
        i();
        this.A = i16;
    }

    public void setEGLContextFactory(f fVar) {
        i();
        this.f33747w = fVar;
    }

    public void setEGLWindowSurfaceFactory(g gVar) {
        i();
        this.f33748x = gVar;
    }

    public void setGLWrapper(k kVar) {
        this.f33749y = kVar;
    }

    public void setPreserveEGLContextOnPause(boolean z16) {
        this.B = z16;
    }

    public void setRenderMode(int i16) {
        i iVar = this.f33742i;
        if (i16 < 0 || i16 > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        j jVar = f33739r;
        synchronized (jVar) {
            iVar.f33779k = i16;
            jVar.notifyAll();
        }
    }

    public void setRenderer(m mVar) {
        a(mVar, 60.0f);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        i iVar = this.f33742i;
        j jVar = f33739r;
        synchronized (jVar) {
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " onWindowResize try begin, width: " + iVar.f33777i + ", height: " + iVar.f33778j);
            if (iVar.f33777i == i17 && iVar.f33778j == i18) {
                iVar.f33783o = false;
                jVar.notifyAll();
                return;
            }
            iVar.f33777i = i17;
            iVar.f33778j = i18;
            iVar.f33783o = true;
            iVar.f33780l = true;
            iVar.f33781m = false;
            jVar.notifyAll();
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " onWindowResize begin, exit: " + iVar.f33769a + ", pause: " + iVar.f33770b + ", render: " + iVar.f33781m);
            while (!iVar.f33769a && !iVar.f33770b && !iVar.f33781m) {
                if (!(iVar.f33773e && iVar.f33774f && iVar.a())) {
                    break;
                }
                try {
                    f33739r.wait();
                } catch (InterruptedException e16) {
                    Thread.currentThread().interrupt();
                    LogUtil.a(iVar.g()).e(la.a.f31704g, a("SV") + " onWindowResize exception", e16);
                }
            }
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " onWindowResize end");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        i iVar = this.f33742i;
        j jVar = f33739r;
        synchronized (jVar) {
            iVar.f33771c = true;
            iVar.f33775g = false;
            jVar.notifyAll();
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " surfaceCreated begin, wait: " + iVar.f33772d + ", finish: " + iVar.f33775g + ", exit: " + iVar.f33769a);
            while (iVar.f33772d && !iVar.f33775g && !iVar.f33769a) {
                try {
                    f33739r.wait();
                } catch (InterruptedException e16) {
                    Thread.currentThread().interrupt();
                    LogUtil.a(iVar.g()).e(la.a.f31704g, a("SV") + " surfaceCreated exception", e16);
                }
            }
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " surfaceCreated end");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        i iVar = this.f33742i;
        j jVar = f33739r;
        synchronized (jVar) {
            iVar.f33771c = false;
            jVar.notifyAll();
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " surfaceDestroyed begin, wait: " + iVar.f33772d + ", exit: " + iVar.f33769a);
            while (!iVar.f33772d && !iVar.f33769a) {
                try {
                    f33739r.wait();
                } catch (InterruptedException e16) {
                    Thread.currentThread().interrupt();
                    LogUtil.a(iVar.g()).e(la.a.f31704g, a("SV") + " surfaceDestroyed exception", e16);
                }
            }
            LogUtil.a(iVar.g()).c(la.a.f31704g, a("SV") + " surfaceDestroyed end");
        }
    }

    public class c implements f {

        /* renamed from: b, reason: collision with root package name */
        private int f33762b;

        private c() {
            this.f33762b = 12440;
        }

        @Override // com.tencent.mapsdk.internal.ua.f
        public final EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f33762b, ua.this.A, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (ua.this.A == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        public /* synthetic */ c(ua uaVar, byte b16) {
            this();
        }

        @Override // com.tencent.mapsdk.internal.ua.f
        public final void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Objects.toString(eGLDisplay);
            Objects.toString(eGLContext);
            egl10.eglGetError();
            h.a("eglDestroyContex");
        }
    }

    public static String a(String str) {
        return "tms-gl." + str + ".da902466";
    }

    private void d() {
        getHolder().addCallback(this);
    }

    private boolean e() {
        return this.f33740g;
    }

    private void f() {
        setEGLConfigChooser(new b(8, 16, 8));
    }

    private void h() {
        this.f33742i.c();
    }

    private void i() {
        if (this.f33742i != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void c() {
        i iVar = this.f33742i;
        if (iVar != null) {
            iVar.f();
        }
    }

    public final void a(float f16) {
        i iVar = this.f33742i;
        if (iVar != null) {
            iVar.a(f16);
            this.f33742i.c();
        }
    }

    public void setEGLConfigChooser(boolean z16) {
        setEGLConfigChooser(new n(z16));
    }

    public static class j {

        /* renamed from: a, reason: collision with root package name */
        private static String f33791a = "GLThreadManager";

        /* renamed from: g, reason: collision with root package name */
        private static final int f33792g = 131072;

        /* renamed from: h, reason: collision with root package name */
        private static final String f33793h = "Q3Dimension MSM7500 ";

        /* renamed from: b, reason: collision with root package name */
        private boolean f33794b;

        /* renamed from: c, reason: collision with root package name */
        private int f33795c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f33796d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f33797e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f33798f;

        /* renamed from: i, reason: collision with root package name */
        private i f33799i;

        private j() {
        }

        public /* synthetic */ j(byte b16) {
            this();
        }

        public final synchronized void a(i iVar) {
            i.a(iVar);
            if (this.f33799i == iVar) {
                this.f33799i = null;
            }
            notifyAll();
        }

        public final synchronized boolean b(i iVar) {
            i iVar2 = this.f33799i;
            if (iVar2 != iVar && iVar2 != null) {
                c();
                if (this.f33797e) {
                    return true;
                }
                i iVar3 = this.f33799i;
                if (iVar3 != null) {
                    synchronized (ua.f33739r) {
                        iVar3.f33776h = true;
                        ua.f33739r.notifyAll();
                    }
                }
                return false;
            }
            this.f33799i = iVar;
            notifyAll();
            return true;
        }

        public final synchronized void c(i iVar) {
            if (this.f33799i == iVar) {
                this.f33799i = null;
            }
            notifyAll();
        }

        private void c() {
            if (this.f33794b) {
                return;
            }
            this.f33795c = 131072;
            this.f33797e = true;
            this.f33794b = true;
        }

        public final synchronized boolean a() {
            return this.f33798f;
        }

        public final synchronized void a(GL10 gl10) {
            if (!this.f33796d) {
                c();
                String strGlGetString = gl10.glGetString(7937);
                if (this.f33795c < 131072) {
                    this.f33797e = !strGlGetString.startsWith(f33793h);
                    notifyAll();
                }
                this.f33798f = this.f33797e ? false : true;
                this.f33796d = true;
            }
        }

        public final synchronized boolean b() {
            c();
            return !this.f33797e;
        }
    }

    public static class h {

        /* renamed from: a, reason: collision with root package name */
        WeakReference<ua> f33763a;

        /* renamed from: b, reason: collision with root package name */
        EGL10 f33764b;

        /* renamed from: c, reason: collision with root package name */
        EGLDisplay f33765c;

        /* renamed from: d, reason: collision with root package name */
        EGLSurface f33766d;

        /* renamed from: e, reason: collision with root package name */
        EGLConfig f33767e;

        /* renamed from: f, reason: collision with root package name */
        EGLContext f33768f;

        public h(WeakReference<ua> weakReference) {
            this.f33763a = weakReference;
        }

        private void c() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f33764b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f33765c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f33764b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            ua uaVar = this.f33763a.get();
            if (uaVar == null) {
                this.f33767e = null;
                this.f33768f = null;
            } else {
                this.f33767e = uaVar.f33746v.a(this.f33764b, this.f33765c);
                this.f33768f = uaVar.f33747w.a(this.f33764b, this.f33765c, this.f33767e);
            }
            EGLContext eGLContext = this.f33768f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f33768f = null;
                this.f33764b.eglGetError();
                a("createContext");
            }
            this.f33766d = null;
        }

        private boolean d() {
            if (this.f33764b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f33765c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f33767e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            a();
            ua uaVar = this.f33763a.get();
            if (uaVar != null) {
                this.f33766d = uaVar.f33748x.a(this.f33764b, this.f33765c, this.f33767e, uaVar.getHolder());
            } else {
                this.f33766d = null;
            }
            EGLSurface eGLSurface = this.f33766d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                this.f33764b.eglGetError();
                return false;
            }
            if (this.f33764b.eglMakeCurrent(this.f33765c, eGLSurface, eGLSurface, this.f33768f)) {
                return true;
            }
            this.f33764b.eglGetError();
            a("EGLHelper", "eglMakeCurrent");
            return false;
        }

        private GL e() {
            GL gl6 = this.f33768f.getGL();
            ua uaVar = this.f33763a.get();
            if (uaVar == null) {
                return gl6;
            }
            if (uaVar.f33749y != null) {
                gl6 = uaVar.f33749y.a();
            }
            if ((uaVar.f33750z & 3) != 0) {
                return GLDebugHelper.wrap(gl6, (uaVar.f33750z & 1) == 0 ? 0 : 1, (uaVar.f33750z & 2) != 0 ? new l() : null);
            }
            return gl6;
        }

        private int f() {
            if (this.f33764b.eglSwapBuffers(this.f33765c, this.f33766d)) {
                return 12288;
            }
            return this.f33764b.eglGetError();
        }

        private void g() {
            a();
        }

        public final void a() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f33766d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f33764b.eglMakeCurrent(this.f33765c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            ua uaVar = this.f33763a.get();
            if (uaVar != null) {
                uaVar.f33748x.a(this.f33764b, this.f33765c, this.f33766d);
            }
            this.f33766d = null;
        }

        public final void b() {
            if (this.f33768f != null) {
                ua uaVar = this.f33763a.get();
                if (uaVar != null) {
                    try {
                        EGL10 egl10 = this.f33764b;
                        EGLDisplay eGLDisplay = this.f33765c;
                        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                        if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f33768f)) {
                            GLUtils.getEGLErrorString(this.f33764b.eglGetError());
                        }
                    } catch (Exception e16) {
                        Log.getStackTraceString(e16);
                    }
                    uaVar.f33747w.a(this.f33764b, this.f33765c, this.f33768f);
                }
                this.f33768f = null;
            }
            EGLDisplay eGLDisplay2 = this.f33765c;
            if (eGLDisplay2 != null) {
                this.f33764b.eglTerminate(eGLDisplay2);
                this.f33765c = null;
            }
        }

        public static void a(String str) {
            throw new RuntimeException(c(str));
        }

        public static void a(String str, String str2) {
            c(str2);
        }

        private void b(String str) {
            this.f33764b.eglGetError();
            a(str);
        }

        private static String c(String str) {
            return str + " failed: ";
        }
    }

    private ua(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33741h = -1;
        this.f33743s = new WeakReference<>(this);
        d();
    }

    public final void a(m mVar, float f16) {
        i();
        if (this.f33746v == null) {
            this.f33746v = new n(true);
        }
        byte b16 = 0;
        if (this.f33747w == null) {
            this.f33747w = new c(this, b16);
        }
        if (this.f33748x == null) {
            this.f33748x = new d(b16);
        }
        this.f33744t = mVar;
        i iVar = new i(this.f33743s);
        this.f33742i = iVar;
        iVar.a(f16);
        this.f33742i.start();
    }

    public abstract class a implements e {

        /* renamed from: a, reason: collision with root package name */
        protected int[] f33751a;

        public a(int[] iArr, boolean z16) {
            if (z16) {
                int[] iArr2 = new int[17];
                System.arraycopy(iArr, 0, iArr2, 0, 12);
                iArr2[12] = 12338;
                iArr2[13] = 1;
                iArr2[14] = 12337;
                iArr2[15] = 4;
                iArr2[16] = 12344;
                iArr = iArr2;
            }
            if (ua.this.A == 2) {
                int length = iArr.length;
                int[] iArr3 = new int[length + 2];
                int i16 = length - 1;
                System.arraycopy(iArr, 0, iArr3, 0, i16);
                iArr3[i16] = 12352;
                iArr3[length] = 4;
                iArr3[length + 1] = 12344;
                iArr = iArr3;
            }
            this.f33751a = iArr;
        }

        private static int[] a(int[] iArr) {
            int length = iArr.length;
            int[] iArr2 = new int[length + 4];
            int i16 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i16);
            iArr2[i16] = 12338;
            iArr2[length] = 1;
            iArr2[length + 1] = 12337;
            iArr2[length + 2] = 4;
            iArr2[length + 3] = 12344;
            return iArr2;
        }

        private int[] b(int[] iArr) {
            if (ua.this.A != 2) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i16 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i16);
            iArr2[i16] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        public abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // com.tencent.mapsdk.internal.ua.e
        public final EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f33751a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i16 = iArr[0];
            if (i16 > 0) {
                EGLConfig[] eGLConfigArr = new EGLConfig[i16];
                if (egl10.eglChooseConfig(eGLDisplay, this.f33751a, eGLConfigArr, i16, iArr)) {
                    EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
                    if (eGLConfigA != null) {
                        return eGLConfigA;
                    }
                    throw new IllegalArgumentException("No config chosen");
                }
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            throw new IllegalArgumentException("No configs match configSpec");
        }
    }

    public class b extends a {

        /* renamed from: c, reason: collision with root package name */
        protected int f33753c;

        /* renamed from: d, reason: collision with root package name */
        protected int f33754d;

        /* renamed from: e, reason: collision with root package name */
        protected int f33755e;

        /* renamed from: f, reason: collision with root package name */
        protected int f33756f;

        /* renamed from: g, reason: collision with root package name */
        protected int f33757g;

        /* renamed from: h, reason: collision with root package name */
        protected int f33758h;

        /* renamed from: j, reason: collision with root package name */
        private int[] f33760j;

        public b(int i16, int i17, int i18) {
            super(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, i16, 12325, i17, 12326, i18, 12344}, ua.this.f33740g);
            this.f33760j = new int[1];
            this.f33753c = 8;
            this.f33754d = 8;
            this.f33755e = 8;
            this.f33756f = i16;
            this.f33757g = i17;
            this.f33758h = i18;
        }

        @Override // com.tencent.mapsdk.internal.ua.a
        public final EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iA = a(egl10, eGLDisplay, eGLConfig, 12325);
                int iA2 = a(egl10, eGLDisplay, eGLConfig, 12326);
                if (iA >= this.f33757g && iA2 >= this.f33758h) {
                    int iA3 = a(egl10, eGLDisplay, eGLConfig, 12324);
                    int iA4 = a(egl10, eGLDisplay, eGLConfig, 12323);
                    int iA5 = a(egl10, eGLDisplay, eGLConfig, 12322);
                    int iA6 = a(egl10, eGLDisplay, eGLConfig, 12321);
                    if (iA3 == this.f33753c && iA4 == this.f33754d && iA5 == this.f33755e && iA6 == this.f33756f) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16) {
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i16, this.f33760j)) {
                return this.f33760j[0];
            }
            return 0;
        }
    }

    public void a() {
        this.f33742i.e();
    }

    private void a(Runnable runnable) {
        i iVar = this.f33742i;
        if (runnable != null) {
            j jVar = f33739r;
            synchronized (jVar) {
                iVar.f33782n.add(runnable);
                jVar.notifyAll();
            }
            return;
        }
        throw new IllegalArgumentException("r must not be null");
    }
}
