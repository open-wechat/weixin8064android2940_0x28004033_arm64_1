package s65;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.tencent.mm.view.PhotoView;

/* loaded from: classes14.dex */
public class h3 implements Runnable {

    /* renamed from: d */
    public boolean f352480d;

    /* renamed from: e */
    public final OverScroller f352481e;

    /* renamed from: f */
    public final OverScroller f352482f;

    /* renamed from: g */
    public final Scroller f352483g;

    /* renamed from: h */
    public final Scroller f352484h;

    /* renamed from: i */
    public final Scroller f352485i;

    /* renamed from: m */
    public b3 f352486m;

    /* renamed from: n */
    public int f352487n;

    /* renamed from: o */
    public int f352488o;

    /* renamed from: p */
    public int f352489p;

    /* renamed from: q */
    public int f352490q;

    /* renamed from: r */
    public final RectF f352491r = new RectF();

    /* renamed from: s */
    public final d3 f352492s;

    /* renamed from: t */
    public final /* synthetic */ PhotoView f352493t;

    public h3(PhotoView photoView) {
        this.f352493t = photoView;
        d3 d3Var = new d3(photoView, null);
        this.f352492s = d3Var;
        Context context = photoView.getContext();
        this.f352481e = new OverScroller(context, d3Var);
        this.f352483g = new Scroller(context, d3Var);
        this.f352482f = new OverScroller(context, d3Var);
        this.f352484h = new Scroller(context, d3Var);
        this.f352485i = new Scroller(context, d3Var);
    }

    public final void a() {
        PhotoView photoView = this.f352493t;
        photoView.f200068o.reset();
        Matrix matrix = photoView.f200068o;
        RectF rectF = photoView.K;
        matrix.postTranslate(-rectF.left, -rectF.top);
        Matrix matrix2 = photoView.f200068o;
        PointF pointF = photoView.R;
        matrix2.postTranslate(pointF.x, pointF.y);
        photoView.f200068o.postTranslate(-photoView.H, -photoView.I);
        Matrix matrix3 = photoView.f200068o;
        float f16 = photoView.D;
        PointF pointF2 = photoView.R;
        matrix3.postRotate(f16, pointF2.x, pointF2.y);
        Matrix matrix4 = photoView.f200068o;
        float f17 = photoView.E;
        PointF pointF3 = photoView.Q;
        matrix4.postScale(f17, f17, pointF3.x, pointF3.y);
        photoView.f200068o.postTranslate(photoView.F, photoView.G);
        photoView.u();
    }

    public void b() {
        this.f352493t.removeCallbacks(this);
        this.f352481e.abortAnimation();
        this.f352483g.abortAnimation();
        this.f352482f.abortAnimation();
        this.f352485i.abortAnimation();
        this.f352480d = false;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        boolean zComputeScrollOffset = this.f352483g.computeScrollOffset();
        boolean z17 = false;
        PhotoView photoView = this.f352493t;
        boolean z18 = true;
        if (zComputeScrollOffset) {
            photoView.E = r0.getCurrX() / 10000.0f;
            z16 = false;
        } else {
            z16 = true;
        }
        OverScroller overScroller = this.f352481e;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX() - this.f352489p;
            int currY = overScroller.getCurrY() - this.f352490q;
            photoView.F += currX;
            photoView.G += currY;
            this.f352489p = overScroller.getCurrX();
            this.f352490q = overScroller.getCurrY();
            z16 = false;
        }
        OverScroller overScroller2 = this.f352482f;
        if (overScroller2.computeScrollOffset()) {
            int currX2 = overScroller2.getCurrX() - this.f352487n;
            int currY2 = overScroller2.getCurrY() - this.f352488o;
            this.f352487n = overScroller2.getCurrX();
            this.f352488o = overScroller2.getCurrY();
            photoView.F += currX2;
            photoView.G += currY2;
            z16 = false;
        }
        if (this.f352485i.computeScrollOffset()) {
            photoView.D = r1.getCurrX();
            z16 = false;
        }
        if (this.f352484h.computeScrollOffset() || photoView.T != null) {
            float currX3 = r1.getCurrX() / 10000.0f;
            float currY3 = r1.getCurrY() / 10000.0f;
            Matrix matrix = photoView.f200072q;
            RectF rectF = photoView.L;
            matrix.setScale(currX3, currY3, (rectF.left + rectF.right) / 2.0f, this.f352486m.a());
            Matrix matrix2 = photoView.f200072q;
            RectF rectF2 = this.f352491r;
            matrix2.mapRect(rectF2, photoView.L);
            if (currX3 == 1.0f) {
                RectF rectF3 = photoView.f200060J;
                rectF2.left = rectF3.left;
                rectF2.right = rectF3.right;
            }
            if (currY3 == 1.0f) {
                RectF rectF4 = photoView.f200060J;
                rectF2.top = rectF4.top;
                rectF2.bottom = rectF4.bottom;
            }
            photoView.T = rectF2;
        }
        if (!z16) {
            a();
            if (this.f352480d) {
                photoView.post(this);
                return;
            }
            return;
        }
        this.f352480d = false;
        if (photoView.B) {
            RectF rectF5 = photoView.L;
            float f16 = rectF5.left;
            if (f16 > 0.0f) {
                photoView.F = (int) (photoView.F - f16);
            } else if (rectF5.right < photoView.f200060J.width()) {
                photoView.F -= (int) (photoView.f200060J.width() - photoView.L.right);
            }
            z17 = true;
        }
        if (photoView.C) {
            RectF rectF6 = photoView.L;
            float f17 = rectF6.top;
            if (f17 > 0.0f) {
                photoView.G = (int) (photoView.G - f17);
            } else if (rectF6.bottom < photoView.f200060J.height()) {
                photoView.G -= (int) (photoView.f200060J.height() - photoView.L.bottom);
            }
        } else {
            z18 = z17;
        }
        if (z18) {
            a();
        }
        photoView.invalidate();
        if (photoView.W != null) {
            photoView.post(new g3(this));
        }
    }
}
