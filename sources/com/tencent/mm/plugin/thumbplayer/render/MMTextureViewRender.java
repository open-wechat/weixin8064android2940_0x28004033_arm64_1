package com.tencent.mm.plugin.thumbplayer.render;

import a74.a;
import a74.b;
import a74.i;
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
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010.\u001a\u00020\r\u00a2\u0006\u0004\b,\u0010/J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\"\u0010\u001c\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010'\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/render/MMTextureViewRender;", "Landroid/view/TextureView;", "La74/b;", "", "getTagPrefix", "Landroid/view/Surface;", "getSurface", "tag", "Loh5/f0;", "setTagPrefix", "La74/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSurfaceListener", "", "type", "setScaleType", "getScaleType", "Landroid/graphics/Rect;", "cropRect", "setCropRect", "", "isOpaque", "setOpaqueInfo", "getVideoWidth", "getVideoHeight", "getLogTag", "h", "Z", "isPreloadMode", "()Z", "setPreloadMode", "(Z)V", "value", "i", "I", "getVideoDegree", "()I", "setVideoDegree", "(I)V", "videoDegree", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "thumbplayer-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MMTextureViewRender extends TextureView implements b {

    /* renamed from: d, reason: collision with root package name */
    public String f164509d;

    /* renamed from: e, reason: collision with root package name */
    public a f164510e;

    /* renamed from: f, reason: collision with root package name */
    public int f164511f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f164512g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isPreloadMode;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int videoDegree;

    /* renamed from: m, reason: collision with root package name */
    public int f164515m;

    /* renamed from: n, reason: collision with root package name */
    public int f164516n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTextureViewRender(Context context) {
        super(context);
        o.g(context, "context");
        this.f164509d = "PREFIX";
        this.f164512g = new Rect();
        setSurfaceTextureListener(new i(this));
    }

    /* renamed from: getTagPrefix, reason: from getter */
    private final String getF164509d() {
        return this.f164509d;
    }

    @Override // a74.b
    public void a(int i16, int i17) {
        if (this.f164515m == i16 && this.f164516n == i17) {
            this.f164515m = i16;
            this.f164516n = i17;
        } else {
            this.f164515m = i16;
            this.f164516n = i17;
            requestLayout();
        }
    }

    public final void b(int i16, int i17) {
        m2.j(getLogTag(), "centerCrop, container:[" + i16 + ", " + i17 + ']', null);
        float f16 = ((float) i16) / ((float) this.f164515m);
        float f17 = ((float) i17) / ((float) this.f164516n);
        float fMax = Math.max(f16, f17);
        float f18 = fMax / f16;
        float f19 = fMax / f17;
        Matrix matrix = new Matrix();
        matrix.setScale(f18, f19, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        m2.j(getLogTag(), "centerCrop sx:" + f18 + " sy:" + f19 + " px:" + (getMeasuredWidth() / 2.0f) + " py:" + (getMeasuredHeight() / 2.0f) + " matrix:" + matrix, null);
        setTransform(matrix);
    }

    public String getLogTag() {
        return getF164509d() + "_MMTextureViewRender";
    }

    /* renamed from: getScaleType, reason: from getter */
    public int getF164511f() {
        return this.f164511f;
    }

    @Override // a74.b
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

    @Override // a74.b
    /* renamed from: getVideoHeight, reason: from getter */
    public int getF164516n() {
        return this.f164516n;
    }

    @Override // a74.b
    /* renamed from: getVideoWidth, reason: from getter */
    public int getF164515m() {
        return this.f164515m;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0177  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender.onMeasure(int, int):void");
    }

    @Override // a74.b
    public void reset() {
        m2.j(getLogTag(), "reset cropRect=" + this.f164512g, null);
        this.f164512g = new Rect();
    }

    @Override // a74.b
    public void setCropRect(Rect cropRect) {
        o.g(cropRect, "cropRect");
        m2.j(getLogTag(), "setCropRect, cropRect:" + cropRect, null);
        this.f164512g = cropRect;
    }

    @Override // a74.b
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

    public final void setPreloadMode(boolean z16) {
        this.isPreloadMode = z16;
    }

    @Override // a74.b
    public void setScaleType(int i16) {
        m2.j(getLogTag(), "setScaleType type:" + i16, null);
        this.f164511f = i16;
    }

    @Override // a74.b
    public void setSurfaceListener(a listener) {
        o.g(listener, "listener");
        this.f164510e = listener;
    }

    @Override // a74.b
    public void setTagPrefix(String tag) {
        o.g(tag, "tag");
        this.f164509d = tag;
    }

    public final void setVideoDegree(int i16) {
        this.videoDegree = i16;
        m2.j(getLogTag(), "setVideoDegree, videoDegree:" + this.videoDegree, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTextureViewRender(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f164509d = "PREFIX";
        this.f164512g = new Rect();
        setSurfaceTextureListener(new i(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTextureViewRender(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164509d = "PREFIX";
        this.f164512g = new Rect();
        setSurfaceTextureListener(new i(this));
    }
}
