package a74;

import ah0.v;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a */
    public final FrameLayout f1488a;

    /* renamed from: b */
    public String f1489b;

    /* renamed from: c */
    public final ImageView f1490c;

    /* renamed from: d */
    public Bitmap f1491d;

    /* renamed from: e */
    public Bitmap f1492e;

    /* renamed from: f */
    public boolean f1493f;

    public h(FrameLayout container) {
        o.g(container, "container");
        this.f1488a = container;
        this.f1489b = "MMSurfaceViewSwitchHelper";
        ImageView imageView = new ImageView(container.getContext());
        imageView.setTag("MMSurfaceViewSwitchHelper.COVER_VIEW");
        this.f1490c = imageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(b renderView, Surface surface, Bitmap bitmap) {
        o.g(renderView, "renderView");
        this.f1491d = bitmap;
        if ((surface == null || surface.isValid()) ? false : true) {
            m2.j(d(), "captureFrame return for surface:" + surface + " isValid:" + surface.isValid() + '.', null);
            return;
        }
        m2.j(d(), "captureFrame begin.", null);
        if (!(renderView instanceof SurfaceView)) {
            if (renderView instanceof TextureView) {
                this.f1492e = renderView.getBitmap();
                return;
            }
            return;
        }
        try {
            h0 h0Var = new h0();
            int width = ((SurfaceView) renderView).getWidth();
            int height = ((SurfaceView) renderView).getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/thumbplayer/render/MMSurfaceViewSwitchHelper", "captureFrame", "(Lcom/tencent/mm/plugin/thumbplayer/render/IMMRenderView;Landroid/view/Surface;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/thumbplayer/render/MMSurfaceViewSwitchHelper", "captureFrame", "(Lcom/tencent/mm/plugin/thumbplayer/render/IMMRenderView;Landroid/view/Surface;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            h0Var.f292782d = bitmapCreateBitmap;
            PixelCopy.request((SurfaceView) renderView, bitmapCreateBitmap, new e(this, h0Var), new Handler(Looper.getMainLooper()));
        } catch (Throwable th6) {
            m2.s("MMSurfaceViewSwitchHelper", "captureFrame e:" + th6, null);
        }
    }

    public final void b() {
        m2.j(d(), "detach captureBitmap:" + this.f1492e + " defaultBitmap:" + this.f1491d, null);
        this.f1493f = false;
        this.f1491d = null;
        c();
    }

    public final void c() {
        f0 f0Var;
        try {
            if (this.f1488a.findViewWithTag("MMSurfaceViewSwitchHelper.COVER_VIEW") != null) {
                v.V(new f(this));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.s(d(), "dismissCoverBitmap ignore captureBitmap:" + this.f1492e + '.', null);
            }
        } catch (Throwable unused) {
            m2.e(d(), "dismissCoverBitmap", null);
        }
        this.f1492e = null;
    }

    public final String d() {
        return this.f1489b + '.' + this.f1493f;
    }

    public final void e(View renderView) {
        f0 f0Var;
        o.g(renderView, "renderView");
        View viewFindViewWithTag = this.f1488a.findViewWithTag("MMSurfaceViewSwitchHelper.COVER_VIEW");
        f0 f0Var2 = f0.f319900a;
        if (viewFindViewWithTag != null) {
            m2.s(d(), "showCoverBitmap return for duplicated.", null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Bitmap bitmap = this.f1492e;
            if (bitmap != null) {
                f(renderView, bitmap, " captureFrame success.");
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                f(renderView, this.f1491d, "captureFrame fail.");
            }
        }
    }

    public final void f(View view, Bitmap bitmap, String str) {
        if (bitmap != null) {
            v.V(new g(this, str, bitmap, view));
            return;
        }
        m2.s(d(), "showCoverBitmapInternal " + str + " return for null.", null);
    }
}
