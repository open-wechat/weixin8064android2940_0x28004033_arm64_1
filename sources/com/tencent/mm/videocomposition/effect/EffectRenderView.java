package com.tencent.mm.videocomposition.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.xeffect.effect.EffectManager;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o65.e;
import o65.p;
import o65.x;
import r65.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B!\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u0018\u0010\u001cJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u0011\u0010\f\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR(\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/videocomposition/effect/EffectRenderView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/graphics/Bitmap;", "bitmap", "Loh5/f0;", "setInputBitmap", "Lcom/tencent/mm/xeffect/effect/EffectManager;", "getEffectManager", "Lo65/x;", "getReportData", "()Lo65/x;", "reportData", "Lo65/e;", "value", "getSurfaceCallback", "()Lo65/e;", "setSurfaceCallback", "(Lo65/e;)V", "surfaceCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "composer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EffectRenderView extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final String f199968d;

    /* renamed from: e, reason: collision with root package name */
    public p f199969e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectRenderView(Context context) {
        super(context);
        o.g(context, "context");
        this.f199968d = "EffectRenderView@" + hashCode();
        this.f199969e = new p();
        setSurfaceTextureListener(this);
        getReportData().f316976a = 2;
    }

    public final void a(int i16, int i17, int i18) {
        b.c(this.f199968d, "setInputContentInfo, size:[" + i16 + ',' + i17 + "], rotate:" + i18, new Object[0]);
        this.f199969e.l(i16, i17, i18);
    }

    public final EffectManager getEffectManager() {
        return this.f199969e.f316957b;
    }

    public final x getReportData() {
        return this.f199969e.f316973r;
    }

    public final e getSurfaceCallback() {
        return this.f199969e.A;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        b.c(this.f199968d, "onSurfaceTextureAvailable, surface:" + surface.hashCode() + ", size:[" + i16 + ", " + i17 + ']', new Object[0]);
        p pVar = this.f199969e;
        pVar.getClass();
        pVar.f316962g = new Surface(surface);
        pVar.i(i16, i17);
        pVar.d();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        b.c(this.f199968d, "onSurfaceTextureDestroyed, surface:" + surface.hashCode(), new Object[0]);
        this.f199969e.b();
        p pVar = this.f199969e;
        EffectManager effectManager = pVar.f316957b;
        e eVar = pVar.A;
        p pVar2 = new p();
        this.f199969e = pVar2;
        pVar2.m(eVar);
        p pVar3 = this.f199969e;
        pVar3.getClass();
        o.g(effectManager, "<set-?>");
        pVar3.f316957b = effectManager;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        b.c(this.f199968d, "onSurfaceTextureSizeChanged, surface:" + surface.hashCode() + ", size:[" + i16 + ", " + i17 + ']', new Object[0]);
        this.f199969e.i(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
    }

    public final void setInputBitmap(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        b.c(this.f199968d, "setInputBitmap: " + bitmap + ", size:[" + bitmap.getWidth() + ',' + bitmap.getHeight() + ']', new Object[0]);
        this.f199969e.k(bitmap);
    }

    public final void setSurfaceCallback(e eVar) {
        this.f199969e.m(eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectRenderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f199968d = "EffectRenderView@" + hashCode();
        this.f199969e = new p();
        setSurfaceTextureListener(this);
        getReportData().f316976a = 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectRenderView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f199968d = "EffectRenderView@" + hashCode();
        this.f199969e = new p();
        setSurfaceTextureListener(this);
        getReportData().f316976a = 2;
    }
}
