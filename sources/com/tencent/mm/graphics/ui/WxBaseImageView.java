package com.tencent.mm.graphics.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import be0.d;
import ce0.c;
import ce0.e;
import ce0.f;
import ce0.g;
import com.davemorrissey.labs.subscaleview.performance.ImageDecodeRecord;
import com.davemorrissey.labs.subscaleview.view.ImageSource;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.R;
import com.tencent.mm.graphics.j;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import de0.a;
import de5.b;
import java.lang.ref.WeakReference;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public class WxBaseImageView extends FrameLayout {

    /* renamed from: z */
    public static final /* synthetic */ int f64216z = 0;

    /* renamed from: d */
    public final Context f64217d;

    /* renamed from: e */
    public ViewStub f64218e;

    /* renamed from: f */
    public SubsamplingScaleImageView f64219f;

    /* renamed from: g */
    public d f64220g;

    /* renamed from: h */
    public int f64221h;

    /* renamed from: i */
    public int f64222i;

    /* renamed from: m */
    public long f64223m;

    /* renamed from: n */
    public boolean f64224n;

    /* renamed from: o */
    public final Rect f64225o;

    /* renamed from: p */
    public a f64226p;

    /* renamed from: q */
    public a f64227q;

    /* renamed from: r */
    public boolean f64228r;

    /* renamed from: s */
    public boolean f64229s;

    /* renamed from: t */
    public boolean f64230t;

    /* renamed from: u */
    public boolean f64231u;

    /* renamed from: v */
    public boolean f64232v;

    /* renamed from: w */
    public boolean f64233w;

    /* renamed from: x */
    public boolean f64234x;

    /* renamed from: y */
    public q3 f64235y;

    public WxBaseImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private String getActivityName() {
        Context context = this.f64217d;
        return (context == null || !(context instanceof Activity)) ? "Default" : ((Activity) context).getClass().getSimpleName();
    }

    public Bitmap getFullImageBitmap() {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.getFullImageBitmap();
        }
        return null;
    }

    public PointF getImageViewMatrixScale() {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.getImageViewMatrixScale();
        }
        return null;
    }

    public PointF getImageViewMatrixTranslation() {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.getImageViewMatrixTranslation();
        }
        return null;
    }

    public boolean getInternalTouchEventConsumed() {
        return this.f64219f.getInternalTouchEventConsumed();
    }

    public float getMinScale() {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.getMinScale();
        }
        return 1.0f;
    }

    public float getScale() {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            return subsamplingScaleImageView.getScale();
        }
        return 1.0f;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public void k(View.OnTouchListener onTouchListener) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.addOnTouchListener(onTouchListener);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f64225o.left = getLeft();
        this.f64225o.right = getRight();
        this.f64225o.top = getTop();
        this.f64225o.bottom = getBottom();
        if (getGlobalVisibleRect(this.f64225o)) {
            this.f64224n = true;
            if (!this.f64234x) {
                this.f64234x = true;
                g gVar = g.INSTANCE;
                synchronized (gVar.f23168h) {
                    if (gVar.f23166f) {
                        m2.s("MicroMsg.PerformanceMonitor", "hy: already running. stop last and run new", null);
                        gVar.f23166f = false;
                    }
                    b bVar = gVar.f23167g;
                    if (bVar != null) {
                        bVar.b();
                    }
                    System.gc();
                    gVar.f23165e.clear();
                    WeakReference weakReference = gVar.f23164d;
                    if (weakReference != null && weakReference.get() != null) {
                        gVar.f23165e.put(2, new c((Context) gVar.f23164d.get()));
                    }
                    u0 u0Var = t0.f344539d;
                    f fVar = new f(gVar);
                    gVar.f23167g = fVar;
                    ((t0) u0Var).e(fVar, 0L, 5L);
                    gVar.f23166f = true;
                }
            }
        } else {
            this.f64224n = false;
        }
        u();
    }

    public final void q(int i16) {
        a aVar;
        try {
            if (this.f64219f == null || (aVar = this.f64227q) == null) {
                return;
            }
            aVar.f210305i = (int) (System.currentTimeMillis() - this.f64223m);
            ImageDecodeRecord imageDecodeRecord = this.f64219f.getImageDecodeRecord();
            if (imageDecodeRecord != null) {
                this.f64227q.f210307k = imageDecodeRecord.getMainImageDecodeTime();
            } else {
                this.f64226p.f210307k = 0;
            }
            a aVar2 = this.f64227q;
            aVar2.f210304h = i16;
            aVar2.f210303g = this.f64219f.getRequiredRotation();
            this.f64227q.f210300d = this.f64219f.getSWidth();
            this.f64227q.f210301e = this.f64219f.getSHeight();
            this.f64227q.f210306j = this.f64219f.getFullImageSampleSize();
            a aVar3 = this.f64227q;
            aVar3.f210302f = (int) w6.l(aVar3.f210297a);
        } catch (Exception e16) {
            m2.n("MicroMsg.WxBaseImageView", e16, "fillMainInfo exception", new Object[0]);
        }
    }

    public void r(int i16, int i17) {
        this.f64221h = i16;
        this.f64222i = i17;
    }

    public final void s(int i16) {
        a aVar;
        try {
            if (this.f64219f == null || (aVar = this.f64226p) == null) {
                return;
            }
            aVar.f210305i = (int) (System.currentTimeMillis() - this.f64223m);
            ImageDecodeRecord imageDecodeRecord = this.f64219f.getImageDecodeRecord();
            if (imageDecodeRecord != null) {
                this.f64226p.f210307k = imageDecodeRecord.getPreviewLoadedTime();
            } else {
                this.f64226p.f210307k = 0;
            }
            a aVar2 = this.f64226p;
            aVar2.f210304h = i16;
            aVar2.f210303g = this.f64219f.getPreviewOrientation();
            this.f64226p.f210300d = this.f64219f.getPreviewWidth();
            this.f64226p.f210301e = this.f64219f.getPreviewHeight();
            a aVar3 = this.f64226p;
            aVar3.f210306j = 1;
            aVar3.f210302f = (int) w6.l(aVar3.f210297a);
        } catch (Exception e16) {
            m2.n("MicroMsg.WxBaseImageView", e16, "fillPreviewInfo exception", new Object[0]);
        }
    }

    public void setAllowInterceptTouchEvent(boolean z16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setAllowInterceptTouchEvent(z16);
        }
    }

    public void setAnimateMode(be0.a aVar) {
    }

    public void setCanRefresh(boolean z16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setCanRefresh(z16);
        }
    }

    public void setCustomScaleRate(Float f16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView == null || f16 == null) {
            return;
        }
        subsamplingScaleImageView.setScaleRate(f16.floatValue());
    }

    public void setDrawFullSampleSizeBitmap(boolean z16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setDrawFullSampleSizeBitmap(z16);
        }
    }

    public void setEdgeSwipeListener(SubsamplingScaleImageView.EdgeSwipeListener edgeSwipeListener) {
        this.f64219f.setEdgeSwipeListener(edgeSwipeListener);
    }

    public void setFitType(ImageView.ScaleType scaleType) {
    }

    public void setForceTileFlag(d dVar) {
        this.f64220g = dVar;
    }

    public void setGestureDetectorListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setGestureDetectorListener(simpleOnGestureListener);
        }
    }

    public void setImageViewMatrix(Matrix matrix) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setImageViewMatrix(matrix);
        }
    }

    public void setInternalTouchEventConsumed(boolean z16) {
        this.f64219f.setInternalTouchEventConsumed(z16);
    }

    public void setMinScale(float f16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setMinScale(f16);
        }
    }

    public void setMinimumScaleType(int i16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setMinimumScaleType(i16);
        }
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setOnDoubleTapListener(onDoubleTapListener);
        }
    }

    public void setOnImageLoadEventListener(be0.b bVar) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setOnImageEventListener(new ee0.c(this, bVar));
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setOnLongClickListener(onLongClickListener);
        }
    }

    public void setOnZoomScaleChangedListener(SubsamplingScaleImageView.OnStateChangedListener onStateChangedListener) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setOnStateChangedListener(onStateChangedListener);
        }
    }

    public void setOpenHardware(boolean z16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setOpenHardware(z16);
        }
    }

    public void setScaleChangeReportListener(SubsamplingScaleImageView.ScaleChangeReportListener scaleChangeReportListener) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setScaleChangeReportListener(scaleChangeReportListener);
        }
    }

    public void setScaleRate(float f16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setScaleRate(f16);
        }
    }

    public void setTileBackgroundColor(int i16) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.f64219f;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setTileBackgroundColor(i16);
        }
    }

    public void t(String str, ImageSource imageSource) {
        hashCode();
        if (this.f64220g == d.Tile) {
            if (this.f64219f == null) {
                m2.e("MicroMsg.WxBaseImageView", "WxBaseImageView laodFile mTileIv is null", null);
                return;
            }
            if (str == null) {
                m2.j("MicroMsg.WxBaseImageView", "WxBaseImageView loadFile path is null", null);
                return;
            }
            this.f64218e.setVisibility(0);
            ImageSource imageSourceUri = ImageSource.uri(str);
            imageSourceUri.dimensions(this.f64221h, this.f64222i);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f64223m = jCurrentTimeMillis;
            m2.j("MicroMsg.WxBaseImageView", "onStartLoad imagePath: %s, mStartLoadTime: %d", str, Long.valueOf(jCurrentTimeMillis));
            a aVar = new a();
            this.f64227q = aVar;
            aVar.f210299c = 22;
            aVar.f210297a = str;
            aVar.f210298b = getActivityName();
            this.f64229s = true;
            if (imageSource != null) {
                this.f64226p = new a();
                if (imageSource.getUri() != null) {
                    this.f64226p.f210297a = imageSource.getUri().toString();
                } else {
                    this.f64226p.f210297a = "";
                }
                a aVar2 = this.f64226p;
                String str2 = aVar2.f210297a;
                aVar2.f210299c = 21;
                aVar2.f210298b = getActivityName();
                this.f64228r = true;
            } else {
                this.f64228r = false;
            }
            if (imageSource != null) {
                this.f64219f.setImage(imageSourceUri, imageSource);
            } else {
                this.f64219f.setImage(imageSourceUri);
            }
        }
    }

    public final void u() {
        if (this.f64224n && !this.f64232v) {
            if (!this.f64228r || this.f64230t) {
                if (!this.f64229s || this.f64231u) {
                    m2.j("MicroMsg.WxBaseImageView", "reportImageInfo info ready and report", null);
                    de0.b bVar = de0.b.INSTANCE;
                    a aVar = this.f64227q;
                    a aVar2 = this.f64226p;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (aVar != null) {
                        bVar.a(jCurrentTimeMillis, aVar);
                    }
                    if (aVar2 != null) {
                        bVar.a(jCurrentTimeMillis, aVar2);
                    }
                    this.f64232v = true;
                }
            }
        }
    }

    public WxBaseImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64218e = null;
        this.f64219f = null;
        this.f64220g = d.Tile;
        this.f64224n = false;
        this.f64225o = new Rect();
        this.f64233w = false;
        this.f64234x = false;
        this.f64235y = null;
        this.f64217d = context;
        LayoutInflater.from(getContext()).inflate(R.layout.d3u, (ViewGroup) this, true);
        ViewStub viewStub = (ViewStub) findViewById(R.id.nq7);
        this.f64218e = viewStub;
        View viewInflate = viewStub.inflate();
        if (viewInflate != null) {
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewInflate;
            this.f64219f = subsamplingScaleImageView;
            subsamplingScaleImageView.setVisibility(0);
        }
        e eVar = e.INSTANCE;
        if (!eVar.f23160g) {
            eVar.f23160g = true;
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.Metronome", "[start] stack:%s", new c4());
            eVar.h().postFrameCallback(eVar);
        }
        g gVar = g.INSTANCE;
        gVar.getClass();
        gVar.f23164d = new WeakReference(context);
        this.f64219f.setOnAttachStateChangeListener(new ee0.a(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f64215a);
        try {
            setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
