package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.view.SurfaceView;
import android.view.TextureView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z80 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f109238d;

    /* renamed from: e */
    public int f109239e;

    /* renamed from: f */
    public final /* synthetic */ h90 f109240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z80(h90 h90Var, Continuation continuation) {
        super(2, continuation);
        this.f109240f = h90Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z80(this.f109240f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z80) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109239e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h90 h90Var = this.f109240f;
            SurfaceView f64624g = h90Var.f106849r.getF64624g();
            if (f64624g != null) {
                Point pointB = com.tencent.mm.ui.nk.b(f64624g.getContext());
                boolean z16 = pointB.x > pointB.y;
                com.tencent.mm.sdk.platformtools.m2.s(h90Var.f106848q, "isHorizontal= " + z16 + " surfaceView.isValid=" + f64624g.getHolder().getSurface().isValid(), null);
                if (z16 || !f64624g.getHolder().getSurface().isValid()) {
                    xh0.w wVarY1 = h90Var.y1();
                    yh0.c cVar = wVarY1 instanceof yh0.c ? (yh0.c) wVarY1 : null;
                    Bitmap bitmapF = cVar != null ? cVar.f(Bitmap.Config.ARGB_8888) : null;
                    this.f109238d = bitmapF;
                    this.f109239e = 2;
                    if (kotlinx.coroutines.j1.b(500L, this) == aVar) {
                        return aVar;
                    }
                    bitmap2 = bitmapF;
                    bitmap = bitmap2;
                } else {
                    this.f109239e = 1;
                    obj = h90.s1(h90Var, f64624g, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    bitmap = (Bitmap) obj;
                }
            } else {
                TextureView videoView = h90Var.f106849r.getVideoView();
                bitmap = videoView != null ? videoView.getBitmap() : null;
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            bitmap = (Bitmap) obj;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap2 = (Bitmap) this.f109238d;
            ResultKt.throwOnFailure(obj);
            bitmap = bitmap2;
        }
        if (bitmap == null) {
            return null;
        }
        if (di0.b.T1 == null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LiveCoreSecondaryDevice", "createInstance", new Object[0]);
            di0.b.T1 = new di0.b();
        }
        di0.b bVar = di0.b.T1;
        kotlin.jvm.internal.o.d(bVar);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i17 = bVar.J1;
        int i18 = bVar.K1;
        if (width == 0 || height == 0 || i17 == 0 || i18 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(i17 / width, i18 / height);
        je0.a aVar2 = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar2.c(Boolean.FALSE);
        aVar2.c(matrix);
        aVar2.c(Integer.valueOf(height));
        aVar2.c(Integer.valueOf(width));
        aVar2.c(0);
        aVar2.c(0);
        aVar2.c(bitmap);
        Object obj2 = new Object();
        ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin$getFrameShotSecondary$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin$getFrameShotSecondary$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }
}
