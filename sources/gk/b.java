package gk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import qe0.u0;
import rd5.t0;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: p */
    public static final b f247720p = new c();

    /* renamed from: a */
    public qq4.q f247721a;

    /* renamed from: b */
    public Matrix f247722b;

    /* renamed from: c */
    public Rect f247723c;

    /* renamed from: d */
    public Rect f247724d;

    /* renamed from: e */
    public boolean f247725e;

    /* renamed from: f */
    public boolean f247726f;

    /* renamed from: g */
    public Bitmap f247727g;

    /* renamed from: j */
    public Runnable f247730j;

    /* renamed from: k */
    public Runnable f247731k;

    /* renamed from: o */
    public f f247735o;

    /* renamed from: h */
    public final Paint f247728h = new Paint();

    /* renamed from: i */
    public final Canvas f247729i = new Canvas();

    /* renamed from: l */
    public final PointF f247732l = new PointF();

    /* renamed from: m */
    public final PointF f247733m = new PointF();

    /* renamed from: n */
    public final float[] f247734n = new float[9];

    public void A() {
        m2.j("MicroMsg.BaseArtist" + m(), "[onSelected] ", null);
    }

    public abstract void B();

    public void C() {
        if (d().pop() != null) {
            d().z0();
        }
        ((qq4.n) this.f247721a).f339129a.removeCallbacks(this.f247730j);
        s65.h hVar = ((qq4.n) this.f247721a).f339129a;
        e eVar = new e(this);
        this.f247730j = eVar;
        hVar.postDelayed(eVar, 66L);
    }

    public void D(boolean z16) {
        Canvas canvas = this.f247729i;
        canvas.setBitmap(e());
        ul.m mVarD = d();
        if (mVarD == null) {
            m2.j("MicroMsg.BaseArtist", "updateCache: cache is null", null);
        } else {
            mVarD.n(canvas, z16);
            canvas.drawArc(0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, true, this.f247728h);
        }
    }

    public void E(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        PointF pointF = this.f247732l;
        if (pointerCount > 1) {
            PointF pointF2 = this.f247733m;
            pointF2.x = motionEvent.getX(1);
            pointF2.y = motionEvent.getY(1);
        } else if (motionEvent.getPointerCount() == 1) {
            pointF.x = motionEvent.getX(0);
            pointF.y = motionEvent.getY(0);
        }
        if (motionEvent.getActionMasked() == 6) {
            if (motionEvent.getPointerCount() <= 1 || 1 - motionEvent.getActionIndex() < 0 || 1 - motionEvent.getActionIndex() >= motionEvent.getPointerCount()) {
                pointF.x = motionEvent.getX(0);
                pointF.y = motionEvent.getY(0);
            } else {
                pointF.x = motionEvent.getX(1 - motionEvent.getActionIndex());
                pointF.y = motionEvent.getY(1 - motionEvent.getActionIndex());
            }
        }
    }

    public float[] a(float f16, float f17) {
        Matrix matrix = new Matrix(this.f247722b);
        this.f247722b.invert(matrix);
        float[] fArr = {f16, f17};
        matrix.mapPoints(fArr);
        return fArr;
    }

    public void b(final String str) {
        ((qq4.n) this.f247721a).f339129a.removeCallbacks(this.f247731k);
        s65.h hVar = ((qq4.n) this.f247721a).f339129a;
        Runnable runnable = new Runnable() { // from class: gk.b$$a
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f247736d;
                bVar.z(str);
                bVar.q();
                bVar.f247731k = null;
            }
        };
        this.f247731k = runnable;
        hVar.postDelayed(runnable, 66L);
    }

    public Rect c() {
        return ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getBoardRect();
    }

    public ul.m d() {
        qq4.q qVar = this.f247721a;
        a aVarM = m();
        qq4.n nVar = (qq4.n) qVar;
        nVar.getClass();
        ArtistCacheManager artistCacheManagerA = ArtistCacheManager.a();
        String str = nVar.f339130b.f383235d;
        artistCacheManagerA.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(str);
        HashMap map = ArtistCacheManager.f60704d;
        if (zIsEmpty) {
            if (map.containsKey(artistCacheManagerA.f60706a)) {
                return ((ul.c) map.get(artistCacheManagerA.f60706a)).b(aVarM);
            }
            m2.e("MicroMsg.ArtistCacheManager", "[getArtistCache] id is not contains! %s", artistCacheManagerA.f60706a);
        } else {
            if (map.containsKey(str)) {
                return ((ul.c) map.get(str)).b(aVarM);
            }
            m2.e("MicroMsg.ArtistCacheManager", "[getArtistCache] id is not contains! %s", str);
        }
        return null;
    }

    public Bitmap e() {
        int iWidth;
        int iHeight;
        Bitmap bitmap = this.f247727g;
        if (bitmap == null || bitmap.isRecycled()) {
            Rect imageBitmapRect = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getImageBitmapRect();
            if (imageBitmapRect.isEmpty() || !((qq4.n) this.f247721a).f339129a.getBaseBoardView().e()) {
                iWidth = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getBoardRect().width();
                iHeight = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getBoardRect().height();
            } else {
                iWidth = imageBitmapRect.width();
                iHeight = imageBitmapRect.height();
            }
            if (iWidth <= 0 || iHeight <= 0) {
                return null;
            }
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iHeight));
            arrayList.add(Integer.valueOf(iWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/artists/BaseArtist", "getCacheBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/artists/BaseArtist", "getCacheBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.f247727g = bitmapCreateBitmap;
        }
        return this.f247727g;
    }

    public int f(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() <= 1) {
            return 0;
        }
        int x16 = (int) (motionEvent.getX(0) - motionEvent.getX(1));
        int y16 = (int) (motionEvent.getY(0) - motionEvent.getY(1));
        return (int) Math.sqrt((x16 * x16) + (y16 * y16));
    }

    public int[] g(MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (motionEvent.getPointerCount() > 1) {
            iArr[0] = (int) (motionEvent.getX(0) - motionEvent.getX(1));
            iArr[1] = (int) (motionEvent.getY(0) - motionEvent.getY(1));
        }
        return iArr;
    }

    public Matrix h() {
        return ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getMainMatrix();
    }

    public float i() {
        Matrix matrix = this.f247722b;
        float[] fArr = this.f247734n;
        matrix.getValues(fArr);
        double d16 = fArr[1];
        this.f247722b.getValues(fArr);
        return Math.round(Math.atan2(d16, fArr[0]) * 57.29577951308232d);
    }

    public float j(Matrix matrix) {
        float[] fArr = this.f247734n;
        matrix.getValues(fArr);
        double d16 = fArr[1];
        matrix.getValues(fArr);
        return Math.round(Math.atan2(d16, fArr[0]) * 57.29577951308232d);
    }

    public float k() {
        Matrix matrix = this.f247722b;
        float[] fArr = this.f247734n;
        matrix.getValues(fArr);
        float f16 = fArr[3];
        this.f247722b.getValues(fArr);
        float f17 = fArr[0];
        return (float) Math.sqrt((f17 * f17) + (f16 * f16));
    }

    public u0 l() {
        qq4.q qVar = this.f247721a;
        if (qVar != null) {
            return ((qq4.n) qVar).f339153y;
        }
        return null;
    }

    public abstract a m();

    public boolean n() {
        try {
            return d().T(true) > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        PointF pointF = this.f247732l;
        if (pointerCount <= 1) {
            if (motionEvent.getPointerCount() == 1) {
                return Math.abs(pointF.x - motionEvent.getX(0)) > 3.0f || Math.abs(pointF.y - motionEvent.getY(0)) > 3.0f;
            }
            return false;
        }
        if (Math.abs(pointF.x - motionEvent.getX(0)) <= 3.0f && Math.abs(pointF.y - motionEvent.getY(0)) <= 3.0f) {
            PointF pointF2 = this.f247733m;
            if (Math.abs(pointF2.x - motionEvent.getX(1)) <= 3.0f && Math.abs(pointF2.y - motionEvent.getY(1)) <= 3.0f) {
                return false;
            }
        }
        return true;
    }

    public boolean p() {
        return ((qq4.n) this.f247721a).f().m() == m();
    }

    public void q() {
        ((qq4.n) this.f247721a).f339129a.getBaseBoardView().postInvalidate();
    }

    public void r() {
        ((qq4.n) this.f247721a).f339129a.getBaseFooterView().postInvalidate();
    }

    public void s() {
        m2.j("MicroMsg.BaseArtist" + m(), "[onAlive] isAlive:%s", Boolean.valueOf(this.f247725e));
        if (this.f247725e) {
            return;
        }
        this.f247725e = true;
        ul.m mVarD = d();
        if (mVarD != null) {
            mVarD.I(false);
            mVarD.F(false);
        } else {
            m2.e("MicroMsg.BaseArtist", "[onAlive] type:%s cache is null", m());
        }
        this.f247727g = e();
    }

    public void t(qq4.q qVar, Matrix matrix, Rect rect) {
        m2.j("MicroMsg.BaseArtist" + m(), "[onCreate]", null);
        this.f247726f = true;
        this.f247721a = qVar;
        this.f247722b = matrix;
        this.f247723c = rect;
        this.f247724d = rect;
    }

    public void u(Canvas canvas) {
        Bitmap bitmap = this.f247727g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f247727g, 0.0f, 0.0f, (Paint) null);
    }

    public void v() {
        this.f247726f = false;
        this.f247725e = false;
        m2.j("MicroMsg.BaseArtist" + m(), "[onDestroy]", null);
        ((t0) t0.f344539d).B(new d(this));
    }

    public boolean w(MotionEvent motionEvent) {
        if (!o(motionEvent)) {
            return false;
        }
        E(motionEvent);
        return false;
    }

    public abstract void x(Canvas canvas);

    public void y() {
        m2.j("MicroMsg.BaseArtist", "[onFinish] type:%s", m());
        this.f247725e = false;
        this.f247726f = false;
        ul.m mVarD = d();
        if (mVarD != null) {
            mVarD.F(true);
        } else {
            m2.e("MicroMsg.BaseArtist", "[onFinish] type:%s cache is null", m());
        }
        ((t0) t0.f344539d).B(new d(this));
    }

    public abstract void z(String str);
}
