package com.tencent.mm.plugin.thumbplayer.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.effect.EffectRenderView;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.tav.decoder.logger.Logger;
import d74.n;
import di5.l;
import di5.q;
import kc0.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lc0.a0;
import lc0.r;
import o65.e;
import o65.x;
import r64.a;
import wm4.d5;
import wm4.f2;
import wm4.g2;
import y64.b;
import y64.v;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u00a2\u0006\u0004\b9\u0010:B#\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\u0006\u0010;\u001a\u00020\r\u00a2\u0006\u0004\b9\u0010<J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\n\u001a\u0004\u0018\u00010\tR>\u0010\u0014\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R>\u0010\u0018\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R2\u0010 \u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u00104\u001a\u0002018F\u00a2\u0006\u0006\u001a\u0004\b2\u00103\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/MMTPEffectVideoLayout;", "Landroid/widget/FrameLayout;", "Lo65/e;", "Lr64/a;", "mediaInfo", "Loh5/f0;", "setMediaInfo", "Lcom/tencent/mm/xeffect/effect/EffectManager;", "getEffectManager", "Landroid/graphics/Bitmap;", "getBitmap", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "", "e", "Ldi5/q;", "getOnFrameAvailable", "()Ldi5/q;", "setOnFrameAvailable", "(Ldi5/q;)V", "onFrameAvailable", "f", "getOnFirstFrameAvailable", "setOnFirstFrameAvailable", "onFirstFrameAvailable", "Lkotlin/Function1;", "h", "Ldi5/l;", "getOnSurfaceDestroyListener", "()Ldi5/l;", "setOnSurfaceDestroyListener", "(Ldi5/l;)V", "onSurfaceDestroyListener", "Ly64/b;", "i", "Ly64/b;", "getPlayer", "()Ly64/b;", "setPlayer", "(Ly64/b;)V", "player", "Landroid/view/Surface;", "n", "Landroid/view/Surface;", "getPlayerSurface", "()Landroid/view/Surface;", "setPlayerSurface", "(Landroid/view/Surface;)V", "playerSurface", "Lo65/x;", "getEffectRenderReport", "()Lo65/x;", "effectRenderReport", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "thumbplayer-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class MMTPEffectVideoLayout extends FrameLayout implements e {

    /* renamed from: d */
    public final String f164537d;

    /* renamed from: e, reason: from kotlin metadata */
    public q onFrameAvailable;

    /* renamed from: f, reason: from kotlin metadata */
    public q onFirstFrameAvailable;

    /* renamed from: g */
    public boolean f164540g;

    /* renamed from: h, reason: from kotlin metadata */
    public l onSurfaceDestroyListener;

    /* renamed from: i, reason: from kotlin metadata */
    public b player;

    /* renamed from: m */
    public final EffectRenderView f164543m;

    /* renamed from: n, reason: from kotlin metadata */
    public Surface playerSurface;

    /* renamed from: o */
    public int f164545o;

    /* renamed from: p */
    public int f164546p;

    static {
        ((k) ((r) n0.c(r.class))).getClass();
        Logger.setLogProxy(new f2());
        Logger.setLevel(2);
        r65.b.f342889a = new g2();
        ((k) ((a0) n0.c(a0.class))).getClass();
        d5.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPEffectVideoLayout(Context context, boolean z16) {
        super(context);
        o.g(context, "context");
        this.f164537d = "MicroMsg.MMTPEffectVideoLayout@" + hashCode();
        this.f164540g = true;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f164543m = new EffectRenderView(context2);
        d(z16);
    }

    @Override // o65.e
    public void a(SurfaceTexture surfaceTexture) {
        StringBuilder sb6 = new StringBuilder("onSurfaceTextureDestroyed, surface:");
        sb6.append(surfaceTexture != null ? surfaceTexture.hashCode() : 0);
        m2.j(this.f164537d, sb6.toString(), null);
        Surface surface = this.playerSurface;
        if (surface != null) {
            surface.release();
        }
        b bVar = this.player;
        if (bVar != null) {
            b.f(bVar, null, false, 2, null);
        }
        l lVar = this.onSurfaceDestroyListener;
        if (lVar != null) {
            lVar.invoke(surfaceTexture);
        }
        this.f164540g = true;
    }

    @Override // o65.e
    public void b(SurfaceTexture surfaceTexture, int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("onSurfaceAvailable, surface:");
        boolean z16 = false;
        sb6.append(surfaceTexture != null ? surfaceTexture.hashCode() : 0);
        sb6.append(", width:");
        sb6.append(i16);
        sb6.append(", height:");
        sb6.append(i17);
        sb6.append(", layout size:[");
        sb6.append(getWidth());
        sb6.append(',');
        sb6.append(getHeight());
        sb6.append(']');
        m2.j(this.f164537d, sb6.toString(), null);
        Surface surface = new Surface(surfaceTexture);
        this.playerSurface = surface;
        this.f164545o = i16;
        this.f164546p = i17;
        b bVar = this.player;
        if (bVar != null) {
            if (bVar != null && ((v) bVar).s()) {
                z16 = true;
            }
            ((v) bVar).J(surface, z16);
        }
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x000d  */
    @Override // o65.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.graphics.SurfaceTexture r5) {
        /*
            r4 = this;
            android.view.Surface r0 = r4.playerSurface
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isValid()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 != 0) goto L11
            return
        L11:
            com.tencent.mm.videocomposition.effect.EffectRenderView r0 = r4.f164543m
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r2)
            boolean r0 = r4.f164540g
            if (r0 == 0) goto L34
            di5.q r0 = r4.onFirstFrameAvailable
            if (r0 == 0) goto L2f
            int r2 = r4.f164545o
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r4.f164546p
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.invoke(r5, r2, r3)
        L2f:
            r0 = 0
            r4.onFirstFrameAvailable = r0
            r4.f164540g = r1
        L34:
            di5.q r0 = r4.onFrameAvailable
            if (r0 == 0) goto L47
            int r1 = r4.f164545o
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r4.f164546p
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r5, r1, r2)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout.c(android.graphics.SurfaceTexture):void");
    }

    public final void d(boolean z16) {
        if (z16) {
            oa0.q qVar = (oa0.q) n0.c(oa0.q.class);
            Context context = getContext();
            o.f(context, "getContext(...)");
            ((na0.q) qVar).getClass();
            this.player = new v(context);
            e();
        }
        EffectRenderView effectRenderView = this.f164543m;
        effectRenderView.setAlpha(1.0f);
        effectRenderView.setSurfaceCallback(this);
        addView(effectRenderView, new FrameLayout.LayoutParams(-1, -1));
        StringBuilder sb6 = new StringBuilder("init ");
        b bVar = this.player;
        sb6.append(bVar != null ? ((v) bVar).w() : null);
        sb6.append(", layout size:[");
        sb6.append(getWidth());
        sb6.append(',');
        sb6.append(getHeight());
        sb6.append(']');
        m2.j(this.f164537d, sb6.toString(), null);
    }

    public final void e() {
        b bVar = this.player;
        if (bVar == null) {
            return;
        }
        ((v) bVar).F(new n(this));
    }

    public final void f() {
        StringBuilder sb6 = new StringBuilder("recreatePlayer, this.player:");
        b bVar = this.player;
        sb6.append(bVar != null ? bVar.hashCode() : 0);
        sb6.append(", mediaInfo:");
        b bVar2 = this.player;
        sb6.append(bVar2 != null ? ((v) bVar2).f432461d : null);
        String string = sb6.toString();
        String str = this.f164537d;
        m2.j(str, string, null);
        b bVar3 = this.player;
        if (bVar3 != null) {
            b.i(bVar3, null, 1, null);
        }
        b bVar4 = this.player;
        if (bVar4 != null) {
            ((v) bVar4).R();
        }
        b bVar5 = this.player;
        if (bVar5 != null) {
            ((v) bVar5).P();
        }
        b bVar6 = this.player;
        if (bVar6 != null) {
            bVar6.recycle();
        }
        this.player = null;
        oa0.q qVar = (oa0.q) n0.c(oa0.q.class);
        Context context = getContext();
        o.f(context, "getContext(...)");
        ((na0.q) qVar).getClass();
        this.player = new v(context);
        e();
        StringBuilder sb7 = new StringBuilder("recreatePlayer finished, this.player:");
        b bVar7 = this.player;
        sb7.append(bVar7 != null ? bVar7.hashCode() : 0);
        sb7.append(", playerSurface:");
        sb7.append(this.playerSurface);
        m2.j(str, sb7.toString(), null);
    }

    public final void g() {
        this.f164543m.f199969e.f();
    }

    public final Bitmap getBitmap() {
        return this.f164543m.getBitmap();
    }

    public final EffectManager getEffectManager() {
        return this.f164543m.getEffectManager();
    }

    public final x getEffectRenderReport() {
        return this.f164543m.getReportData();
    }

    public final q getOnFirstFrameAvailable() {
        return this.onFirstFrameAvailable;
    }

    public final q getOnFrameAvailable() {
        return this.onFrameAvailable;
    }

    public final l getOnSurfaceDestroyListener() {
        return this.onSurfaceDestroyListener;
    }

    public final b getPlayer() {
        return this.player;
    }

    public final Surface getPlayerSurface() {
        return this.playerSurface;
    }

    public void setMediaInfo(a mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        b bVar = this.player;
        if (bVar != null) {
            ((v) bVar).B(mediaInfo);
        }
        m2.j(this.f164537d, "setMediaInfo:" + mediaInfo, null);
        Surface surface = this.playerSurface;
        if (surface != null) {
            surface.release();
        }
        this.playerSurface = null;
        e();
    }

    public final void setOnFirstFrameAvailable(q qVar) {
        this.onFirstFrameAvailable = qVar;
    }

    public final void setOnFrameAvailable(q qVar) {
        this.onFrameAvailable = qVar;
    }

    public final void setOnSurfaceDestroyListener(l lVar) {
        this.onSurfaceDestroyListener = lVar;
    }

    public final void setPlayer(b bVar) {
        this.player = bVar;
    }

    public final void setPlayerSurface(Surface surface) {
        this.playerSurface = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPEffectVideoLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f164537d = "MicroMsg.MMTPEffectVideoLayout@" + hashCode();
        this.f164540g = true;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f164543m = new EffectRenderView(context2);
        d(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPEffectVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f164537d = "MicroMsg.MMTPEffectVideoLayout@" + hashCode();
        this.f164540g = true;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f164543m = new EffectRenderView(context2);
        d(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPEffectVideoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164537d = "MicroMsg.MMTPEffectVideoLayout@" + hashCode();
        this.f164540g = true;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f164543m = new EffectRenderView(context2);
        d(true);
    }
}
