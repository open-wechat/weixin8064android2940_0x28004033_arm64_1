package af;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class j implements l61.l {

    /* renamed from: e, reason: collision with root package name */
    public static final l61.f f2812e = new g();

    /* renamed from: f, reason: collision with root package name */
    public static Handler f2813f;

    /* renamed from: a, reason: collision with root package name */
    public final String f2814a = "MicroMsg.AppBrand.AbsXWebVideoContainerChannel#" + hashCode();

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f2815b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f2816c = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public boolean f2817d = false;

    @Override // l61.l
    public l61.f a() {
        return f2812e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l61.l
    public void b(View view) {
        this.f2815b.remove(view.hashCode());
        ((p) view).setSurfaceTextureListener(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l61.l
    public void c(View view, Runnable runnable) {
        String str = this.f2814a;
        m2.j(str, "transferTo, textureImageViewLike: " + view, null);
        this.f2817d = true;
        ((p) view).setImageBitmap(null);
        int iHashCode = view.hashCode();
        SparseArray sparseArray = this.f2815b;
        TextureView.SurfaceTextureListener surfaceTextureListener = (TextureView.SurfaceTextureListener) sparseArray.get(iHashCode);
        if (surfaceTextureListener == null) {
            i iVarG = g(view, runnable);
            ((p) view).setSurfaceTextureListener(iVarG);
            sparseArray.put(iHashCode, iVarG);
            return;
        }
        m2.s(str, "transferTo, surfaceTextureListener is not null", null);
        SurfaceTexture surfaceTexture = ((p) view).getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, view.getWidth(), view.getHeight());
        }
        if (runnable != null) {
            m2.j(str, "transferTo, run afterTransferToTask when surfaceTextureListener is not null", null);
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l61.l
    public void f(View view) {
        String str = this.f2814a;
        m2.j(str, "onPlayEndWorkaround, textureImageViewLike: " + view, null);
        if (!this.f2817d) {
            m2.j(str, "onPlayEndWorkaround, video is not in pip container", null);
        }
        p pVar = (p) view;
        Bitmap bitmap = pVar.getBitmap();
        if (bitmap == null) {
            m2.s(str, "onPlayEndWorkaround, bitmap is null", null);
        } else {
            pVar.setImageBitmap(bitmap);
        }
    }

    public abstract i g(View view, Runnable runnable);
}
