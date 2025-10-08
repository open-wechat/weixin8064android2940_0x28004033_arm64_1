package d82;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.rtmp.ui.TXCloudVideoView;
import kotlin.jvm.internal.c0;

/* loaded from: classes13.dex */
public class c extends b82.b {

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f208983s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f208984t;

    /* renamed from: u, reason: collision with root package name */
    public TXCloudVideoView f208985u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // b82.b, a82.a
    public void a(e82.a params) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f208985u = params.f219750c;
        super.a(params);
    }

    @Override // b82.a
    public void j(z72.b builder) throws Resources.NotFoundException {
        y72.n nVar;
        kotlin.jvm.internal.o.g(builder, "builder");
        super.j(builder);
        Context context = this.f13021d;
        int color = context.getResources().getColor(R.color.f35550f3);
        int color2 = context.getResources().getColor(R.color.a9d);
        y72.n nVar2 = this.f13030p;
        kotlin.jvm.internal.o.d(nVar2);
        float fHeight = (nVar2.f432760g * s().height()) / s().width();
        float fWidth = s().width();
        y72.n nVar3 = this.f13030p;
        kotlin.jvm.internal.o.d(nVar3);
        float fHeight2 = (fWidth / nVar3.f432760g) / s().height();
        c0 c0Var = new c0();
        c0Var.f292771d = true;
        c0 c0Var2 = new c0();
        if (!w() && (nVar = this.f13030p) != null) {
            float fHeight3 = nVar.f432762i.height() * (nVar.f432758e / nVar.f432759f);
            m2.j(this.f13022e, "videoWidth: " + nVar.f432758e + " videoHeight: " + nVar.f432759f + " viewWidth: " + nVar.f432762i.width() + " viewHeight: " + nVar.f432762i.height() + " calcWidth: " + fHeight3, null);
            if (fHeight3 <= nVar.f432762i.width()) {
                c0Var.f292771d = false;
                c0Var2.f292771d = true;
            }
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(color2));
        valueAnimatorOfObject.addUpdateListener(new a(this));
        builder.a(valueAnimatorOfObject);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, fHeight, fHeight2, c0Var, c0Var2));
        builder.a(valueAnimatorOfFloat);
    }

    @Override // b82.a
    public void k() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(w() ? this.f13023f : q().width(), w() ? this.f13024g : q().height());
        if (!w()) {
            layoutParams.gravity = 17;
        }
        ViewGroup viewGroup = this.f13031q;
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.f208983s, layoutParams);
        }
        ViewGroup viewGroup3 = this.f13031q;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setVisibility(8);
    }

    @Override // b82.a
    public Rect m() {
        g82.a aVar = g82.a.f236748a;
        y72.n nVar = this.f13030p;
        kotlin.jvm.internal.o.d(nVar);
        return g82.a.c(aVar, nVar, null, 2, null);
    }

    @Override // b82.a
    public Rect n() {
        y72.n nVar = this.f13030p;
        kotlin.jvm.internal.o.d(nVar);
        return nVar.f432762i;
    }

    @Override // b82.a
    public View o() {
        Context context = this.f13021d;
        this.f208983s = new FrameLayout(context);
        RoundedCornerFrameLayout roundedCornerFrameLayout = new RoundedCornerFrameLayout(context);
        y72.n nVar = this.f13030p;
        if ((nVar != null ? nVar.f432754a : null) != up2.a.f374653d) {
            roundedCornerFrameLayout.setRadius(context.getResources().getDimension(R.dimen.f36550dv));
        }
        ImageView imageViewV = v();
        this.f208984t = imageViewV;
        imageViewV.setImageBitmap(y());
        int iWidth = w() ? q().width() : -1;
        int iHeight = w() ? q().height() : -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iWidth, iHeight);
        if (w()) {
            layoutParams.topMargin = q().top;
            layoutParams.leftMargin = q().left;
        }
        roundedCornerFrameLayout.addView(this.f208984t, new FrameLayout.LayoutParams(iWidth, iHeight));
        FrameLayout frameLayout = this.f208983s;
        if (frameLayout != null) {
            frameLayout.addView(roundedCornerFrameLayout, layoutParams);
        }
        return roundedCornerFrameLayout;
    }

    @Override // b82.a
    public void p() {
        x();
    }

    @Override // b82.a
    public String r() {
        return "SwitchInLiveDirector";
    }

    @Override // b82.a
    public long t() {
        y72.n nVar = this.f13030p;
        return (nVar != null ? nVar.f432754a : null) == up2.a.f374653d ? 0L : 240L;
    }

    public void x() {
        TextureView videoView;
        Bitmap bitmap;
        TXCloudVideoView tXCloudVideoView = this.f208985u;
        TextureView videoView2 = tXCloudVideoView != null ? tXCloudVideoView.getVideoView() : null;
        if (videoView2 != null) {
            videoView2.setSurfaceTextureListener(new y72.p("SwitchInLiveDirector", false));
        }
        TXCloudVideoView tXCloudVideoView2 = this.f208985u;
        if (tXCloudVideoView2 == null || (videoView = tXCloudVideoView2.getVideoView()) == null || (bitmap = videoView.getBitmap()) == null) {
            return;
        }
        ImageView imageViewV = v();
        if (!w()) {
            ImageView imageView = this.f208984t;
            imageViewV.setScaleX(imageView != null ? imageView.getScaleX() : 1.0f);
            ImageView imageView2 = this.f208984t;
            imageViewV.setScaleY(imageView2 != null ? imageView2.getScaleY() : 1.0f);
        }
        imageViewV.setImageBitmap(bitmap);
        y72.n nVar = this.f13030p;
        y72.j jVar = nVar instanceof y72.j ? (y72.j) nVar : null;
        if (jVar != null) {
            View view = jVar.f432740m;
            FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
            if (frameLayout != null) {
                View viewFindViewWithTag = frameLayout.findViewWithTag("nearby-live-fluent-preview-view-tag");
                if (viewFindViewWithTag != null) {
                    frameLayout.removeView(viewFindViewWithTag);
                }
                imageViewV.setTag("nearby-live-fluent-preview-view-tag");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(s().width(), s().height());
                layoutParams.gravity = 17;
                frameLayout.addView(imageViewV, 0, layoutParams);
            }
        }
    }

    public Bitmap y() {
        TextureView videoView;
        TXCloudVideoView tXCloudVideoView = this.f208985u;
        if (tXCloudVideoView == null || (videoView = tXCloudVideoView.getVideoView()) == null) {
            return null;
        }
        return videoView.getBitmap();
    }
}
