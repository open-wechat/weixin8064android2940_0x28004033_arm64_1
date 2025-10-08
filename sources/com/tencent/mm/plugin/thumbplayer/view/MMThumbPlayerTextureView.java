package com.tencent.mm.plugin.thumbplayer.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.m2;
import d74.b;
import d74.s;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B%\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0015\u0010\u0018J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTextureView;", "Ld74/b;", "Landroid/graphics/Rect;", "cropRect", "Loh5/f0;", "setCropRect", "", "scaleType", "setScaleType", "getScaleType", "", "isOpaque", "setOpaqueInfo", "Landroid/view/TextureView$SurfaceTextureListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setTextureListenerCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MMThumbPlayerTextureView extends MMTextureView implements b {

    /* renamed from: h, reason: collision with root package name */
    public int f164561h;

    /* renamed from: i, reason: collision with root package name */
    public int f164562i;

    /* renamed from: m, reason: collision with root package name */
    public int f164563m;

    /* renamed from: n, reason: collision with root package name */
    public float f164564n;

    /* renamed from: o, reason: collision with root package name */
    public float f164565o;

    /* renamed from: p, reason: collision with root package name */
    public Rect f164566p;

    /* renamed from: q, reason: collision with root package name */
    public TextureView.SurfaceTextureListener f164567q;

    /* renamed from: r, reason: collision with root package name */
    public final s f164568r;

    public MMThumbPlayerTextureView(Context context) {
        super(context);
        this.f164566p = new Rect();
        this.f164568r = new s(this);
        l();
    }

    @Override // d74.b
    /* renamed from: getScaleType, reason: from getter */
    public int getF164561h() {
        return this.f164561h;
    }

    public final void k(int i16, int i17) {
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "centerCrop, container:[" + i16 + ", " + i17 + ']', null);
        float f16 = (float) i16;
        float f17 = f16 / ((float) this.f164562i);
        float f18 = (float) i17;
        float f19 = f18 / ((float) this.f164563m);
        float fMax = Math.max(f17, f19);
        float f26 = fMax / f17;
        float f27 = fMax / f19;
        Matrix matrix = new Matrix();
        matrix.setScale(f26, f27, f16 / 2.0f, f18 / 2.0f);
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "centerCrop matrix:" + matrix, null);
        setTransform(matrix);
    }

    public final void l() {
        setOpaque(false);
        setAlpha(0.0f);
        setScaleX(1.0001f);
        setScaleY(1.0001f);
        setSurfaceTextureListener(this.f164568r);
    }

    public void m(int i16, int i17) {
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "setVideoWidthAndHeight videoWidth:" + this.f164562i + ", videoHeight:" + this.f164563m + ", width:" + i16 + ", height:" + i17 + " scaleType:" + this.f164561h, null);
        if (this.f164562i == i16 && this.f164563m == i17) {
            this.f164562i = i16;
            this.f164563m = i17;
        } else {
            this.f164562i = i16;
            this.f164563m = i17;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f164562i == 0 || this.f164563m == 0) {
            setMeasuredDimension(1, 1);
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        int i18 = this.f164562i;
        int i19 = this.f164563m;
        float f16 = defaultSize;
        float f17 = defaultSize2;
        int i26 = this.f164561h;
        if (i26 == 0) {
            k(defaultSize, defaultSize2);
        } else if (i26 == 1) {
            float f18 = f16 / i18;
            float f19 = f17 / i19;
            float fMin = Math.min(f18, f19);
            float f26 = fMin / f18;
            float f27 = fMin / f19;
            Matrix matrix = new Matrix();
            matrix.setScale(f26, f27, f16 / 2.0f, f17 / 2.0f);
            m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "centerFit, container:[" + defaultSize + ", " + defaultSize2 + "] matrix:" + matrix, null);
            setTransform(matrix);
        } else if (i26 != 3) {
            setTransform(new Matrix());
        } else if (this.f164566p.isEmpty()) {
            k(defaultSize, defaultSize2);
        } else {
            Rect rect = this.f164566p;
            if (!(this.f164564n == 0.0f)) {
                if (!(this.f164565o == 0.0f) && !rect.isEmpty()) {
                    float f28 = f16 / this.f164564n;
                    float f29 = f17 / this.f164565o;
                    float fMax = Math.max(f28, f29);
                    float fCenterX = ((this.f164564n / 2.0f) - rect.centerX()) * (f16 / rect.width());
                    float fCenterY = ((this.f164565o / 2.0f) - rect.centerY()) * (f17 / rect.height());
                    Matrix matrix2 = new Matrix();
                    matrix2.setScale(fMax / f28, fMax / f29, f16 / 2.0f, f17 / 2.0f);
                    matrix2.postTranslate(fCenterX, fCenterY);
                    m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "cropRect(), containerWidth:" + defaultSize + " containerHeight:" + defaultSize2 + ' ' + matrix2, null);
                    setTransform(matrix2);
                }
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "onMeasure#handleOnMeasureLikeMM video size[" + this.f164562i + ' ' + this.f164563m + "] spec[" + View.getDefaultSize(1, i16) + ", " + View.getDefaultSize(1, i17) + "] result=" + defaultSize + ',' + defaultSize2, null);
    }

    @Override // d74.b
    public void setCropRect(Rect cropRect) {
        o.g(cropRect, "cropRect");
        this.f164566p = cropRect;
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "setCropRect, cropRect:" + cropRect, null);
    }

    @Override // d74.b
    public void setOpaqueInfo(boolean z16) {
        if (z16) {
            setOpaque(true);
            setAlpha(1.0f);
        } else {
            setOpaque(false);
            setAlpha(0.0f);
        }
    }

    @Override // d74.b
    public void setScaleType(int i16) {
        m2.j("MicroMsg.TP.MMThumbPlayerTextureView", "setScaleType, scaleType:" + i16, null);
        this.f164561h = i16;
    }

    @Override // d74.b
    public void setTextureListenerCallback(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.f164567q = surfaceTextureListener;
    }

    public MMThumbPlayerTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f164566p = new Rect();
        this.f164568r = new s(this);
        l();
    }

    public MMThumbPlayerTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f164566p = new Rect();
        this.f164568r = new s(this);
        l();
    }
}
