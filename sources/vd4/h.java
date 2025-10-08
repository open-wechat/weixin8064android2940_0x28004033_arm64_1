package vd4;

import android.media.ImageReader;
import android.opengl.EGLContext;
import android.util.Size;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class h extends d2 {
    public q A;
    public Size B;

    /* renamed from: w */
    public final di5.p f381020w;

    /* renamed from: x */
    public boolean f381021x;

    /* renamed from: y */
    public ImageReader f381022y;

    /* renamed from: z */
    public q3 f381023z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.p scope) {
        super(true, scope);
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f381020w = scope;
    }

    public static final void n(h hVar, Size size) {
        boolean z16;
        Object obj;
        hVar.getClass();
        if (!nd4.b0.p() || size.getWidth() <= 1 || size.getHeight() <= 1) {
            return;
        }
        ImageReader imageReader = hVar.f381022y;
        if (imageReader != null) {
            if (imageReader.getWidth() == size.getWidth()) {
                return;
            }
        }
        ImageReader imageReader2 = hVar.f381022y;
        if (imageReader2 != null) {
            imageReader2.close();
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 1, 1);
        if (imageReaderNewInstance == null) {
            return;
        }
        hVar.f381022y = imageReaderNewInstance;
        Surface surface = imageReaderNewInstance.getSurface();
        kotlin.jvm.internal.o.f(surface, "getSurface(...)");
        hVar.A = new q(surface, size.getWidth(), size.getHeight());
        hd4.c cVarL = hVar.f381021x ? yc4.v.fa().l("ENCODE") : yc4.v.fa().l("CAMERA");
        q qVar = hVar.A;
        kotlin.jvm.internal.o.d(qVar);
        um0.h hVar2 = cVarL != null ? cVarL.f260707d : null;
        m2.j("MicroMsg.RenderTools", "createSurface:" + qVar, null);
        if (qVar.b()) {
            synchronized (qVar.f381118f) {
                z16 = qVar.f381117e;
            }
            if (!z16 && (obj = qVar.f381114b) != null && hVar2 != null) {
                m2.j("MicroMsg.RenderTools", "start createEGLSurface:" + obj.hashCode(), null);
                qVar.f381115c = um0.i.f374260a.i(hVar2.f374256a, obj);
                qVar.c(false);
                m2.j("MicroMsg.RenderTools", "createSurface finished:" + obj.hashCode() + ", " + qVar.a().hashCode(), null);
            }
        }
        ImageReader imageReader3 = hVar.f381022y;
        if (imageReader3 != null) {
            imageReader3.setOnImageAvailableListener(new e(hVar), null);
        }
    }

    public static final void o(h hVar, ByteBuffer byteBuffer, int i16, int i17, boolean z16) {
        int i18;
        hVar.getClass();
        if (z16) {
            i18 = yc4.v.fa().i(null, 0, 0, i16, i17, 1, true);
        } else {
            if (byteBuffer == null) {
                m2.e("MicroMsg.EncodeWindowSurfaceRenderer", "send data is null and should not allowed to send", null);
                return;
            }
            i18 = yc4.v.fa().i(byteBuffer, byteBuffer.capacity(), 4, i16, i17, 0, false);
        }
        di5.q qVar = hVar.f381078s;
        if (qVar != null) {
        }
    }

    @Override // vd4.d2, vd4.o
    public void b(di5.l lVar, c0 c0Var, boolean z16) {
        if (c0Var != null) {
            um0.h hVar = c0Var.f380986d;
            EGLContext eGLContext = hVar != null ? hVar.f374258c : null;
            if (eGLContext != null) {
                this.f381007u = eGLContext;
                m(true);
            }
            b bVar = new b(this);
            ArrayList arrayList = c0Var.f380996n;
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
            int i16 = c0Var.f380983a;
            this.f381073n = i16;
            int i17 = c0Var.f380984b;
            this.f381074o = i17;
            r1 r1Var = this.f381071l;
            if (r1Var != null) {
                r1Var.w(i16, i17);
            }
        }
    }

    @Override // vd4.d2, vd4.o
    public void d(final di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f381020w.invoke(this.f381021x ? "ENCODE" : "CAMERA", new Runnable(callback) { // from class: vd4.g

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f381017d;

            {
                kotlin.jvm.internal.o.g(callback, "function");
                this.f381017d = callback;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f381017d.invoke();
            }
        });
    }

    @Override // vd4.o
    public void f() {
        m2.e("MicroMsg.EncodeWindowSurfaceRenderer", "do release encode surface render ", null);
        q3 q3Var = this.f381023z;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        this.f381023z = null;
        ImageReader imageReader = this.f381022y;
        if (imageReader != null) {
            imageReader.close();
        }
    }

    @Override // vd4.d2, vd4.o
    public void h() {
        d(new f(this));
    }

    @Override // vd4.d2, vd4.o
    public void l(Size renderSize) {
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        super.l(renderSize);
        this.B = renderSize;
    }

    @Override // vd4.d2
    public void m(boolean z16) {
        nd4.b0 b0Var = nd4.b0.f310384a;
        this.f381021x = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_encode_thread_independence_new, false);
        m2.j("MicroMsg.EncodeWindowSurfaceRenderer", "encodeThreadProcess:" + this.f381021x, null);
        if (!this.f381021x) {
            q3 q3Var = new q3("encodeVoipHandler");
            this.f381023z = q3Var;
            q3Var.setLogging(false);
        }
        if (this.f381006t) {
            return;
        }
        m2.j("MicroMsg.EncodeWindowSurfaceRenderer", "createEGLContext, isUseShareContext:" + z16 + ", shareGLContext:" + this.f381007u, null);
        if (this.f381007u == null) {
            return;
        }
        d(new d(this));
        this.f381006t = true;
    }
}
