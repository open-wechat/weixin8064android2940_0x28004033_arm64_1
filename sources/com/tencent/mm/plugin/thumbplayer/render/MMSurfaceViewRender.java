package com.tencent.mm.plugin.thumbplayer.render;

import a74.a;
import a74.b;
import a74.c;
import a74.d;
import a74.h;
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
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u00a2\u0006\u0004\b0\u00101B#\b\u0016\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\u0006\u00102\u001a\u00020\u0011\u00a2\u0006\u0004\b0\u00103J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016R*\u0010#\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00118\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/render/MMSurfaceViewRender;", "Landroid/view/SurfaceView;", "La74/b;", "", "getTagPrefix", "Landroid/graphics/Bitmap;", "getBitmap", "getLogTag", "", "isOpaque", "Loh5/f0;", "setOpaqueInfo", "tag", "setTagPrefix", "La74/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSurfaceListener", "", "type", "setScaleType", "Landroid/graphics/Rect;", "cropRect", "setCropRect", "getScaleType", "Landroid/view/Surface;", "getSurface", "getVideoWidth", "getVideoHeight", "value", "h", "I", "getVideoDegree", "()I", "setVideoDegree", "(I)V", "videoDegree", "La74/h;", "o", "La74/h;", "getSurfaceViewSwitchHelper", "()La74/h;", "setSurfaceViewSwitchHelper", "(La74/h;)V", "surfaceViewSwitchHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "thumbplayer-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MMSurfaceViewRender extends SurfaceView implements b {

    /* renamed from: d, reason: collision with root package name */
    public String f164500d;

    /* renamed from: e, reason: collision with root package name */
    public a f164501e;

    /* renamed from: f, reason: collision with root package name */
    public int f164502f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f164503g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int videoDegree;

    /* renamed from: i, reason: collision with root package name */
    public int f164505i;

    /* renamed from: m, reason: collision with root package name */
    public int f164506m;

    /* renamed from: n, reason: collision with root package name */
    public Surface f164507n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public h surfaceViewSwitchHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSurfaceViewRender(Context context) {
        super(context);
        o.g(context, "context");
        this.f164500d = "PREFIX";
        this.f164503g = new Rect();
        c();
    }

    /* renamed from: getTagPrefix, reason: from getter */
    private final String getF164500d() {
        return this.f164500d;
    }

    @Override // a74.b
    public void a(int i16, int i17) {
        if (this.f164505i == i16 && this.f164506m == i17) {
            this.f164505i = i16;
            this.f164506m = i17;
        } else {
            this.f164505i = i16;
            this.f164506m = i17;
            requestLayout();
        }
    }

    public final int[] b(float f16, float f17, int i16, int i17) {
        if (f16 < f17) {
            i17 = (int) (i16 / f16);
        } else {
            i16 = (int) (i17 * f16);
        }
        return new int[]{i16, i17};
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 26) {
            getHolder().setFormat(22);
        }
        getHolder().addCallback(new d(this));
    }

    @Override // a74.b
    public Bitmap getBitmap() {
        return null;
    }

    public String getLogTag() {
        return getF164500d() + "_MMSurfaceViewRender";
    }

    /* renamed from: getScaleType, reason: from getter */
    public int getF164502f() {
        return this.f164502f;
    }

    @Override // a74.b
    /* renamed from: getSurface, reason: from getter */
    public Surface getF164507n() {
        return this.f164507n;
    }

    public final h getSurfaceViewSwitchHelper() {
        return this.surfaceViewSwitchHelper;
    }

    public final int getVideoDegree() {
        return this.videoDegree;
    }

    @Override // a74.b
    /* renamed from: getVideoHeight, reason: from getter */
    public int getF164506m() {
        return this.f164506m;
    }

    @Override // a74.b
    /* renamed from: getVideoWidth, reason: from getter */
    public int getF164505i() {
        return this.f164505i;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i16, int i17) {
        int[] iArrB;
        int i18;
        int i19;
        int i26;
        int i27;
        super.onMeasure(i16, i17);
        if (this.f164505i == 0 || this.f164506m == 0) {
            setMeasuredDimension(1, 1);
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        float f16 = (this.f164505i * 1.0f) / this.f164506m;
        float f17 = defaultSize;
        float f18 = defaultSize2;
        float f19 = (1.0f * f17) / f18;
        int f164502f = getF164502f();
        if (f164502f == 0) {
            iArrB = b(f16, f19, defaultSize, defaultSize2);
        } else if (f164502f == 1) {
            if (f16 > f19) {
                i19 = (int) (f17 / f16);
                i18 = defaultSize;
            } else {
                i18 = (int) (f18 * f16);
                i19 = defaultSize2;
            }
            iArrB = new int[]{i18, i19};
        } else if (f164502f != 3) {
            if (f16 > f19) {
                i27 = (int) (f17 / f16);
                i26 = defaultSize;
            } else {
                i26 = (int) (f18 * f16);
                i27 = defaultSize2;
            }
            iArrB = new int[]{i26, i27};
        } else if (this.f164503g.isEmpty()) {
            iArrB = b(f16, f19, defaultSize, defaultSize2);
        } else {
            Rect rect = this.f164503g;
            if (this.f164505i == 0 || this.f164506m == 0 || rect.isEmpty()) {
                iArrB = b(f16, f19, defaultSize, defaultSize2);
            } else {
                m2.j(getLogTag(), "cropVideo, video size[" + this.f164505i + ' ' + this.f164506m + "] container:[" + defaultSize + ", " + defaultSize2 + "]  result=" + getMeasuredWidth() + ',' + getMeasuredHeight(), null);
                iArrB = b(f16, f19, defaultSize, defaultSize2);
            }
        }
        post(new c(this, iArrB));
        setMeasuredDimension(iArrB[0], iArrB[1]);
        m2.j(getLogTag(), "handleOnMeasure, type:" + getF164502f() + " video size[" + this.f164505i + ' ' + this.f164506m + "] container:[" + defaultSize + ", " + defaultSize2 + "]  result=" + iArrB[0] + ',' + iArrB[1], null);
    }

    @Override // a74.b
    public void reset() {
    }

    @Override // a74.b
    public void setCropRect(Rect cropRect) {
        o.g(cropRect, "cropRect");
        m2.j(getLogTag(), "setCropRect, cropRect:" + cropRect, null);
        this.f164503g = cropRect;
    }

    @Override // a74.b
    public void setOpaqueInfo(boolean z16) {
    }

    @Override // a74.b
    public void setScaleType(int i16) {
        m2.j(getLogTag(), "setScaleType type:" + i16, null);
        this.f164502f = i16;
    }

    @Override // a74.b
    public void setSurfaceListener(a listener) {
        o.g(listener, "listener");
        this.f164501e = listener;
    }

    public final void setSurfaceViewSwitchHelper(h hVar) {
        this.surfaceViewSwitchHelper = hVar;
    }

    @Override // a74.b
    public void setTagPrefix(String tag) {
        o.g(tag, "tag");
        this.f164500d = tag;
    }

    public final void setVideoDegree(int i16) {
        this.videoDegree = i16;
        m2.j(getLogTag(), "setVideoDegree, videoDegree:" + this.videoDegree, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSurfaceViewRender(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f164500d = "PREFIX";
        this.f164503g = new Rect();
        c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMSurfaceViewRender(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164500d = "PREFIX";
        this.f164503g = new Rect();
        c();
    }
}
