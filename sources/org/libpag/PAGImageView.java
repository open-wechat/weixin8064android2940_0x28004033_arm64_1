package org.libpag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.libpag.PAGAnimator;
import org.libpag.PAGFile;
import org.libpag.c;

/* loaded from: classes9.dex */
public class PAGImageView extends View implements PAGAnimator.Listener {
    private volatile int A;
    private volatile int B;
    Paint C;
    private volatile boolean D;
    private volatile boolean E;
    private AtomicBoolean F;
    private boolean G;

    /* renamed from: a, reason: collision with root package name */
    private PAGAnimator f321592a;

    /* renamed from: b, reason: collision with root package name */
    private float f321593b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f321594c;

    /* renamed from: d, reason: collision with root package name */
    protected volatile c.a f321595d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f321596e;

    /* renamed from: f, reason: collision with root package name */
    private volatile Bitmap f321597f;

    /* renamed from: g, reason: collision with root package name */
    private volatile Bitmap f321598g;

    /* renamed from: h, reason: collision with root package name */
    private volatile HardwareBuffer f321599h;

    /* renamed from: i, reason: collision with root package name */
    private volatile Bitmap f321600i;

    /* renamed from: j, reason: collision with root package name */
    private volatile HardwareBuffer f321601j;

    /* renamed from: k, reason: collision with root package name */
    private Matrix f321602k;

    /* renamed from: l, reason: collision with root package name */
    private final ConcurrentHashMap f321603l;

    /* renamed from: m, reason: collision with root package name */
    private String f321604m;

    /* renamed from: n, reason: collision with root package name */
    private PAGComposition f321605n;

    /* renamed from: o, reason: collision with root package name */
    private int f321606o;

    /* renamed from: p, reason: collision with root package name */
    private volatile Matrix f321607p;

    /* renamed from: q, reason: collision with root package name */
    private float f321608q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f321609r;

    /* renamed from: s, reason: collision with root package name */
    private volatile boolean f321610s;

    /* renamed from: t, reason: collision with root package name */
    private int f321611t;

    /* renamed from: u, reason: collision with root package name */
    private int f321612u;

    /* renamed from: v, reason: collision with root package name */
    int f321613v;

    /* renamed from: w, reason: collision with root package name */
    long f321614w;

    /* renamed from: x, reason: collision with root package name */
    private final ArrayList f321615x;

    /* renamed from: y, reason: collision with root package name */
    private volatile int f321616y;

    /* renamed from: z, reason: collision with root package name */
    private volatile int f321617z;

    public interface PAGImageViewListener {
        void onAnimationCancel(PAGImageView pAGImageView);

        void onAnimationEnd(PAGImageView pAGImageView);

        void onAnimationRepeat(PAGImageView pAGImageView);

        void onAnimationStart(PAGImageView pAGImageView);

        void onAnimationUpdate(PAGImageView pAGImageView);
    }

    static {
        fn5.a.a("pag");
    }

    public PAGImageView(Context context) {
        super(context);
        this.f321593b = 30.0f;
        this.f321594c = new AtomicBoolean(false);
        this.f321595d = new c.a();
        this.f321596e = new Object();
        this.f321603l = new ConcurrentHashMap();
        this.f321606o = 2;
        this.f321608q = 1.0f;
        this.f321609r = false;
        this.f321610s = false;
        this.f321612u = 0;
        this.f321613v = -1;
        this.f321614w = 0L;
        this.f321615x = new ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new AtomicBoolean(true);
        this.G = false;
        e();
    }

    private static native int ContentVersion(PAGComposition pAGComposition);

    @Deprecated
    public static long MaxDiskCache() {
        return PAGDiskCache.MaxDiskSize();
    }

    @Deprecated
    public static void SetMaxDiskCache(long j16) {
        PAGDiskCache.SetMaxDiskSize(j16);
    }

    private void b() {
        PAGComposition pAGComposition;
        boolean z16 = false;
        if (this.f321610s) {
            this.f321610s = false;
            z16 = true;
        }
        if (this.f321604m == null && (pAGComposition = this.f321605n) != null) {
            int iContentVersion = ContentVersion(pAGComposition);
            int i16 = this.f321613v;
            boolean z17 = (i16 < 0 || i16 == iContentVersion) ? z16 : true;
            this.f321613v = iContentVersion;
            z16 = z17;
        }
        if (z16) {
            this.f321603l.clear();
            if (this.f321595d.a()) {
                return;
            }
            PAGComposition pAGCompositionA = this.f321605n;
            if (pAGCompositionA == null) {
                pAGCompositionA = a(this.f321604m);
            }
            this.f321595d.a(pAGCompositionA, this.f321616y, this.f321617z, this.f321593b);
        }
    }

    private void c() {
        boolean z16 = this.D && isShown() && d();
        if (this.G == z16) {
            return;
        }
        this.G = z16;
        if (!z16) {
            this.f321592a.setDuration(0L);
            return;
        }
        PAGComposition pAGComposition = this.f321605n;
        this.f321592a.setDuration(pAGComposition != null ? pAGComposition.duration() : this.f321614w);
        this.f321592a.update();
    }

    private boolean d() {
        return this.f321616y > 0 && this.f321617z > 0;
    }

    private void e() {
        this.C = new Paint(6);
        this.f321592a = PAGAnimator.a(getContext(), this);
    }

    private void g() {
        int i16 = this.f321606o;
        if (i16 == 0) {
            return;
        }
        this.f321607p = c.a(i16, this.f321595d.f321647a, this.f321595d.f321648b, this.f321616y, this.f321617z);
    }

    private void h() {
        if (!this.f321595d.b() && this.f321612u == 0 && this.f321616y > 0) {
            f();
        }
        if (this.f321595d.b() && this.f321595d.a()) {
            this.f321612u = this.f321595d.c();
        }
    }

    private void i() {
        synchronized (this.f321596e) {
            this.f321597f = null;
            this.f321598g = null;
            this.f321600i = null;
            if (Build.VERSION.SDK_INT >= 26) {
                if (this.f321599h != null) {
                    this.f321599h.close();
                    this.f321599h = null;
                }
                if (this.f321601j != null) {
                    this.f321601j.close();
                    this.f321601j = null;
                }
            }
        }
    }

    private void j() {
        if (a()) {
            this.f321595d.d();
        }
    }

    public void addListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f321615x.add(pAGImageViewListener);
        }
    }

    public boolean cacheAllFramesInMemory() {
        return this.f321609r;
    }

    public int currentFrame() {
        return this.f321611t;
    }

    public Bitmap currentImage() {
        return this.f321597f;
    }

    public void f() {
        synchronized (this.f321595d) {
            if (!this.f321595d.b()) {
                if (this.f321605n == null) {
                    this.f321605n = a(this.f321604m);
                }
                if (this.f321595d.a(this.f321605n, this.f321616y, this.f321617z, this.f321593b) && this.f321604m != null) {
                    this.f321605n = null;
                }
                if (!this.f321595d.b()) {
                    return;
                }
            }
            g();
            this.f321594c.set(false);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public boolean flush() {
        if (!this.f321595d.b()) {
            f();
            if (!this.f321595d.b()) {
                postInvalidate();
                return false;
            }
        }
        if (this.f321595d.a()) {
            this.f321612u = this.f321595d.c();
        }
        int iA = c.a(this.f321592a.progress(), this.f321612u);
        this.f321611t = iA;
        if (!a(iA)) {
            this.E = false;
            return false;
        }
        this.E = false;
        postInvalidate();
        return true;
    }

    public PAGComposition getComposition() {
        if (this.f321604m != null) {
            return null;
        }
        return this.f321605n;
    }

    public String getPath() {
        return this.f321604m;
    }

    public boolean isPlaying() {
        return this.f321592a.isRunning();
    }

    public Matrix matrix() {
        return this.f321607p;
    }

    public int numFrames() {
        h();
        return this.f321612u;
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321615x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321615x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321615x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321615x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        PAGComposition pAGComposition;
        if (this.D) {
            if (this.G && (pAGComposition = this.f321605n) != null) {
                pAGAnimator.setDuration(pAGComposition.duration());
            }
            flush();
            synchronized (this) {
                arrayList = new ArrayList(this.f321615x);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PAGImageViewListener) it.next()).onAnimationUpdate(this);
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        this.D = true;
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.D = false;
        super.onDetachedFromWindow();
        c();
        this.f321595d.e();
        if (this.f321592a.isRunning()) {
            i();
        }
        this.f321603l.clear();
        this.f321613v = -1;
        this.f321610s = false;
        this.f321594c.set(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f321594c.get() || this.f321597f == null || this.f321597f.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        canvas.save();
        Matrix matrix = this.f321602k;
        if (matrix != null) {
            canvas.concat(matrix);
        }
        if (this.f321607p != null) {
            canvas.concat(this.f321607p);
        }
        try {
            canvas.drawBitmap(this.f321597f, 0.0f, 0.0f, this.C);
        } catch (Exception unused) {
        }
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f321594c.set(true);
        this.f321595d.e();
        this.A = i16;
        this.B = i17;
        this.f321616y = (int) (this.f321608q * i16);
        this.f321617z = (int) (this.f321608q * i17);
        i();
        this.E = true;
        c();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z16) {
        super.onVisibilityAggregated(z16);
        c();
    }

    public void pause() {
        this.f321592a.cancel();
    }

    public void play() {
        this.f321592a.a();
    }

    public void removeListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f321615x.remove(pAGImageViewListener);
        }
    }

    public float renderScale() {
        return this.f321608q;
    }

    public int repeatCount() {
        return this.f321592a.repeatCount();
    }

    public int scaleMode() {
        return this.f321606o;
    }

    public void setCacheAllFramesInMemory(boolean z16) {
        this.f321610s = z16 != this.f321609r;
        this.f321609r = z16;
    }

    public void setComposition(PAGComposition pAGComposition) {
        setComposition(pAGComposition, 30.0f);
    }

    public void setCurrentFrame(int i16) {
        int i17;
        h();
        if (this.f321612u == 0 || !this.f321595d.b() || i16 < 0 || i16 >= (i17 = this.f321612u)) {
            return;
        }
        this.f321611t = i16;
        this.f321592a.setProgress(c.a(i16, i17));
        this.f321592a.update();
    }

    public void setMatrix(Matrix matrix) {
        this.f321607p = matrix;
        this.f321606o = 0;
        if (d()) {
            postInvalidate();
        }
    }

    public boolean setPath(String str) {
        return setPath(str, 30.0f);
    }

    public void setPathAsync(String str, PAGFile.LoadListener loadListener) {
        setPathAsync(str, 30.0f, loadListener);
    }

    public void setRenderScale(float f16) {
        if (this.f321608q == f16) {
            return;
        }
        if (f16 < 0.0f || f16 > 1.0f) {
            f16 = 1.0f;
        }
        this.f321608q = f16;
        this.f321616y = (int) (this.A * f16);
        this.f321617z = (int) (this.B * f16);
        g();
        if (f16 < 1.0f) {
            Matrix matrix = new Matrix();
            this.f321602k = matrix;
            float f17 = 1.0f / f16;
            matrix.setScale(f17, f17);
        }
    }

    public void setRepeatCount(int i16) {
        this.f321592a.setRepeatCount(i16);
    }

    public void setScaleMode(int i16) {
        if (i16 == this.f321606o) {
            return;
        }
        this.f321606o = i16;
        if (!d()) {
            this.f321607p = null;
        } else {
            g();
            postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, float f16, PAGFile.LoadListener loadListener) {
        setPath(str, f16);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f321605n);
        }
    }

    public void setComposition(PAGComposition pAGComposition, float f16) {
        a((String) null, pAGComposition, f16);
    }

    public boolean setPath(String str, float f16) {
        PAGComposition pAGCompositionA = a(str);
        a(str, pAGCompositionA, f16);
        return pAGCompositionA != null;
    }

    public void setPathAsync(final String str, final float f16, final PAGFile.LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.PAGImageView$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f321618d.a(str, f16, loadListener);
            }
        });
    }

    private PAGComposition a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("assets://")) {
            return PAGFile.Load(getContext().getAssets(), str.substring(9));
        }
        return PAGFile.Load(str);
    }

    private void a(String str, PAGComposition pAGComposition, float f16) {
        this.f321594c.set(true);
        this.f321595d.e();
        this.f321593b = f16;
        this.f321607p = null;
        i();
        this.f321604m = str;
        this.f321605n = pAGComposition;
        this.f321611t = 0;
        this.f321592a.setProgress(pAGComposition == null ? 0.0d : pAGComposition.getProgress());
        PAGComposition pAGComposition2 = this.f321605n;
        long jDuration = pAGComposition2 == null ? 0L : pAGComposition2.duration();
        this.f321614w = jDuration;
        if (this.G) {
            this.f321592a.setDuration(jDuration);
        }
        this.f321592a.update();
    }

    private boolean a() {
        if (this.f321595d.b() && this.f321595d.a()) {
            this.f321612u = this.f321595d.c();
        }
        return this.f321603l.size() == this.f321612u;
    }

    public PAGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f321593b = 30.0f;
        this.f321594c = new AtomicBoolean(false);
        this.f321595d = new c.a();
        this.f321596e = new Object();
        this.f321603l = new ConcurrentHashMap();
        this.f321606o = 2;
        this.f321608q = 1.0f;
        this.f321609r = false;
        this.f321610s = false;
        this.f321612u = 0;
        this.f321613v = -1;
        this.f321614w = 0L;
        this.f321615x = new ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new AtomicBoolean(true);
        this.G = false;
        e();
    }

    private boolean a(int i16) {
        HardwareBuffer hardwareBuffer;
        Bitmap bitmap;
        if (!this.f321595d.b() || this.f321594c.get()) {
            return false;
        }
        b();
        j();
        Bitmap bitmap2 = (Bitmap) this.f321603l.get(Integer.valueOf(i16));
        if (bitmap2 != null) {
            this.f321597f = bitmap2;
            return true;
        }
        if (this.f321594c.get() || !this.f321595d.a()) {
            return false;
        }
        if (!this.E && !this.f321595d.a(i16)) {
            return true;
        }
        synchronized (this.f321596e) {
            if (this.f321598g == null || this.f321609r) {
                Pair pairA = a.a(this.f321595d.f321647a, this.f321595d.f321648b, false);
                Object obj = pairA.first;
                if (obj == null) {
                    return false;
                }
                this.f321598g = (Bitmap) obj;
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f321599h = (HardwareBuffer) pairA.second;
                }
            }
            if (this.f321598g == null) {
                return false;
            }
            if (!this.f321609r) {
                if (this.f321600i == null) {
                    Pair pairA2 = a.a(this.f321595d.f321647a, this.f321595d.f321648b, false);
                    if (pairA2.first == null) {
                        return false;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        this.f321601j = (HardwareBuffer) pairA2.second;
                    }
                    this.f321600i = (Bitmap) pairA2.first;
                }
                if (this.F.get()) {
                    bitmap = this.f321598g;
                    hardwareBuffer = this.f321599h;
                } else {
                    bitmap = this.f321600i;
                    hardwareBuffer = this.f321601j;
                }
                this.F.set(!r5.get());
            } else {
                hardwareBuffer = this.f321599h;
                bitmap = this.f321598g;
            }
            if (hardwareBuffer != null) {
                if (!this.f321595d.a(i16, hardwareBuffer)) {
                    return false;
                }
            } else {
                if (!this.f321595d.a(bitmap, i16)) {
                    return false;
                }
                bitmap.prepareToDraw();
            }
            this.f321597f = bitmap;
            if (this.f321609r && this.f321597f != null) {
                this.f321603l.put(Integer.valueOf(i16), this.f321597f);
            }
            return true;
        }
    }

    public PAGImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f321593b = 30.0f;
        this.f321594c = new AtomicBoolean(false);
        this.f321595d = new c.a();
        this.f321596e = new Object();
        this.f321603l = new ConcurrentHashMap();
        this.f321606o = 2;
        this.f321608q = 1.0f;
        this.f321609r = false;
        this.f321610s = false;
        this.f321612u = 0;
        this.f321613v = -1;
        this.f321614w = 0L;
        this.f321615x = new ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new AtomicBoolean(true);
        this.G = false;
        e();
    }
}
