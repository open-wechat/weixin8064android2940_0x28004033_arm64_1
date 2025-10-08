package com.tencent.mm.plugin.thumbplayer.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Surface;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import d74.p;
import d74.q;
import d74.r;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import q64.c;
import r64.a;
import u64.b0;
import u64.h0;
import u64.w;
import y64.b;
import y64.d;
import y64.v;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u00014B\u001b\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u00a2\u0006\u0004\b/\u00100B#\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u0006\u00102\u001a\u000201\u00a2\u0006\u0004\b/\u00103J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016R$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R2\u0010*\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u00a8\u00065"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/MMTPVideoLayout;", "Landroid/widget/FrameLayout;", "Ly64/d;", "Lr64/a;", "mediaInfo", "Loh5/f0;", "setMediaInfo", "", "enable", "setEnableEffect", "Ly64/b;", "e", "Ly64/b;", "getPlayer", "()Ly64/b;", "setPlayer", "(Ly64/b;)V", "player", "Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "f", "Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "getTextureView", "()Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "setTextureView", "(Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;)V", "textureView", "Lu64/b;", "g", "Lu64/b;", "getEffector", "()Lu64/b;", "setEffector", "(Lu64/b;)V", "effector", "Lkotlin/Function1;", "Landroid/graphics/SurfaceTexture;", "o", "Ldi5/l;", "getOnFrameAvailable", "()Ldi5/l;", "setOnFrameAvailable", "(Ldi5/l;)V", "onFrameAvailable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "d74/o", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MMTPVideoLayout extends FrameLayout implements d {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f164547p = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f164548d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public b player;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public MMThumbPlayerTextureView textureView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public u64.b effector;

    /* renamed from: h, reason: collision with root package name */
    public SurfaceTexture f164552h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f164553i;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceTexture f164554m;

    /* renamed from: n, reason: collision with root package name */
    public Surface f164555n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public l onFrameAvailable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPVideoLayout(Context context, boolean z16) {
        super(context);
        o.g(context, "context");
        this.f164548d = "MicroMsg.TP.MMTPVideoLayout@" + hashCode();
        this.effector = new h0();
        this.f164553i = true;
        a(z16);
    }

    public final void a(boolean z16) {
        if (z16) {
            Context context = getContext();
            o.f(context, "getContext(...)");
            v vVar = new v(context);
            h0 h0Var = (h0) getEffector();
            h0Var.getClass();
            vVar.F(new w(h0Var));
            setPlayer(vVar);
        }
        setTextureView(new MMThumbPlayerTextureView(getContext()));
        getTextureView().setAlpha(1.0f);
        if (this.f164553i) {
            b();
        }
    }

    public final void b() {
        ((h0) getEffector()).d(new p(this));
        u64.b effector = getEffector();
        q qVar = new q(this);
        h0 h0Var = (h0) effector;
        h0Var.getClass();
        h0Var.D = qVar;
    }

    public void c() {
        int i16;
        int i17;
        a aVar;
        a aVar2;
        if (getTextureView().getParent() != null) {
            removeView(getTextureView());
        }
        getTextureView().setTextureListenerCallback(new d74.o(this));
        if (this.f164553i) {
            getTextureView().setScaleType(2);
            i17 = -1;
            i16 = -1;
        } else {
            c cVar = c.f333499a;
            Context context = getContext();
            o.f(context, "getContext(...)");
            b player = getPlayer();
            int i18 = (player == null || (aVar2 = ((v) player).f432461d) == null) ? 0 : aVar2.f342886v;
            b player2 = getPlayer();
            Bundle bundleA = cVar.a(context, i18, (player2 == null || (aVar = ((v) player2).f432461d) == null) ? 0 : aVar.f342887w);
            int i19 = bundleA.getInt("width", 0);
            int i26 = bundleA.getInt("height", 0);
            getTextureView().m(i19, i26);
            i16 = i26;
            i17 = i19;
        }
        addView(getTextureView(), new FrameLayout.LayoutParams(i17, i16));
        StringBuilder sb6 = new StringBuilder("initTextureView() ");
        b player3 = getPlayer();
        sb6.append(player3 != null ? ((v) player3).w() : null);
        sb6.append(", layout size:[");
        sb6.append(getWidth());
        sb6.append(',');
        sb6.append(getHeight());
        sb6.append(']');
        m2.j(this.f164548d, sb6.toString(), null);
    }

    public void d() {
        StringBuilder sb6 = new StringBuilder("recreatePlayer, this.player:");
        b player = getPlayer();
        sb6.append(player != null ? player.hashCode() : 0);
        sb6.append(", mediaInfo:");
        b player2 = getPlayer();
        sb6.append(player2 != null ? ((v) player2).f432461d : null);
        String string = sb6.toString();
        String str = this.f164548d;
        m2.j(str, string, null);
        b player3 = getPlayer();
        if (player3 != null) {
            ((v) player3).R();
        }
        b player4 = getPlayer();
        if (player4 != null) {
            b.i(player4, null, 1, null);
        }
        b player5 = getPlayer();
        if (player5 != null) {
            ((v) player5).P();
        }
        b player6 = getPlayer();
        if (player6 != null) {
            player6.recycle();
        }
        setPlayer(null);
        Surface surface = this.f164555n;
        if (surface != null) {
            surface.release();
        }
        this.f164555n = null;
        this.f164554m = null;
        Context context = getContext();
        o.f(context, "getContext(...)");
        v vVar = new v(context);
        h0 h0Var = (h0) getEffector();
        h0Var.getClass();
        vVar.F(new w(h0Var));
        setPlayer(vVar);
        StringBuilder sb7 = new StringBuilder("recreatePlayer finished, this.player:");
        b player7 = getPlayer();
        sb7.append(player7 != null ? player7.hashCode() : 0);
        sb7.append(", playerSurface:");
        sb7.append(this.f164555n);
        m2.j(str, sb7.toString(), null);
    }

    @Override // y64.d
    public u64.b getEffector() {
        return this.effector;
    }

    public l getOnFrameAvailable() {
        return this.onFrameAvailable;
    }

    @Override // y64.d
    public b getPlayer() {
        return this.player;
    }

    public final MMThumbPlayerTextureView getTextureView() {
        MMThumbPlayerTextureView mMThumbPlayerTextureView = this.textureView;
        if (mMThumbPlayerTextureView != null) {
            return mMThumbPlayerTextureView;
        }
        o.o("textureView");
        throw null;
    }

    public void setEffector(u64.b bVar) {
        o.g(bVar, "<set-?>");
        this.effector = bVar;
    }

    public void setEnableEffect(boolean z16) {
        m2.j(this.f164548d, "setEnableEffect:" + z16 + ", surfaceTexture:" + this.f164552h, null);
        if (this.f164553i != z16) {
            this.f164553i = z16;
            if (z16) {
                getTextureView().setScaleType(2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                if (getTextureView().getParent() == null) {
                    addView(getTextureView(), layoutParams);
                } else {
                    getTextureView().setLayoutParams(layoutParams);
                    getTextureView().requestLayout();
                }
                b();
            }
        }
    }

    @Override // y64.d
    public void setMediaInfo(a mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        b player = getPlayer();
        if (player != null) {
            ((v) player).B(mediaInfo);
        }
        m2.j(this.f164548d, "setMediaInfo:" + mediaInfo, null);
        h0 h0Var = (h0) getEffector();
        h0Var.getClass();
        h0Var.f370315j = mediaInfo.f342886v;
        h0Var.f370316k = mediaInfo.f342887w;
        h0Var.f370330y = mediaInfo;
        h0Var.A = mediaInfo.f342871g;
        m2.j(h0Var.f370306a, "setMediaInfo, size:[" + h0Var.f370315j + ',' + h0Var.f370316k + "], totalDurationMs:" + h0Var.A, null);
        getTextureView().m(mediaInfo.f342886v, mediaInfo.f342887w);
        Surface surface = this.f164555n;
        if (surface != null) {
            surface.release();
        }
        this.f164555n = null;
        this.f164554m = null;
        u64.b effector = getEffector();
        r rVar = new r(this);
        h0 h0Var2 = (h0) effector;
        h0Var2.getClass();
        h0Var2.e(new b0(h0Var2, rVar));
    }

    @Override // y64.d
    public void setOnFrameAvailable(l lVar) {
        this.onFrameAvailable = lVar;
    }

    public void setPlayer(b bVar) {
        this.player = bVar;
    }

    public final void setTextureView(MMThumbPlayerTextureView mMThumbPlayerTextureView) {
        o.g(mMThumbPlayerTextureView, "<set-?>");
        this.textureView = mMThumbPlayerTextureView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f164548d = "MicroMsg.TP.MMTPVideoLayout@" + hashCode();
        this.effector = new h0();
        this.f164553i = true;
        a(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMTPVideoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164548d = "MicroMsg.TP.MMTPVideoLayout@" + hashCode();
        this.effector = new h0();
        this.f164553i = true;
        a(true);
    }
}
