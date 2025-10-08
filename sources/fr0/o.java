package fr0;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import zj0.p0;

/* loaded from: classes13.dex */
public final class o implements d, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final int f232939d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Surface f232940e;

    /* renamed from: f, reason: collision with root package name */
    public p0 f232941f;

    /* renamed from: g, reason: collision with root package name */
    public um0.h f232942g;

    /* renamed from: h, reason: collision with root package name */
    public lm0.c f232943h;

    /* renamed from: i, reason: collision with root package name */
    public SurfaceTexture f232944i;

    /* renamed from: m, reason: collision with root package name */
    public i f232945m;

    /* renamed from: n, reason: collision with root package name */
    public h f232946n;

    /* renamed from: o, reason: collision with root package name */
    public h f232947o;

    /* renamed from: q, reason: collision with root package name */
    public boolean f232949q;

    /* renamed from: s, reason: collision with root package name */
    public final HandlerThread f232951s;

    /* renamed from: t, reason: collision with root package name */
    public final Handler f232952t;

    /* renamed from: u, reason: collision with root package name */
    public final List f232953u;

    /* renamed from: p, reason: collision with root package name */
    public final Object f232948p = new Object();

    /* renamed from: r, reason: collision with root package name */
    public am0.j f232950r = new am0.j(0, 0);

    public o(int i16) {
        this.f232939d = i16;
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("ShootComposing-Use", -2);
        this.f232951s = handlerThreadA;
        this.f232953u = new ArrayList();
        handlerThreadA.start();
        this.f232952t = new Handler(handlerThreadA.getLooper());
    }

    public static final void e(o oVar) {
        ArrayList arrayList = (ArrayList) oVar.f232953u;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).f232899a.close();
        }
        arrayList.clear();
        i iVar = oVar.f232945m;
        if (iVar != null) {
            for (c cVar : iVar.f232927b) {
                cVar.f232899a.close();
            }
        }
        oVar.f232945m = null;
        h hVar = oVar.f232946n;
        if (hVar != null) {
            int[] iArr = hVar.f232917d;
            if (iArr[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                iArr[0] = 0;
            }
            int i16 = hVar.f232918e;
            if (i16 != 0) {
                GLES20.glDeleteProgram(i16);
                hVar.f232918e = 0;
            }
        }
        oVar.f232946n = null;
        h hVar2 = oVar.f232947o;
        if (hVar2 != null) {
            int[] iArr2 = hVar2.f232917d;
            if (iArr2[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr2, 0);
                iArr2[0] = 0;
            }
            int i17 = hVar2.f232918e;
            if (i17 != 0) {
                GLES20.glDeleteProgram(i17);
                hVar2.f232918e = 0;
            }
        }
        oVar.f232947o = null;
        lm0.c cVar2 = oVar.f232943h;
        if (cVar2 != null) {
            cVar2.close();
        }
        oVar.f232943h = null;
        um0.h hVar3 = oVar.f232942g;
        if (hVar3 != null) {
            um0.i.f374260a.s(hVar3);
            oVar.f232942g = null;
        }
    }

    public static final void f(o oVar, p0 p0Var, am0.j jVar) {
        synchronized (oVar.f232948p) {
            oVar.f232949q = false;
        }
        oVar.f232942g = um0.i.f374260a.k(null, null, 1, 1, p0Var.J0());
        oVar.f232943h = new lm0.c(false, 24L);
        lm0.c cVar = oVar.f232943h;
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar != null ? cVar.f298746e : 0);
        surfaceTexture.setDefaultBufferSize(jVar.f4312a, jVar.f4313b);
        surfaceTexture.setOnFrameAvailableListener(oVar, oVar.f232952t);
        oVar.f232944i = surfaceTexture;
        oVar.f232940e = new Surface(oVar.f232944i);
        oVar.f232945m = new i(oVar.f232939d, jVar);
        oVar.f232946n = new h(g.TEXTURE_OES, true);
    }

    @Override // fr0.d
    public void a(VideoFrame frame) {
        kotlin.jvm.internal.o.g(frame, "frame");
        if (!(frame instanceof c)) {
            throw new IllegalArgumentException("frame is not CamSessionTextureVideoFrame");
        }
        this.f232952t.post(new m(this, frame));
    }

    @Override // fr0.d
    public Object b(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        this.f232952t.post(new j(this, nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // fr0.d
    public void c(p0 camManager, am0.j frameSize) throws InterruptedException {
        kotlin.jvm.internal.o.g(camManager, "camManager");
        kotlin.jvm.internal.o.g(frameSize, "frameSize");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        k kVar = new k(countDownLatch, this, frameSize, camManager);
        if (this.f232951s.isAlive()) {
            this.f232952t.post(kVar);
        }
        countDownLatch.await();
    }

    @Override // fr0.d
    public void d() {
        try {
            Result.Companion companion = Result.INSTANCE;
            n nVar = new n(this);
            HandlerThread handlerThread = this.f232951s;
            if (handlerThread.isAlive()) {
                this.f232952t.post(nVar);
            }
            Result.m311constructorimpl(Boolean.valueOf(handlerThread.quitSafely()));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    @Override // fr0.d
    public Surface getSurface() {
        return this.f232940e;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Object objM311constructorimpl;
        c cVar;
        int i16;
        int i17;
        am0.j jVar;
        synchronized (this.f232948p) {
            if (surfaceTexture == null) {
                return;
            }
            if (this.f232942g == null) {
                return;
            }
            if (this.f232949q) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    surfaceTexture.updateTexImage();
                    Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                return;
            }
            h hVar = this.f232946n;
            if (hVar == null) {
                return;
            }
            i iVar = this.f232945m;
            if (iVar == null) {
                return;
            }
            p0 p0Var = this.f232941f;
            if (p0Var == null) {
                return;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(hVar.f232916c);
                iVar.f232927b[iVar.f232928c].a();
                int i18 = iVar.f232928c;
                iVar.f232928c = (i18 + 1) % iVar.f232926a;
                cVar = iVar.f232927b[i18];
                cVar.f232900b = surfaceTexture.getTimestamp();
                lm0.c cVar2 = this.f232943h;
                i16 = cVar2 != null ? cVar2.f298746e : 0;
                i17 = cVar.f232899a.f298746e;
                jVar = this.f232950r;
            } catch (Throwable th7) {
                Result.Companion companion4 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th7));
            }
            if (!hVar.c(i16, i17, jVar.f4312a, jVar.f4313b)) {
                m2.e("TextureVideoFrameSender", "Failed to render texture", null);
                return;
            }
            cVar.f232901c = GLES30.glFenceSync(37143, 0);
            GLES20.glFlush();
            p0Var.d0(cVar);
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.e("TextureVideoFrameSender", "Failed to render: " + thM314exceptionOrNullimpl, null);
            }
            return;
        }
    }

    @Override // fr0.d
    public void onPause() {
        synchronized (this.f232948p) {
            this.f232949q = true;
        }
    }

    @Override // fr0.d
    public void onResume() {
        synchronized (this.f232948p) {
            this.f232949q = false;
        }
    }

    @Override // fr0.d
    public void release() {
        l lVar = new l(this);
        if (this.f232951s.isAlive()) {
            this.f232952t.post(lVar);
        }
    }
}
