package com.tencent.mm.plugin.mmplayer.render;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import j63.p;
import j63.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n63.a;
import n63.b;
import n63.e;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B#\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010#\u001a\u00020\t\u00a2\u0006\u0004\b!\u0010$J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016R*\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/plugin/mmplayer/render/MMTextureViewRender;", "Landroid/view/TextureView;", "Ln63/b;", "Landroid/view/Surface;", "getSurface", "Ln63/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setSurfaceListener", "", "type", "setScaleType", "getScaleType", "Landroid/graphics/Rect;", "cropRect", "setCropRect", "", "isOpaque", "setOpaqueInfo", "", "getLogTag", "value", "h", "I", "getVideoDegree", "()I", "setVideoDegree", "(I)V", "videoDegree", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "thumbplayer-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MMTextureViewRender extends TextureView implements b {

    /* renamed from: d, reason: collision with root package name */
    public p f139994d;

    /* renamed from: e, reason: collision with root package name */
    public a f139995e;

    /* renamed from: f, reason: collision with root package name */
    public int f139996f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f139997g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int videoDegree;

    /* renamed from: i, reason: collision with root package name */
    public int f139999i;

    /* renamed from: m, reason: collision with root package name */
    public int f140000m;

    /* renamed from: n, reason: collision with root package name */
    public int f140001n;

    /* renamed from: o, reason: collision with root package name */
    public int f140002o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTextureViewRender(Context context) {
        super(context);
        o.g(context, "context");
        this.f139997g = new Rect();
        setSurfaceTextureListener(new e(this));
    }

    @Override // n63.b
    public void a(int i16, int i17) {
        m2.j(getLogTag(), "setVideoWidthAndHeight videoWidth:" + this.f139999i + ", videoHeight:" + this.f140000m + ", width:" + i16 + ", height:" + i17 + " scaleType:" + this.f139996f, null);
        if (this.f139999i == i16 && this.f140000m == i17) {
            this.f139999i = i16;
            this.f140000m = i17;
        } else {
            this.f139999i = i16;
            this.f140000m = i17;
            requestLayout();
        }
    }

    @Override // n63.b
    public void b(int i16, int i17) {
        m2.j(getLogTag(), "setOriginVideoWidthAndHeight videoWidth:" + this.f139999i + ", videoHeight:" + this.f140000m + ", width:" + i16 + ", height:" + i17 + " scaleType:" + this.f139996f, null);
        this.f140001n = i16;
        this.f140002o = i17;
    }

    public final void c(int i16, int i17) {
        float f16 = i16 / this.f139999i;
        float f17 = i17 / this.f140000m;
        float fMax = Math.max(f16, f17);
        float f18 = fMax / f16;
        float f19 = fMax / f17;
        Matrix matrix = new Matrix();
        matrix.setScale(f18, f19, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        m2.j(getLogTag(), "centerCrop container[" + i16 + ' ' + i17 + "] video[" + this.f139999i + ' ' + this.f140000m + "] matrix:" + matrix, null);
        setTransform(matrix);
    }

    @Override // n63.b
    public void d(p onePlayContext) {
        o.g(onePlayContext, "onePlayContext");
        m2.j(getLogTag(), "attach onePlayContext:" + onePlayContext, null);
        this.f139994d = onePlayContext;
    }

    public String getLogTag() {
        String strF;
        p pVar = this.f139994d;
        return (pVar == null || (strF = ((q) pVar).f("MMTextureViewRender")) == null) ? "MMTextureViewRender" : strF;
    }

    /* renamed from: getScaleType, reason: from getter */
    public int getF139996f() {
        return this.f139996f;
    }

    public Surface getSurface() {
        if (getSurfaceTexture() == null) {
            m2.s("MMTextureViewRender", "getSurface return for null", null);
            return null;
        }
        if (Build.VERSION.SDK_INT > 26) {
            SurfaceTexture surfaceTexture = getSurfaceTexture();
            o.d(surfaceTexture);
            if (surfaceTexture.isReleased()) {
                m2.s("MMTextureViewRender", "getSurface return for Released", null);
                return null;
            }
        }
        return new Surface(getSurfaceTexture());
    }

    public final int getVideoDegree() {
        return this.videoDegree;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x015d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender.onMeasure(int, int):void");
    }

    @Override // n63.b
    public void setCropRect(Rect cropRect) {
        o.g(cropRect, "cropRect");
        m2.j(getLogTag(), "setCropRect, cropRect:" + cropRect, null);
        this.f139997g = cropRect;
    }

    @Override // n63.b
    public void setOpaqueInfo(boolean z16) {
        float f16;
        if (z16) {
            setOpaque(true);
            f16 = 1.0f;
        } else {
            setOpaque(false);
            f16 = 0.0f;
        }
        setAlpha(f16);
    }

    @Override // n63.b
    public void setScaleType(int i16) {
        m2.j(getLogTag(), "setScaleType type:" + i16, null);
        this.f139996f = i16;
    }

    @Override // n63.b
    public void setSurfaceListener(a listener) {
        o.g(listener, "listener");
        this.f139995e = listener;
    }

    public final void setVideoDegree(int i16) {
        this.videoDegree = i16;
        m2.j(getLogTag(), "setVideoDegree, videoDegree:" + this.videoDegree, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTextureViewRender(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f139997g = new Rect();
        setSurfaceTextureListener(new e(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTextureViewRender(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f139997g = new Rect();
        setSurfaceTextureListener(new e(this));
    }
}
