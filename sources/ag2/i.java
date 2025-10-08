package ag2;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3141a;

    /* renamed from: b, reason: collision with root package name */
    public final RecyclerView f3142b;

    /* renamed from: c, reason: collision with root package name */
    public View f3143c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f3144d;

    /* renamed from: e, reason: collision with root package name */
    public AnimatorSet f3145e;

    /* renamed from: f, reason: collision with root package name */
    public TextureView f3146f;

    /* renamed from: g, reason: collision with root package name */
    public RoundedCornerFrameLayout f3147g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f3148h;

    /* renamed from: i, reason: collision with root package name */
    public ValueAnimator f3149i;

    /* renamed from: j, reason: collision with root package name */
    public int f3150j;

    /* renamed from: k, reason: collision with root package name */
    public final float f3151k;

    /* renamed from: l, reason: collision with root package name */
    public final long f3152l;

    /* renamed from: m, reason: collision with root package name */
    public long f3153m;

    /* renamed from: n, reason: collision with root package name */
    public TextureView.SurfaceTextureListener f3154n;

    /* renamed from: o, reason: collision with root package name */
    public final q3 f3155o;

    /* renamed from: p, reason: collision with root package name */
    public Runnable f3156p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f3157q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3158r;

    public i(Context context, RecyclerView recyclerView) {
        o.g(context, "context");
        o.g(recyclerView, "recyclerView");
        this.f3141a = context;
        this.f3142b = recyclerView;
        this.f3144d = new int[2];
        this.f3150j = context.getResources().getColor(R.color.a9d);
        this.f3151k = 1.077f;
        this.f3152l = 500L;
        this.f3155o = new q3(Looper.getMainLooper());
        this.f3157q = g12.g.f235098a.b();
    }

    public static final void a(i iVar) {
        f0 f0Var;
        if (iVar.f3158r) {
            m2.j("FinderLiveCardPreViewAnimationHelper", "stop return for hasStop:" + iVar.f3158r, null);
            return;
        }
        m2.j("FinderLiveCardPreViewAnimationHelper", "stop hasStop:" + iVar.f3158r, null);
        Runnable runnable = iVar.f3156p;
        if (runnable != null) {
            iVar.f3155o.removeCallbacks(runnable);
            iVar.f3156p = null;
        }
        AnimatorSet animatorSet = iVar.f3145e;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        View view = iVar.f3143c;
        o.d(view);
        View rootView = view.getRootView();
        View viewFindViewWithTag = rootView.findViewWithTag("FinderLiveCardPreViewAnimationHelper");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setOnTouchListener(null);
        }
        m2.j("FinderLiveCardPreViewAnimationHelper", "detachFloatView view:" + viewFindViewWithTag, null);
        TextureView textureView = iVar.f3146f;
        o.d(textureView);
        m2.j("FinderLiveCardPreViewAnimationHelper", "detachMaskView videoView:" + textureView + " surfaceTexture:" + textureView.getSurfaceTexture(), null);
        View view2 = iVar.f3143c;
        o.d(view2);
        textureView.setSurfaceTextureListener(new g());
        NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) view2.findViewWithTag("nearby-live-preview-view-tag");
        if (nearbyLivePreviewView != null) {
            ViewParent parent = nearbyLivePreviewView.getParent();
            o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.removeView(nearbyLivePreviewView);
            if (textureView.getSurfaceTexture() != null && !o.b(nearbyLivePreviewView.getRenderView().getVideoView().getSurfaceTexture(), textureView.getSurfaceTexture())) {
                TextureView videoView = nearbyLivePreviewView.getRenderView().getVideoView();
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                o.d(surfaceTexture);
                videoView.setSurfaceTexture(surfaceTexture);
            }
            viewGroup.addView(nearbyLivePreviewView);
            nearbyLivePreviewView.getRenderView().getVideoView().setSurfaceTextureListener(iVar.f3154n);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("FinderLiveCardPreViewAnimationHelper", "liveView is null.", null);
        }
        TextureView textureView2 = iVar.f3146f;
        o.d(textureView2);
        ViewParent parent2 = textureView2.getParent();
        o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) parent2;
        TextureView textureView3 = iVar.f3146f;
        o.d(textureView3);
        viewGroup2.removeView(textureView3);
        TextureView textureView4 = iVar.f3146f;
        o.d(textureView4);
        viewGroup2.addView(textureView4);
        ((ViewGroup) rootView).removeView(viewFindViewWithTag);
        iVar.f3158r = true;
    }
}
