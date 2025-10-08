package com.tencent.mm.plugin.thumbplayer.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.effect.EffectManager;
import d74.c;
import d74.t;
import di5.a;
import di5.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o65.i0;
import o65.v;
import ph5.b0;
import ph5.n0;
import u64.e;
import u64.r;
import u64.s;
import u64.u;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010T\u001a\u00020S\u0012\b\u0010V\u001a\u0004\u0018\u00010U\u00a2\u0006\u0004\bW\u0010XB#\b\u0016\u0012\u0006\u0010T\u001a\u00020S\u0012\b\u0010V\u001a\u0004\u0018\u00010U\u0012\u0006\u0010Z\u001a\u00020Y\u00a2\u0006\u0004\bW\u0010[J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016R.\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010,\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u0010<\u001a\u0004\u0018\u0001052\b\u0010\u0016\u001a\u0004\u0018\u0001058\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R:\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010 \u001a\u0004\b>\u0010\"\"\u0004\b?\u0010$RR\u0010H\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010A2\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010A8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020\u00118V@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020O8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bP\u0010Q\u00a8\u0006\\"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/MultiMediaEffectVideoLayout;", "Landroid/widget/FrameLayout;", "Ld74/c;", "Landroid/view/TextureView$SurfaceTextureListener;", "", "Lr64/a;", "mediaList", "Loh5/f0;", "setMediaList", "getMediaList", "", "mute", "setMute", "media", "setPlayLoopForMedia", "loop", "setLoop", "", "getCurrentPositionMs", "Lcom/tencent/mm/xeffect/effect/EffectManager;", "getEffectManager", "Lu64/u;", "value", "h", "Lu64/u;", "getPlayStatusChangeListener", "()Lu64/u;", "setPlayStatusChangeListener", "(Lu64/u;)V", "playStatusChangeListener", "Lkotlin/Function0;", "i", "Ldi5/a;", "getOnPlayFinishListener", "()Ldi5/a;", "setOnPlayFinishListener", "(Ldi5/a;)V", "onPlayFinishListener", "m", "Z", "getPauseOnVideoPlay", "()Z", "setPauseOnVideoPlay", "(Z)V", "pauseOnVideoPlay", "Ld74/t;", "n", "Ld74/t;", "getMvMusicProxy", "()Ld74/t;", "setMvMusicProxy", "(Ld74/t;)V", "mvMusicProxy", "Ld74/u;", "o", "Ld74/u;", "getMediaChangeListener", "()Ld74/u;", "setMediaChangeListener", "(Ld74/u;)V", "mediaChangeListener", "p", "getFirstFrameRenderCallback", "setFirstFrameRenderCallback", "firstFrameRenderCallback", "Lkotlin/Function2;", "q", "Ldi5/p;", "getOnProgressCallback", "()Ldi5/p;", "setOnProgressCallback", "(Ldi5/p;)V", "onProgressCallback", "totalDuration", "J", "getTotalDuration", "()J", "setTotalDuration", "(J)V", "Lx64/e;", "getReportInfo", "()Lx64/e;", "reportInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MultiMediaEffectVideoLayout extends FrameLayout implements c, TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final String f164569d;

    /* renamed from: e */
    public final TextureView f164570e;

    /* renamed from: f */
    public final r f164571f;

    /* renamed from: g */
    public long f164572g;

    /* renamed from: h, reason: from kotlin metadata */
    public u playStatusChangeListener;

    /* renamed from: i, reason: from kotlin metadata */
    public a onPlayFinishListener;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean pauseOnVideoPlay;

    /* renamed from: n, reason: from kotlin metadata */
    public t mvMusicProxy;

    /* renamed from: o, reason: from kotlin metadata */
    public d74.u mediaChangeListener;

    /* renamed from: p, reason: from kotlin metadata */
    public a firstFrameRenderCallback;

    /* renamed from: q, reason: from kotlin metadata */
    public p onProgressCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiMediaEffectVideoLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.f164569d = "MicroMsg.MultiMediaEffectVideoLayout";
        TextureView textureView = new TextureView(getContext());
        this.f164570e = textureView;
        this.f164571f = new r();
        this.f164572g = -1L;
        textureView.setAlpha(1.0f);
        textureView.setSurfaceTextureListener(this);
        addView(textureView, new FrameLayout.LayoutParams(-1, -1));
    }

    public void a() {
        this.f164571f.c();
        t mvMusicProxy = getMvMusicProxy();
        this.f164572g = mvMusicProxy != null ? mvMusicProxy.getCurrentPosition() : -1L;
    }

    public void b() {
        r rVar = this.f164571f;
        synchronized (rVar) {
            rVar.f370353h.f();
            rVar.f370353h.b();
            rVar.e();
            rVar.f370359n = null;
            rVar.f370360o.clear();
            rVar.f370361p = e.f370292d;
        }
    }

    public void c() {
        v64.a aVar;
        r rVar = this.f164571f;
        m2.j(rVar.f370352g, "resume: " + rVar.f370361p + ", " + rVar.f370356k.size(), null);
        e eVar = rVar.f370361p;
        e eVar2 = e.f370293e;
        if (eVar == eVar2 || (aVar = (v64.a) n0.W(rVar.f370356k)) == null) {
            return;
        }
        m2.j(rVar.f370352g, "resume: " + aVar.b(), null);
        if (!aVar.b()) {
            rVar.f370361p = eVar2;
            return;
        }
        aVar.h();
        rVar.f370361p = eVar2;
        u uVar = rVar.f370346a;
        if (uVar != null) {
            uVar.onResume();
        }
        rVar.l();
    }

    public void d(long j16) {
        this.f164571f.f(j16);
    }

    public void e(long j16, long j17) {
        r rVar = this.f164571f;
        m2.j(rVar.f370352g, "setPlayRange:[" + j16 + ", " + j17 + "], renderPts:" + rVar.f370362q + ", playStatus:" + rVar.f370361p, null);
        rVar.f370367v = j16;
        rVar.f370368w = j17;
        if (rVar.f370361p == e.f370293e) {
            rVar.f(rVar.f370367v);
        }
    }

    public void f() {
        t mvMusicProxy = getMvMusicProxy();
        long currentPosition = mvMusicProxy != null ? mvMusicProxy.getCurrentPosition() : -1L;
        r rVar = this.f164571f;
        if (currentPosition >= 0 && this.f164572g != currentPosition) {
            rVar.f(currentPosition);
        }
        rVar.k();
        this.f164572g = -1L;
    }

    public void g() {
        r rVar = this.f164571f;
        m2.j(rVar.f370352g, "stop, current status:" + rVar.f370361p + ", playingPlayers.size:" + rVar.f370356k.size(), null);
        if (rVar.f370356k.isEmpty()) {
            return;
        }
        ((v64.a) rVar.f370356k.getFirst()).o();
        rVar.e();
        rVar.f370361p = e.f370295g;
        rVar.m();
    }

    @Override // d74.c
    public long getCurrentPositionMs() {
        return this.f164571f.f370362q;
    }

    @Override // d74.c
    public EffectManager getEffectManager() {
        return this.f164571f.f370353h.f316957b;
    }

    public a getFirstFrameRenderCallback() {
        return this.firstFrameRenderCallback;
    }

    public d74.u getMediaChangeListener() {
        return this.mediaChangeListener;
    }

    public List<r64.a> getMediaList() {
        return this.f164571f.f370360o;
    }

    public t getMvMusicProxy() {
        return this.mvMusicProxy;
    }

    public a getOnPlayFinishListener() {
        return this.onPlayFinishListener;
    }

    public p getOnProgressCallback() {
        return this.onProgressCallback;
    }

    public boolean getPauseOnVideoPlay() {
        return this.pauseOnVideoPlay;
    }

    public u getPlayStatusChangeListener() {
        return this.playStatusChangeListener;
    }

    @Override // d74.c
    public x64.e getReportInfo() {
        return this.f164571f.B;
    }

    public long getTotalDuration() {
        u64.t tVar = this.f164571f.f370359n;
        if (tVar != null) {
            ArrayList arrayList = tVar.f370380a;
            if (!arrayList.isEmpty()) {
                return ((s) n0.g0(arrayList)).f370374c;
            }
        }
        return 0L;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j(this.f164569d, "onSurfaceTextureAvailable, size:[" + i16 + ',' + i17 + "], surface:" + surface, null);
        r rVar = this.f164571f;
        rVar.i(i16, i17);
        StringBuilder sb6 = new StringBuilder("attachSurface:");
        sb6.append(surface);
        m2.j(rVar.f370352g, sb6.toString(), null);
        Surface surface2 = new Surface(surface);
        i0 i0Var = rVar.f370353h;
        i0Var.f316962g = surface2;
        if (i0Var.f316961f != null) {
            i0Var.e(new v(i0Var, surface2));
        }
        rVar.f370370y = surface;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        m2.j(this.f164569d, "onSurfaceTextureDestroyed:" + surface, null);
        r rVar = this.f164571f;
        m2.j(rVar.f370352g, "detachSurface", null);
        i0 i0Var = rVar.f370353h;
        i0Var.f316962g = null;
        if (i0Var.f316961f != null) {
            i0Var.e(new v(i0Var, null));
        }
        rVar.f370370y = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j(this.f164569d, "onSurfaceTextureSizeChanged, size:[" + i16 + ',' + i17 + "], surface:" + surface, null);
        this.f164571f.i(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
    }

    @Override // d74.c
    public void setFirstFrameRenderCallback(a aVar) {
        this.f164571f.f370349d = aVar;
        this.firstFrameRenderCallback = aVar;
    }

    @Override // d74.c
    public void setLoop(boolean z16) {
        r rVar = this.f164571f;
        rVar.getClass();
        m2.j(rVar.f370352g, "setLoop:" + z16, null);
        rVar.f370364s = z16;
    }

    @Override // d74.c
    public void setMediaChangeListener(d74.u uVar) {
        this.f164571f.f370347b = uVar;
        this.mediaChangeListener = uVar;
    }

    @Override // d74.c
    public void setMediaList(List<? extends r64.a> mediaList) {
        o.g(mediaList, "mediaList");
        String str = r.D;
        this.f164571f.h(mediaList, false);
    }

    @Override // d74.c
    public void setMute(boolean z16) {
        r rVar = this.f164571f;
        rVar.getClass();
        m2.j(rVar.f370352g, "setMute:" + z16, null);
        rVar.f370363r = z16;
    }

    @Override // d74.c
    public void setMvMusicProxy(t tVar) {
        this.mvMusicProxy = tVar;
    }

    @Override // d74.c
    public void setOnPlayFinishListener(a aVar) {
        this.f164571f.f370351f = aVar;
        this.onPlayFinishListener = aVar;
    }

    @Override // d74.c
    public void setOnProgressCallback(p pVar) {
        this.f164571f.f370350e = pVar;
        this.onProgressCallback = pVar;
    }

    @Override // d74.c
    public void setPauseOnVideoPlay(boolean z16) {
        m2.j(this.f164569d, "set pauseOnVideoPlay:" + z16, null);
        this.f164571f.f370348c = z16;
        this.pauseOnVideoPlay = z16;
    }

    public void setPlayLoopForMedia(r64.a media) {
        o.g(media, "media");
        r rVar = this.f164571f;
        rVar.getClass();
        String str = "setPlayLoopForMedia, mediaId:" + media.f342883s;
        String str2 = rVar.f370352g;
        m2.j(str2, str, null);
        m2.j(str2, "setLoop:true", null);
        rVar.f370364s = true;
        rVar.h(b0.c(media), false);
        t mvMusicProxy = getMvMusicProxy();
        if (mvMusicProxy != null) {
            mvMusicProxy.a((int) media.f342878n);
        }
    }

    @Override // d74.c
    public void setPlayStatusChangeListener(u uVar) {
        this.f164571f.f370346a = uVar;
        this.playStatusChangeListener = uVar;
    }

    public void setTotalDuration(long j16) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiMediaEffectVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f164569d = "MicroMsg.MultiMediaEffectVideoLayout";
        TextureView textureView = new TextureView(getContext());
        this.f164570e = textureView;
        this.f164571f = new r();
        this.f164572g = -1L;
        textureView.setAlpha(1.0f);
        textureView.setSurfaceTextureListener(this);
        addView(textureView, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiMediaEffectVideoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f164569d = "MicroMsg.MultiMediaEffectVideoLayout";
        TextureView textureView = new TextureView(getContext());
        this.f164570e = textureView;
        this.f164571f = new r();
        this.f164572g = -1L;
        textureView.setAlpha(1.0f);
        textureView.setSurfaceTextureListener(this);
        addView(textureView, new FrameLayout.LayoutParams(-1, -1));
    }
}
