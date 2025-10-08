package ki3;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;

/* loaded from: classes13.dex */
public final class o1 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final VideoPlayerTextureView f290156d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f290157e;

    /* renamed from: f, reason: collision with root package name */
    public eo.e f290158f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f290159g;

    /* renamed from: h, reason: collision with root package name */
    public long f290160h;

    /* renamed from: i, reason: collision with root package name */
    public fn0.b f290161i;

    /* renamed from: m, reason: collision with root package name */
    public int f290162m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f290163n;

    /* renamed from: o, reason: collision with root package name */
    public int f290164o;

    /* renamed from: p, reason: collision with root package name */
    public int f290165p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f290166q;

    /* renamed from: r, reason: collision with root package name */
    public final int f290167r;

    /* renamed from: s, reason: collision with root package name */
    public final n1 f290168s;

    public o1(VideoPlayerTextureView videoPlayerTextureView, ui3.z status, TextView textView) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f290156d = videoPlayerTextureView;
        this.f290157e = textView;
        this.f290159g = videoPlayerTextureView != null ? videoPlayerTextureView.getContext() : null;
        this.f290160h = -1L;
        this.f290162m = 10000;
        this.f290167r = 333;
        this.f290168s = new n1(this, status);
    }

    public final ViewGroup a() {
        VideoPlayerTextureView videoPlayerTextureView = this.f290156d;
        return (ViewGroup) (videoPlayerTextureView != null ? videoPlayerTextureView.getParent() : null);
    }

    public final void b(boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        this.f290163n = false;
        ViewGroup viewGroupA = a();
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = (viewGroupA == null || (viewPropertyAnimatorAnimate = viewGroupA.animate()) == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) == null || (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) == null) ? null : viewPropertyAnimatorScaleY.translationY(0.0f);
        if (viewPropertyAnimatorTranslationY != null) {
            viewPropertyAnimatorTranslationY.setDuration(300L);
        }
        if (z16) {
            return;
        }
        this.f290164o = 0;
        fn0.b bVar = this.f290161i;
        this.f290165p = bVar != null ? bVar.f231927e : 10000;
    }

    @Override // ki3.r2
    public void onDetach() {
        release();
    }

    @Override // ki3.r2
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", "onPause", null);
        eo.e eVar = this.f290158f;
        if (eVar != null) {
            eVar.a();
        }
        VideoPlayerTextureView videoPlayerTextureView = this.f290156d;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.pause();
        }
    }

    @Override // ki3.r2
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", "onResume", null);
        VideoPlayerTextureView videoPlayerTextureView = this.f290156d;
        kotlin.jvm.internal.o.d(videoPlayerTextureView);
        if (videoPlayerTextureView.isPlaying()) {
            return;
        }
        eo.e eVar = this.f290158f;
        if (eVar != null) {
            eVar.b();
        }
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.start();
        }
    }

    @Override // ki3.r2
    public void release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", "release", null);
        eo.e eVar = this.f290158f;
        if (eVar != null) {
            eVar.a();
        }
        VideoPlayerTextureView videoPlayerTextureView = this.f290156d;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.stop();
        }
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.setVideoCallback(null);
        }
    }

    @Override // ki3.r2
    public void reset() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", "release", null);
        eo.e eVar = this.f290158f;
        if (eVar != null) {
            eVar.a();
        }
        VideoPlayerTextureView videoPlayerTextureView = this.f290156d;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.stop();
        }
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.setVideoCallback(null);
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        VideoPlayerTextureView videoPlayerTextureView = this.f290156d;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.setVisibility(i16);
        }
        TextView textView = this.f290157e;
        if (textView == null) {
            return;
        }
        textView.setVisibility(i16);
    }
}
