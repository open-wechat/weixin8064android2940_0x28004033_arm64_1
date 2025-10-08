package com.tencent.mm.plugin.mmplayer.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import j63.p;
import j63.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lt0.d;
import n63.a;
import n63.b;
import n63.c;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b+\u0010,B#\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010-\u001a\u00020\u000e\u00a2\u0006\u0004\b+\u0010.J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R*\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/mmplayer/render/MMSurfaceViewRender;", "Landroid/view/SurfaceView;", "Ln63/b;", "Landroid/graphics/Bitmap;", "getBitmap", "", "getLogTag", "", "isOpaque", "Loh5/f0;", "setOpaqueInfo", "Ln63/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSurfaceListener", "", "type", "setScaleType", "Landroid/graphics/Rect;", "cropRect", "setCropRect", "getScaleType", "Landroid/view/Surface;", "getSurface", "value", "h", "I", "getVideoDegree", "()I", "setVideoDegree", "(I)V", "videoDegree", "Llt0/d;", "q", "Llt0/d;", "getSurfaceViewSwitchHelper", "()Llt0/d;", "setSurfaceViewSwitchHelper", "(Llt0/d;)V", "surfaceViewSwitchHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "thumbplayer-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MMSurfaceViewRender extends SurfaceView implements b {

    /* renamed from: d, reason: collision with root package name */
    public p f139983d;

    /* renamed from: e, reason: collision with root package name */
    public a f139984e;

    /* renamed from: f, reason: collision with root package name */
    public int f139985f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f139986g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int videoDegree;

    /* renamed from: i, reason: collision with root package name */
    public int f139988i;

    /* renamed from: m, reason: collision with root package name */
    public int f139989m;

    /* renamed from: n, reason: collision with root package name */
    public int f139990n;

    /* renamed from: o, reason: collision with root package name */
    public int f139991o;

    /* renamed from: p, reason: collision with root package name */
    public Surface f139992p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public d surfaceViewSwitchHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSurfaceViewRender(Context context) {
        super(context);
        o.g(context, "context");
        this.f139986g = new Rect();
        e();
    }

    @Override // n63.b
    public void a(int i16, int i17) {
        if (this.f139988i == i16 && this.f139989m == i17) {
            this.f139988i = i16;
            this.f139989m = i17;
        } else {
            this.f139988i = i16;
            this.f139989m = i17;
            requestLayout();
        }
    }

    @Override // n63.b
    public void b(int i16, int i17) {
        m2.j(getLogTag(), "setOriginVideoWidthAndHeight videoWidth:" + this.f139988i + ", videoHeight:" + this.f139989m + ", width:" + i16 + ", height:" + i17 + " scaleType:" + this.f139985f, null);
        this.f139990n = i16;
        this.f139991o = i17;
    }

    public final int[] c(float f16, float f17, int i16, int i17) {
        if (f16 < f17) {
            i17 = (int) (i16 / f16);
        } else {
            i16 = (int) (i17 * f16);
        }
        return new int[]{i16, i17};
    }

    @Override // n63.b
    public void d(p onePlayContext) {
        o.g(onePlayContext, "onePlayContext");
        m2.j(getLogTag(), "attach onePlayContext:" + onePlayContext, null);
        this.f139983d = onePlayContext;
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 26) {
            getHolder().setFormat(22);
        }
        getHolder().addCallback(new n63.d(this));
    }

    public Bitmap getBitmap() {
        return null;
    }

    public String getLogTag() {
        p pVar = this.f139983d;
        return String.valueOf(pVar != null ? ((q) pVar).f("MMSurfaceViewRender") : null);
    }

    /* renamed from: getScaleType, reason: from getter */
    public int getF139985f() {
        return this.f139985f;
    }

    /* renamed from: getSurface, reason: from getter */
    public Surface getF139992p() {
        return this.f139992p;
    }

    public final d getSurfaceViewSwitchHelper() {
        return this.surfaceViewSwitchHelper;
    }

    public final int getVideoDegree() {
        return this.videoDegree;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i16, int i17) {
        int[] iArrC;
        int i18;
        int i19;
        int i26;
        int i27;
        super.onMeasure(i16, i17);
        if (this.f139988i == 0 || this.f139989m == 0) {
            setMeasuredDimension(1, 1);
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        float f16 = (this.f139988i * 1.0f) / this.f139989m;
        float f17 = defaultSize;
        float f18 = defaultSize2;
        float f19 = (1.0f * f17) / f18;
        int f139985f = getF139985f();
        if (f139985f == 0) {
            iArrC = c(f16, f19, defaultSize, defaultSize2);
        } else if (f139985f == 1) {
            if (f16 > f19) {
                i19 = (int) (f17 / f16);
                i18 = defaultSize;
            } else {
                i18 = (int) (f18 * f16);
                i19 = defaultSize2;
            }
            iArrC = new int[]{i18, i19};
        } else if (f139985f != 3) {
            if (f16 > f19) {
                i27 = (int) (f17 / f16);
                i26 = defaultSize;
            } else {
                i26 = (int) (f18 * f16);
                i27 = defaultSize2;
            }
            iArrC = new int[]{i26, i27};
        } else if (this.f139986g.isEmpty()) {
            iArrC = c(f16, f19, defaultSize, defaultSize2);
        } else {
            Rect rect = this.f139986g;
            if (this.f139990n == 0 || this.f139991o == 0 || rect.isEmpty()) {
                iArrC = c(f16, f19, defaultSize, defaultSize2);
            } else {
                m2.j(getLogTag(), "cropVideo, video size[" + this.f139988i + ' ' + this.f139989m + "] container:[" + defaultSize + ", " + defaultSize2 + "]  result=" + getMeasuredWidth() + ',' + getMeasuredHeight(), null);
                iArrC = c(f16, f19, defaultSize, defaultSize2);
            }
        }
        post(new c(this, iArrC));
        setMeasuredDimension(iArrC[0], iArrC[1]);
        m2.j(getLogTag(), "handleOnMeasure, type:" + getF139985f() + " video size[" + this.f139988i + ' ' + this.f139989m + "] container:[" + defaultSize + ", " + defaultSize2 + "]  result=" + iArrC[0] + ',' + iArrC[1], null);
    }

    @Override // n63.b
    public void setCropRect(Rect cropRect) {
        o.g(cropRect, "cropRect");
        m2.j(getLogTag(), "setCropRect, cropRect:" + cropRect, null);
        this.f139986g = cropRect;
    }

    @Override // n63.b
    public void setOpaqueInfo(boolean z16) {
    }

    @Override // n63.b
    public void setScaleType(int i16) {
        m2.j(getLogTag(), "setScaleType type:" + i16, null);
        this.f139985f = i16;
    }

    @Override // n63.b
    public void setSurfaceListener(a listener) {
        o.g(listener, "listener");
        this.f139984e = listener;
    }

    public final void setSurfaceViewSwitchHelper(d dVar) {
        this.surfaceViewSwitchHelper = dVar;
    }

    public final void setVideoDegree(int i16) {
        this.videoDegree = i16;
        m2.j(getLogTag(), "setVideoDegree, videoDegree:" + this.videoDegree, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSurfaceViewRender(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f139986g = new Rect();
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSurfaceViewRender(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f139986g = new Rect();
        e();
    }
}
