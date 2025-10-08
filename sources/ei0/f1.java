package ei0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.view.Surface;
import android.view.View;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.xweb.WebView;
import qb2.nc;

/* loaded from: classes13.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f221400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(i1 i1Var) {
        super(0);
        this.f221400d = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Canvas canvasLockCanvas;
        i1 i1Var = this.f221400d;
        View view = i1Var.f221429e;
        if (view != null) {
            synchronized (i1Var) {
                int measuredWidth = view.getMeasuredWidth() - (view.getMeasuredWidth() % 4);
                int measuredHeight = view.getMeasuredHeight() - (view.getMeasuredHeight() % 4);
                if (measuredWidth > 0 && measuredHeight > 0) {
                    if (measuredWidth != i1Var.f221438n || measuredHeight != i1Var.f221439o) {
                        i1Var.f221438n = measuredWidth;
                        i1Var.f221439o = measuredHeight;
                        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                        boolean z16 = measuredWidth < measuredHeight;
                        ((v4) x0Var).getClass();
                        nc.f334681a.a0(measuredWidth, measuredHeight, z16, true);
                        if (i1Var.f221425a.f221485e) {
                            i1Var.f221437m.y = (i1Var.f221439o - i1Var.a().y) - i1Var.f221435k.getHeight();
                        }
                    }
                    if (i1Var.f221430f == null) {
                        v0 v0Var = i1Var.f221425a;
                        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.live.core.core.anchor.LiveAnchorTRTCCore");
                        i1Var.f221430f = new ri0.z0(((th0.q) v0Var).f221499r.getEGLContext(), measuredWidth, measuredHeight, new b1(i1Var));
                    }
                    if (i1Var.f221425a.D.e()) {
                        ri0.z0 z0Var = i1Var.f221430f;
                        if (z0Var != null) {
                            z0Var.f(ri0.u0.f346232d);
                        }
                        ri0.z0 z0Var2 = i1Var.f221430f;
                        if (z0Var2 != null) {
                            z0Var2.e(-1, i1Var.f221435k, i1Var.f221436l, i1Var.f221437m);
                        }
                    } else {
                        ri0.z0 z0Var3 = i1Var.f221430f;
                        if (z0Var3 != null) {
                            z0Var3.f(ri0.u0.f346233e);
                        }
                    }
                    ri0.z0 z0Var4 = i1Var.f221430f;
                    if (z0Var4 != null) {
                        z0Var4.d(measuredWidth, measuredHeight);
                    }
                    Surface surface = i1Var.f221428d;
                    if (surface != null && (canvasLockCanvas = surface.lockCanvas(null)) != null) {
                        if (i1Var.f221425a.f221485e) {
                            canvasLockCanvas.translate(0.0f, measuredHeight);
                            canvasLockCanvas.scale(1.0f, -1.0f);
                        }
                        if (i1Var.f221425a.D.f() || !view.isLaidOut()) {
                            Bitmap bitmap = i1Var.f221426b;
                            if (bitmap != null) {
                                canvasLockCanvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, measuredWidth, measuredHeight), (Paint) null);
                            }
                        } else {
                            i1Var.f221426b = null;
                            if (!(view instanceof WebView) || ((WebView) view).getParent() == null) {
                                canvasLockCanvas.drawPaint((Paint) ((oh5.n) i1Var.f221432h).getValue());
                                canvasLockCanvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                                view.draw(canvasLockCanvas);
                            } else {
                                Bitmap bitmapG = ((WebView) view).g();
                                if (bitmapG != null) {
                                    canvasLockCanvas.drawBitmap(bitmapG, (Rect) null, new Rect(0, 0, measuredWidth, measuredHeight), (Paint) null);
                                }
                            }
                        }
                        Surface surface2 = i1Var.f221428d;
                        if (surface2 != null) {
                            surface2.unlockCanvasAndPost(canvasLockCanvas);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
