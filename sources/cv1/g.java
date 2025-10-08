package cv1;

import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class g implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final hv1.n f206395d;

    /* renamed from: e */
    public final String f206396e;

    /* renamed from: f */
    public um0.h f206397f;

    /* renamed from: g */
    public SurfaceTexture f206398g;

    /* renamed from: h */
    public Surface f206399h;

    /* renamed from: i */
    public HandlerThread f206400i;

    /* renamed from: m */
    public q3 f206401m;

    /* renamed from: n */
    public di5.l f206402n;

    /* renamed from: o */
    public di5.a f206403o;

    /* renamed from: p */
    public final ArrayList f206404p;

    public g(hv1.n renderer) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        this.f206395d = renderer;
        this.f206396e = "MicroMsg.EmojiCaptureRenderSurface";
        this.f206404p = new ArrayList();
        a();
        renderer.f328725q = new a(this);
    }

    public final void a() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("EmojiCaptureRenderSurface_renderThread", -2);
        handlerThreadA.start();
        this.f206401m = new q3(handlerThreadA.getLooper());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f206404p;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b((di5.a) it.next());
        }
        this.f206400i = handlerThreadA;
    }

    public final void b(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        q3 q3Var = this.f206401m;
        if (q3Var == null) {
            this.f206404p.add(r16);
        } else if (q3Var != null) {
            q3Var.post(new Runnable(r16) { // from class: cv1.f

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f206394d;

                {
                    kotlin.jvm.internal.o.g(r16, "function");
                    this.f206394d = r16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f206394d.invoke();
                }
            });
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j(this.f206396e, "onSurfaceTextureAvailable: ", null);
        if (this.f206401m == null) {
            a();
        }
        b(new b(this, surfaceTexture, i16, i17));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j(this.f206396e, "onSurfaceTextureDestroyed: ", null);
        b(new c(this));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j(this.f206396e, "onSurfaceTextureSizeChanged: ", null);
        b(new d(this, i16, i17));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
