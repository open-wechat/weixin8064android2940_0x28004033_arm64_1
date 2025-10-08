package jc4;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.util.ArrayList;
import java.util.Collections;
import ki3.r2;

/* loaded from: classes13.dex */
public final class g implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public VideoCompositionPlayView f279187d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f279188e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f279189f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f279190g;

    /* renamed from: h, reason: collision with root package name */
    public eo.e f279191h;

    /* renamed from: i, reason: collision with root package name */
    public fn0.b f279192i;

    /* renamed from: m, reason: collision with root package name */
    public int f279193m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f279194n;

    /* renamed from: o, reason: collision with root package name */
    public int f279195o;

    /* renamed from: p, reason: collision with root package name */
    public int f279196p;

    /* renamed from: q, reason: collision with root package name */
    public x f279197q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f279198r;

    /* renamed from: s, reason: collision with root package name */
    public final f f279199s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f279200t;

    public g(VideoCompositionPlayView videoCompositionPlayView, ui3.z status, TextView textView, Context context) {
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(context, "context");
        this.f279187d = videoCompositionPlayView;
        this.f279188e = status;
        this.f279189f = textView;
        this.f279190g = context;
        this.f279193m = 10000;
        this.f279198r = true;
        this.f279199s = new f(this);
        this.f279200t = oh5.h.a(b.f279149d);
    }

    public final ViewGroup a() {
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        return (ViewGroup) (videoCompositionPlayView != null ? videoCompositionPlayView.getParent() : null);
    }

    public final void b(boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        this.f279194n = false;
        ViewGroup viewGroupA = a();
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = (viewGroupA == null || (viewPropertyAnimatorAnimate = viewGroupA.animate()) == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) == null || (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) == null) ? null : viewPropertyAnimatorScaleY.translationY(0.0f);
        if (viewPropertyAnimatorTranslationY != null) {
            viewPropertyAnimatorTranslationY.setDuration(300L);
        }
        if (z16) {
            return;
        }
        this.f279195o = 0;
        fn0.b bVar = this.f279192i;
        this.f279196p = bVar != null ? bVar.f231927e : 10000;
    }

    public final void c() {
        StringBuilder sb6 = new StringBuilder("releaseVideo >> ");
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        sb6.append(videoCompositionPlayView != null ? Integer.valueOf(videoCompositionPlayView.hashCode()) : null);
        m2.j("MicroMsg.EditVideoPreviewPlugin", sb6.toString(), null);
        VideoCompositionPlayView videoCompositionPlayView2 = this.f279187d;
        if (videoCompositionPlayView2 != null) {
            if (videoCompositionPlayView2 != null) {
                videoCompositionPlayView2.g();
            }
            VideoCompositionPlayView videoCompositionPlayView3 = this.f279187d;
            if (videoCompositionPlayView3 != null) {
                videoCompositionPlayView3.setPlayerCallback(null);
            }
            this.f279187d = null;
        }
    }

    public final void d(boolean z16) {
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.f(z16);
        }
    }

    @Override // ki3.r2
    public void onDetach() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "onDetach", null);
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        if (videoCompositionPlayView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(videoCompositionPlayView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/EditVideoPreviewPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        videoCompositionPlayView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(videoCompositionPlayView, "com/tencent/mm/plugin/vlog/ui/video/EditVideoPreviewPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // ki3.r2
    public void onPause() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "onPause", null);
        eo.e eVar = this.f279191h;
        if (eVar != null) {
            eVar.a();
        }
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.pause();
        }
    }

    @Override // ki3.r2
    public void onResume() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "onResume", null);
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        if (videoCompositionPlayView != null) {
            kotlin.jvm.internal.o.d(videoCompositionPlayView);
            if (videoCompositionPlayView.isPlaying()) {
                return;
            }
            VideoCompositionPlayView videoCompositionPlayView2 = this.f279187d;
            kotlin.jvm.internal.o.d(videoCompositionPlayView2);
            videoCompositionPlayView2.i();
        }
    }

    @Override // ki3.r2
    public void release() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "onRelease", null);
        c();
    }

    @Override // ki3.r2
    public void reset() {
        m2.j("MicroMsg.EditVideoPreviewPlugin", "reset", null);
        eo.e eVar = this.f279191h;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        VideoCompositionPlayView videoCompositionPlayView = this.f279187d;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.setVisibility(i16);
        }
        TextView textView = this.f279189f;
        if (textView == null) {
            return;
        }
        textView.setVisibility(i16);
    }
}
