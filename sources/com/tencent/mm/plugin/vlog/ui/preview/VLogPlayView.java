package com.tencent.mm.plugin.vlog.ui.preview;

import ac4.b;
import ac4.c;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.base.MMTextureView;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nb4.e;
import nb4.i;
import nb4.p;
import nb4.t;
import wd5.f;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0013\u0010\u0015J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0014\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/preview/VLogPlayView;", "Lcom/tencent/mm/ui/base/MMTextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/graphics/Rect;", "rect", "Loh5/f0;", "setCropRect", "", "mute", "setMute", "Lkotlin/Function0;", "prepareCallback", "setPrepareCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class VLogPlayView extends MMTextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: r */
    public static final /* synthetic */ int f165913r = 0;

    /* renamed from: h */
    public HandlerThread f165914h;

    /* renamed from: i */
    public q3 f165915i;

    /* renamed from: m */
    public i f165916m;

    /* renamed from: n */
    public t f165917n;

    /* renamed from: o */
    public a f165918o;

    /* renamed from: p */
    public boolean f165919p;

    /* renamed from: q */
    public Rect f165920q;

    public VLogPlayView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setSurfaceTextureListener(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.VLogPlayView", "surfaceAvailable, surfaceTexture:" + surfaceTexture + ", width:" + i16 + ", height:" + i17, null);
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = f.a("VLogPlayView_PreviewPlayer", -4);
        this.f165914h = handlerThreadA;
        handlerThreadA.start();
        HandlerThread handlerThread = this.f165914h;
        this.f165915i = new q3(handlerThread != null ? handlerThread.getLooper() : null);
        p pVar = new p(i16, i17);
        this.f165917n = pVar;
        pVar.a(new Surface(surfaceTexture));
        i iVar = new i(i16, i17, true, true);
        this.f165916m = iVar;
        t tVar = this.f165917n;
        o.d(tVar);
        iVar.d(tVar);
        i iVar2 = this.f165916m;
        if (iVar2 != null) {
            iVar2.c(30, 30);
        }
        i iVar3 = this.f165916m;
        if (iVar3 != null) {
            iVar3.f309683h = new b(this);
            iVar3.f309684i = new c(this);
            Rect rect = this.f165920q;
            if (rect != null) {
                iVar3.b(rect);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        m2.j("MicroMsg.VLogPlayView", "surfaceDestroy", null);
        surface.release();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.VLogPlayView", "surfaceSizeChanged, surfaceTexture:" + surfaceTexture + ", width:" + i16 + ", height:" + i17, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
    }

    public final void setCropRect(Rect rect) {
        i iVar = this.f165916m;
        if (iVar == null) {
            this.f165920q = rect;
        } else if (iVar != null) {
            iVar.b(rect);
        }
    }

    public final void setMute(boolean z16) {
        t tVar;
        i iVar = this.f165916m;
        if (iVar == null || (tVar = iVar.f309682g) == null) {
            return;
        }
        tVar.b(new e(iVar, z16));
    }

    public final void setPrepareCallback(a prepareCallback) {
        o.g(prepareCallback, "prepareCallback");
        this.f165918o = prepareCallback;
    }

    public VLogPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setSurfaceTextureListener(this);
    }
}
