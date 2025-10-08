package af;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Objects;
import rd5.t0;

/* loaded from: classes8.dex */
public abstract class i implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final Object f2806d;

    /* renamed from: e */
    public final int f2807e;

    /* renamed from: f */
    public volatile Runnable f2808f;

    /* renamed from: g */
    public final /* synthetic */ j f2809g;

    public i(j jVar, Object obj, Runnable runnable) {
        this.f2809g = jVar;
        this.f2806d = obj;
        this.f2807e = obj.hashCode();
        this.f2808f = runnable;
    }

    public final void a(SurfaceTexture surfaceTexture, int i16, int i17) {
        Surface surface;
        j jVar = this.f2809g;
        SparseArray sparseArray = jVar.f2816c;
        int i18 = this.f2807e;
        Pair pairCreate = (Pair) sparseArray.get(i18);
        if (pairCreate == null || pairCreate.second != surfaceTexture) {
            Surface surface2 = new Surface(surfaceTexture);
            pairCreate = Pair.create(surface2, surfaceTexture);
            surface = surface2;
        } else {
            surface = (Surface) pairCreate.first;
        }
        if (c(surface, i16, i17)) {
            jVar.f2816c.put(i18, pairCreate);
        }
    }

    public abstract void b();

    public abstract boolean c(Surface surface, int i16, int i17);

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        String str = this.f2809g.f2814a;
        Objects.toString(this.f2806d);
        a(surfaceTexture, i16, i17);
        Runnable runnable = this.f2808f;
        this.f2808f = null;
        if (runnable != null) {
            j jVar = this.f2809g;
            m2.j(jVar.f2814a, "scheduleAfterTransferToTask", null);
            k0 k0VarA = k0.a(surfaceTexture);
            t0 t0Var = (t0) t0.f344539d;
            t0Var.getClass();
            de5.c cVarZ = t0Var.z(runnable, 300L, false);
            if (k0VarA != null) {
                h hVar = new h(jVar, cVarZ, runnable, k0VarA);
                if (j.f2813f == null) {
                    j.f2813f = new Handler(Looper.getMainLooper());
                }
                Handler handler = j.f2813f;
                synchronized (k0VarA) {
                    j0 j0Var = new j0(hVar, handler);
                    ((ArrayList) k0VarA.f2823b).remove(j0Var);
                    ((ArrayList) k0VarA.f2823b).add(j0Var);
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        j jVar = this.f2809g;
        String str = jVar.f2814a;
        Objects.toString(this.f2806d);
        Objects.toString(surfaceTexture);
        b();
        SparseArray sparseArray = jVar.f2816c;
        int i16 = this.f2807e;
        Pair pair = (Pair) sparseArray.get(i16);
        if (pair == null) {
            return true;
        }
        jVar.f2816c.remove(i16);
        ((Surface) pair.first).release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        j jVar = this.f2809g;
        if (jVar.f2817d) {
            a(surfaceTexture, i16, i17);
        } else {
            m2.s(jVar.f2814a, "onSurfaceTextureSizeChanged, video is not in pip container", null);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
