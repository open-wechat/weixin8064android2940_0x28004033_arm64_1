package com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Size;
import android.view.TextureView;
import b83.d;
import b83.k;
import b83.m;
import b83.n;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r83.g;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u00108\u001a\u000207\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u00a2\u0006\u0004\b;\u0010<J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R(\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR.\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010\u0017\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR.\u00100\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\u0017\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u0014\u00102\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010\u0013R\u0016\u00106\u001a\u0004\u0018\u0001038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b4\u00105\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/multitalk/mt_render/mt_render_impl/render/VideoView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lb83/d;", "", "ori", "Loh5/f0;", "setScreenOri", "Landroid/graphics/SurfaceTexture;", "<set-?>", "d", "Landroid/graphics/SurfaceTexture;", "getRenderSurface", "()Landroid/graphics/SurfaceTexture;", "renderSurface", "Landroid/util/Size;", "e", "Landroid/util/Size;", "getSize", "()Landroid/util/Size;", "size", "Lkotlin/Function1;", "g", "Ldi5/l;", "getOnOriChange", "()Ldi5/l;", "setOnOriChange", "(Ldi5/l;)V", "onOriChange", "Lkotlin/Function0;", "h", "Ldi5/a;", "getOnFrame", "()Ldi5/a;", "setOnFrame", "(Ldi5/a;)V", "onFrame", "m", "getOnSurfaceTextureDestroyedCallback", "setOnSurfaceTextureDestroyedCallback", "onSurfaceTextureDestroyedCallback", "n", "getOnSurfaceTextureAvailable", "setOnSurfaceTextureAvailable", "onSurfaceTextureAvailable", "o", "getOnSurfaceTextureUpdate", "setOnSurfaceTextureUpdate", "onSurfaceTextureUpdate", "getRenderSize", "renderSize", "", "getRenderTarget", "()Ljava/lang/Object;", "renderTarget", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class VideoView extends TextureView implements TextureView.SurfaceTextureListener, d {

    /* renamed from: d, reason: from kotlin metadata */
    public SurfaceTexture renderSurface;

    /* renamed from: e, reason: from kotlin metadata */
    public Size size;

    /* renamed from: f */
    public int f141411f;

    /* renamed from: g, reason: from kotlin metadata */
    public l onOriChange;

    /* renamed from: h, reason: from kotlin metadata */
    public a onFrame;

    /* renamed from: i */
    public volatile boolean f141414i;

    /* renamed from: m, reason: from kotlin metadata */
    public l onSurfaceTextureDestroyedCallback;

    /* renamed from: n, reason: from kotlin metadata */
    public l onSurfaceTextureAvailable;

    /* renamed from: o, reason: from kotlin metadata */
    public l onSurfaceTextureUpdate;

    /* renamed from: p */
    public int f141418p;

    /* renamed from: q */
    public long f141419q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.size = new Size(0, 0);
        this.f141411f = -1;
        this.onOriChange = b83.l.f13063d;
        this.onFrame = k.f13062d;
        this.onSurfaceTextureDestroyedCallback = n.f13065d;
        this.onSurfaceTextureAvailable = m.f13064d;
        this.onSurfaceTextureUpdate = b83.o.f13066d;
        setSurfaceTextureListener(this);
    }

    @Override // b83.d
    public void a() {
        this.f141418p++;
        this.onFrame.invoke();
        if (System.currentTimeMillis() - this.f141419q >= 1000) {
            g gVar = g.f343355a;
            g.f343364j += this.f141418p;
            g.f343365k++;
            this.f141418p = 0;
            this.f141419q = System.currentTimeMillis();
        }
    }

    public final a getOnFrame() {
        return this.onFrame;
    }

    public final l getOnOriChange() {
        return this.onOriChange;
    }

    public final l getOnSurfaceTextureAvailable() {
        return this.onSurfaceTextureAvailable;
    }

    public final l getOnSurfaceTextureDestroyedCallback() {
        return this.onSurfaceTextureDestroyedCallback;
    }

    public final l getOnSurfaceTextureUpdate() {
        return this.onSurfaceTextureUpdate;
    }

    @Override // b83.d
    /* renamed from: getRenderSize, reason: from getter */
    public Size getSize() {
        return this.size;
    }

    public final SurfaceTexture getRenderSurface() {
        return this.renderSurface;
    }

    @Override // b83.d
    public Object getRenderTarget() {
        return this.renderSurface;
    }

    public final Size getSize() {
        return this.size;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j("MicroMsg.MTR.VideoView", "onSurfaceTextureAvailable() called with: surface = " + surface + ", width = " + i16 + ", height = " + i17, null);
        this.renderSurface = surface;
        this.f141414i = false;
        this.size = new Size(i16, i17);
        this.onSurfaceTextureAvailable.invoke(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        m2.j("MicroMsg.MTR.VideoView", "onSurfaceTextureDestroyed() called with: surface = " + surface, null);
        if (this.f141414i) {
            return false;
        }
        this.onSurfaceTextureDestroyedCallback.invoke(surface);
        this.f141414i = true;
        SurfaceTexture surfaceTexture = this.renderSurface;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.renderSurface = null;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j("MicroMsg.MTR.VideoView", "onSurfaceTextureSizeChanged() called with: surface = " + surface + ", width = " + i16 + ", height = " + i17, null);
        this.size = new Size(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
        this.onSurfaceTextureUpdate.invoke(surface);
    }

    public final void setOnFrame(a aVar) {
        o.g(aVar, "<set-?>");
        this.onFrame = aVar;
    }

    public final void setOnOriChange(l lVar) {
        o.g(lVar, "<set-?>");
        this.onOriChange = lVar;
    }

    public final void setOnSurfaceTextureAvailable(l lVar) {
        o.g(lVar, "<set-?>");
        this.onSurfaceTextureAvailable = lVar;
    }

    public final void setOnSurfaceTextureDestroyedCallback(l lVar) {
        o.g(lVar, "<set-?>");
        this.onSurfaceTextureDestroyedCallback = lVar;
    }

    public final void setOnSurfaceTextureUpdate(l lVar) {
        o.g(lVar, "<set-?>");
        this.onSurfaceTextureUpdate = lVar;
    }

    @Override // b83.d
    public void setScreenOri(int i16) {
        if (i16 != this.f141411f) {
            this.f141411f = i16;
            this.onOriChange.invoke(Integer.valueOf(i16));
        }
    }
}
