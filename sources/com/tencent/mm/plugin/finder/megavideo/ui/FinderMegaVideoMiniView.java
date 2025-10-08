package com.tencent.mm.plugin.finder.megavideo.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import di5.a;
import di5.p;
import ef2.c;
import ef2.e;
import ef2.j;
import ji1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l52.o0;
import l52.p1;
import pp2.ma;
import vt.p0;
import wt.k0;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004UV$WB\u001b\b\u0016\u0012\u0006\u0010N\u001a\u00020M\u0012\b\u0010P\u001a\u0004\u0018\u00010O\u00a2\u0006\u0004\bQ\u0010RB#\b\u0016\u0012\u0006\u0010N\u001a\u00020M\u0012\b\u0010P\u001a\u0004\u0018\u00010O\u0012\u0006\u0010S\u001a\u00020=\u00a2\u0006\u0004\bQ\u0010TJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010 \u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00103\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00100\"\u0004\b6\u00102R*\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u00100\"\u0004\b:\u00102R6\u0010D\u001a\u0016\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0017\u0010J\u001a\u00020E8\u0006\u00a2\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010K\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010\u001f\u001a\u0004\bK\u0010!\"\u0004\bL\u0010#\u00a8\u0006X"}, d2 = {"Lcom/tencent/mm/plugin/finder/megavideo/ui/FinderMegaVideoMiniView;", "Landroid/widget/FrameLayout;", "", "isVideoMode", "Loh5/f0;", "setVideoMode", "isPlay", "setMusicCtrlBtnStatus", "Lcom/tencent/mm/plugin/finder/video/FinderThumbPlayerProxy;", "getVideoView", "Landroid/widget/ImageView;", "f", "Landroid/widget/ImageView;", "getAvatarIv", "()Landroid/widget/ImageView;", "setAvatarIv", "(Landroid/widget/ImageView;)V", "avatarIv", "g", "getPhotoIV", "setPhotoIV", "photoIV", "Landroid/view/View;", "h", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "i", "Z", "isVideoEnd", "()Z", "setVideoEnd", "(Z)V", "Lef2/e;", "m", "Lef2/e;", "getShapeType", "()Lef2/e;", "setShapeType", "(Lef2/e;)V", "shapeType", "Lkotlin/Function0;", "n", "Ldi5/a;", "getOnVideoCompletion", "()Ldi5/a;", "setOnVideoCompletion", "(Ldi5/a;)V", "onVideoCompletion", "o", "getOnVideoPlay", "setOnVideoPlay", "onVideoPlay", "p", "getOnVideoPause", "setOnVideoPause", "onVideoPause", "Lkotlin/Function2;", "", "q", "Ldi5/p;", "getOnPlayProgressUpdated", "()Ldi5/p;", "setOnPlayProgressUpdated", "(Ldi5/p;)V", "onPlayProgressUpdated", "Lpp2/ma;", "r", "Lpp2/ma;", "getVideoViewCallback", "()Lpp2/ma;", "videoViewCallback", "isError", "setError", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ef2/c", "ef2/d", "ef2/f", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderMegaVideoMiniView extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final c f114121s = new c(null);

    /* renamed from: d, reason: collision with root package name */
    public final TextView f114122d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f114123e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public ImageView avatarIv;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public ImageView photoIV;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public View root;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isVideoEnd;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public e shapeType;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public a onVideoCompletion;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public a onVideoPlay;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public a onVideoPause;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public p onPlayProgressUpdated;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final ma videoViewCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMegaVideoMiniView(Context context) throws Resources.NotFoundException {
        super(context);
        o.g(context, "context");
        this.shapeType = e.f220859d;
        View.inflate(getContext(), R.layout.f44907ai3, this);
        View viewFindViewById = findViewById(R.id.f41394qk0);
        o.f(viewFindViewById, "findViewById(...)");
        this.root = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fsq);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f114122d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.fsp);
        o.f(viewFindViewById3, "findViewById(...)");
        this.avatarIv = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.t37);
        o.f(viewFindViewById4, "findViewById(...)");
        this.photoIV = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.fse);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f114123e = (FrameLayout) viewFindViewById5;
        c();
        this.root.setPadding(0, 0, 0, b(R.dimen.f36519d0));
        this.videoViewCallback = new j(this);
    }

    public final void a(Size mediaSize) {
        o.g(mediaSize, "mediaSize");
        float width = mediaSize.getWidth() / mediaSize.getHeight();
        this.shapeType = width <= 0.6666667f ? e.f220859d : width >= 1.5f ? e.f220860e : (width <= 0.6666667f || width >= 1.5f) ? e.f220859d : e.f220861f;
    }

    public final int b(int i16) throws Resources.NotFoundException {
        k0 k0Var = (k0) n0.c(k0.class);
        int dimensionPixelSize = getResources().getDimensionPixelSize(i16);
        ((p0) k0Var).getClass();
        return e0.a(dimensionPixelSize);
    }

    public final void c() throws Resources.NotFoundException {
        int iB = b(R.dimen.f36546dr);
        ImageView imageView = this.avatarIv;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iB;
            layoutParams.height = iB;
        } else {
            layoutParams = null;
        }
        imageView.setLayoutParams(layoutParams);
    }

    public final void d() {
        this.root.setPadding(0, 0, 0, b(R.dimen.f36519d0));
        FrameLayout frameLayout = this.f114123e;
        frameLayout.setVisibility(8);
        if (frameLayout.getChildCount() <= 0) {
            return;
        }
        int childCount = frameLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = frameLayout.getChildAt(i16);
            FinderThumbPlayerProxy finderThumbPlayerProxy = childAt instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) childAt : null;
            if (finderThumbPlayerProxy != null) {
                finderThumbPlayerProxy.setVideoViewCallback(null);
                boolean z16 = true;
                if (finderThumbPlayerProxy.currentPlayState != 1 && finderThumbPlayerProxy.currentPlayState != 11) {
                    z16 = false;
                }
                if (!z16) {
                    finderThumbPlayerProxy.c();
                    finderThumbPlayerProxy.b();
                }
            }
        }
        frameLayout.removeAllViews();
    }

    public final void e() {
        this.f114122d.setVisibility(8);
        this.isVideoEnd = false;
        setContentDescription(getResources().getString(R.string.jp5));
    }

    public final void f(View.OnClickListener clickListener, View.OnClickListener closeClickListener) {
        o.g(clickListener, "clickListener");
        o.g(closeClickListener, "closeClickListener");
        setOnClickListener(clickListener);
    }

    public final ImageView getAvatarIv() {
        return this.avatarIv;
    }

    public final p getOnPlayProgressUpdated() {
        return this.onPlayProgressUpdated;
    }

    public final a getOnVideoCompletion() {
        return this.onVideoCompletion;
    }

    public final a getOnVideoPause() {
        return this.onVideoPause;
    }

    public final a getOnVideoPlay() {
        return this.onVideoPlay;
    }

    public final ImageView getPhotoIV() {
        return this.photoIV;
    }

    public final View getRoot() {
        return this.root;
    }

    public final e getShapeType() {
        return this.shapeType;
    }

    public final FinderThumbPlayerProxy getVideoView() {
        return null;
    }

    public final ma getVideoViewCallback() {
        return this.videoViewCallback;
    }

    public final void setAvatarIv(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.avatarIv = imageView;
    }

    public final void setError(boolean z16) {
    }

    public final void setMusicCtrlBtnStatus(boolean z16) {
        o0 o0Var = p1.L;
        o0Var.a().f87720d.f87642o.f87657d = z16;
        o0Var.a().W1(o0Var.a().f87720d.f87642o);
    }

    public final void setOnPlayProgressUpdated(p pVar) {
        this.onPlayProgressUpdated = pVar;
    }

    public final void setOnVideoCompletion(a aVar) {
        this.onVideoCompletion = aVar;
    }

    public final void setOnVideoPause(a aVar) {
        this.onVideoPause = aVar;
    }

    public final void setOnVideoPlay(a aVar) {
        this.onVideoPlay = aVar;
    }

    public final void setPhotoIV(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.photoIV = imageView;
    }

    public final void setRoot(View view) {
        o.g(view, "<set-?>");
        this.root = view;
    }

    public final void setShapeType(e eVar) {
        o.g(eVar, "<set-?>");
        this.shapeType = eVar;
    }

    public final void setVideoEnd(boolean z16) {
        this.isVideoEnd = z16;
    }

    public final void setVideoMode(boolean z16) {
        FrameLayout frameLayout = this.f114123e;
        ImageView imageView = (ImageView) frameLayout.findViewWithTag("IMAGE_VIEW_TAG");
        if (imageView != null) {
            imageView.setVisibility(z16 ? 4 : 0);
            imageView.getLayoutParams().width = frameLayout.getWidth();
            imageView.getLayoutParams().height = frameLayout.getHeight();
            imageView.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMegaVideoMiniView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        o.g(context, "context");
        this.shapeType = e.f220859d;
        View.inflate(getContext(), R.layout.f44907ai3, this);
        View viewFindViewById = findViewById(R.id.f41394qk0);
        o.f(viewFindViewById, "findViewById(...)");
        this.root = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fsq);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f114122d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.fsp);
        o.f(viewFindViewById3, "findViewById(...)");
        this.avatarIv = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.t37);
        o.f(viewFindViewById4, "findViewById(...)");
        this.photoIV = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.fse);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f114123e = (FrameLayout) viewFindViewById5;
        c();
        this.root.setPadding(0, 0, 0, b(R.dimen.f36519d0));
        this.videoViewCallback = new j(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMegaVideoMiniView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.shapeType = e.f220859d;
        View.inflate(getContext(), R.layout.f44907ai3, this);
        View viewFindViewById = findViewById(R.id.f41394qk0);
        o.f(viewFindViewById, "findViewById(...)");
        this.root = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fsq);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f114122d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.fsp);
        o.f(viewFindViewById3, "findViewById(...)");
        this.avatarIv = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.t37);
        o.f(viewFindViewById4, "findViewById(...)");
        this.photoIV = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.fse);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f114123e = (FrameLayout) viewFindViewById5;
        c();
        this.root.setPadding(0, 0, 0, b(R.dimen.f36519d0));
        this.videoViewCallback = new j(this);
    }
}
