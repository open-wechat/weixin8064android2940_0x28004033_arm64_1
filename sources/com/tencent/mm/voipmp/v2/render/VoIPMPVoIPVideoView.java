package com.tencent.mm.voipmp.v2.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Size;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import k95.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\b'\u0010(J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R(\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013R\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010!\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/voipmp/v2/render/VoIPMPVoIPVideoView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lk95/h;", "", "ori", "Loh5/f0;", "setScreenOri", "Landroid/graphics/SurfaceTexture;", "<set-?>", "d", "Landroid/graphics/SurfaceTexture;", "getRenderSurface", "()Landroid/graphics/SurfaceTexture;", "renderSurface", "Landroid/util/Size;", "e", "Landroid/util/Size;", "getSize", "()Landroid/util/Size;", "size", "", "f", "Z", "getNeedRecreate", "()Z", "setNeedRecreate", "(Z)V", "needRecreate", "getRenderSize", "renderSize", "", "getRenderTarget", "()Ljava/lang/Object;", "renderTarget", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-voipmp_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class VoIPMPVoIPVideoView extends TextureView implements TextureView.SurfaceTextureListener, h {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public SurfaceTexture renderSurface;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Size size;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean needRecreate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoIPMPVoIPVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.size = new Size(0, 0);
        setSurfaceTextureListener(this);
    }

    @Override // k95.h
    public boolean getNeedRecreate() {
        return this.needRecreate;
    }

    public /* bridge */ /* synthetic */ long getRenderPts() {
        return -1L;
    }

    @Override // k95.h
    /* renamed from: getRenderSize, reason: from getter */
    public Size getSize() {
        return this.size;
    }

    public final SurfaceTexture getRenderSurface() {
        return this.renderSurface;
    }

    @Override // k95.h
    public Object getRenderTarget() {
        return this.renderSurface;
    }

    public final Size getSize() {
        return this.size;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j("MicroMsg.ILinkVoIPVideoView", "onSurfaceTextureAvailable() called with: surface = " + surface + ", width = " + i16 + ", height = " + i17, null);
        this.size = new Size(i16, i17);
        this.renderSurface = surface;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        this.renderSurface = null;
        surface.release();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j("MicroMsg.ILinkVoIPVideoView", "onSurfaceTextureSizeChanged() called with: surface = " + surface + ", width = " + i16 + ", height = " + i17, null);
        this.size = new Size(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
    }

    @Override // k95.h
    public void setNeedRecreate(boolean z16) {
        this.needRecreate = z16;
    }

    public void setScreenOri(int i16) {
    }
}
