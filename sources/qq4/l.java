package qq4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import rd5.t0;
import rd5.u0;
import vj.p9;
import vj.s7;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final s7 f339125d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f339126e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f339127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f339128g;

    public l(n nVar, s7 s7Var, boolean z16, boolean z17) {
        this.f339128g = nVar;
        this.f339125d = s7Var;
        this.f339126e = z16;
        this.f339127f = z17;
    }

    public final void a(Bitmap bitmap) {
        m2.j("MicroMsg.DrawingPresenter", "GenerateTask: success callback", null);
        ((t0) t0.f344539d).B(new k(this, bitmap));
    }

    public final Rect b(Bitmap bitmap) {
        Rect rect = new Rect(this.f339128g.f339129a.getBaseBoardView().getAliveRect());
        m2.j("MicroMsg.DrawingPresenter", "[saveEditPhoto] clipRectF:%s w:%s h:%s", rect, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        if (rect.left < 0) {
            rect.left = 0;
        }
        if (rect.top < 0) {
            rect.top = 0;
        }
        if (rect.bottom < 0) {
            rect.bottom = 0;
        }
        if (rect.right < 0) {
            rect.right = 0;
        }
        if (rect.bottom > bitmap.getHeight()) {
            rect.bottom = bitmap.getHeight();
        }
        if (rect.right > bitmap.getWidth()) {
            rect.right = bitmap.getWidth();
        }
        return rect;
    }

    public final Rect c(Bitmap bitmap) {
        Rect rectB = b(bitmap);
        float fWidth = (float) ((rectB.width() * 1.0d) / rectB.height());
        m2.j("MicroMsg.DrawingPresenter", "[saveEditPhoto] clipRectF:%s w:%s h:%s ratio:%f", rectB, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Float.valueOf(fWidth));
        double d16 = fWidth;
        n nVar = this.f339128g;
        float f16 = nVar.f339137i;
        if (d16 < f16 - 0.06d || d16 > f16 + 0.06d) {
            if (f16 > fWidth) {
                int iCenterY = rectB.centerY();
                int iWidth = (int) ((rectB.width() * 1.0f) / nVar.f339137i);
                m2.j("MicroMsg.DrawingPresenter", "clipRect.width() : " + rectB.width() + " new height:" + iWidth, null);
                int i16 = iWidth / 2;
                rectB.top = iCenterY - i16;
                rectB.bottom = iCenterY + i16;
                m2.j("MicroMsg.DrawingPresenter", "top :" + rectB.top + " bottom:" + rectB.bottom, null);
            } else {
                int iCenterX = rectB.centerX();
                int iHeight = (int) (rectB.height() * 1.0f * nVar.f339137i);
                m2.j("MicroMsg.DrawingPresenter", "clipRect.height() : " + rectB.height() + " new width:" + iHeight, null);
                int i17 = iHeight / 2;
                rectB.left = iCenterX - i17;
                rectB.right = iCenterX + i17;
                m2.j("MicroMsg.DrawingPresenter", "left :" + rectB.left + " right:" + rectB.right + " cropRectRatio:" + nVar.f339137i, null);
            }
        }
        m2.j("MicroMsg.DrawingPresenter", "ratio clipRect :" + ((rectB.width() * 1.0f) / rectB.height()), null);
        return rectB;
    }

    @Override // java.lang.Runnable
    public void run() {
        u0 u0Var;
        j jVar;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap;
        m2.j("MicroMsg.DrawingPresenter", "GenerateTask run: start on [%s]", Thread.currentThread().getName());
        try {
            try {
                Iterator it = this.f339128g.f339132d.iterator();
                while (it.hasNext()) {
                    gk.b bVar = (gk.b) it.next();
                    bVar.getClass();
                    ((t0) t0.f344539d).B(new gk.d(bVar));
                }
                if (this.f339128g.f339129a.getBaseBoardView().e()) {
                    bitmapCreateBitmap = this.f339128g.f339134f;
                } else {
                    Rect aliveRect = this.f339128g.f339129a.getBaseBoardView().getAliveRect();
                    int iWidth = aliveRect.width();
                    int iHeight = aliveRect.height();
                    if (iWidth <= 0 || iHeight <= 0) {
                        bitmapCreateBitmap = null;
                    } else {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(config);
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(iHeight));
                        arrayList.add(Integer.valueOf(iWidth));
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter$GenerateTask", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/presenter/DrawingPresenter$GenerateTask", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    }
                }
                bitmap = bitmapCreateBitmap;
            } catch (Exception e16) {
                m2.n("MicroMsg.DrawingPresenter", e16, "generate bitmap failed", new Object[0]);
                ((t0) t0.f344539d).B(new i(this, e16));
                if (!this.f339127f) {
                    return;
                }
                u0Var = t0.f344539d;
                jVar = new j(this);
            }
            if (bitmap == null) {
                this.f339125d.a(new NullPointerException("bitmap is null!"));
                if (this.f339127f) {
                    ((t0) t0.f344539d).B(new j(this));
                    return;
                }
                return;
            }
            Canvas canvas = new Canvas(bitmap);
            Iterator it5 = this.f339128g.f339132d.iterator();
            while (it5.hasNext()) {
                gk.b bVar2 = (gk.b) it5.next();
                bVar2.toString();
                bVar2.d().V(canvas);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            x.F(this.f339128g.f339130b.f383235d, options);
            float height = (options.outHeight * 1.0f) / bitmap.getHeight();
            float width = (options.outWidth * 1.0f) / bitmap.getWidth();
            if (height <= width) {
                height = width;
            }
            if (height == 0.0f) {
                height = 1.0f;
            }
            n nVar = this.f339128g;
            int i16 = nVar.f339140l;
            if (i16 > 0 && nVar.f339139k > 0) {
                height = (i16 * 1.0f) / bitmap.getHeight();
                float width2 = (this.f339128g.f339139k * 1.0f) / bitmap.getWidth();
                if (height > width2) {
                    height = width2;
                }
            }
            float fC = this.f339128g.f339129a.getBaseBoardView().c(this.f339128g.f339129a.getBaseBoardView().getMainMatrix());
            Matrix matrix = new Matrix();
            matrix.postScale(height, height, 0.0f, 0.0f);
            matrix.postRotate(-fC);
            Bitmap bitmapK = this.f339128g.k(bitmap, this.f339128g.f339129a.getConfig().f383232a == p9.VIDEO_COVER ? new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()) : this.f339128g.f339137i > 0.0f ? c(bitmap) : b(bitmap), fC, options, matrix);
            w55.f fVar = this.f339128g.f339146r;
            if (fVar != null) {
                bitmapK = fVar.a(bitmapK);
            }
            a(bitmapK);
            if (this.f339127f) {
                u0Var = t0.f344539d;
                jVar = new j(this);
                ((t0) u0Var).B(jVar);
            }
        } catch (Throwable th6) {
            if (this.f339127f) {
                ((t0) t0.f344539d).B(new j(this));
            }
            throw th6;
        }
    }
}
