package na2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import bv4.m;
import com.tencent.mm.R;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import com.tencent.rtmp.ui.TXCloudVideoView;
import dz0.pa;
import kotlin.jvm.internal.o;
import md2.k4;
import oe2.n0;
import oe2.o1;
import oe2.p1;
import rd5.t0;
import v72.w0;
import xd2.p;
import zd2.x0;

/* loaded from: classes3.dex */
public final class h extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f309545d;

    /* renamed from: e, reason: collision with root package name */
    public final n92.c f309546e;

    /* renamed from: f, reason: collision with root package name */
    public final LivePreviewView f309547f;

    /* renamed from: g, reason: collision with root package name */
    public final w0 f309548g;

    /* renamed from: h, reason: collision with root package name */
    public p f309549h;

    /* renamed from: i, reason: collision with root package name */
    public SurfaceTexture f309550i;

    /* renamed from: m, reason: collision with root package name */
    public TextureView.SurfaceTextureListener f309551m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f309552n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f309553o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, int i16, n92.c pluginAbility, LivePreviewView previewView) {
        super(context);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(previewView, "previewView");
        this.f309545d = i16;
        this.f309546e = pluginAbility;
        this.f309547f = previewView;
        View viewInflate = ad.b(context).inflate(R.layout.av_, (ViewGroup) this, false);
        RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate;
        int i17 = R.id.gxq;
        Guideline guideline = (Guideline) q5.b.a(viewInflate, R.id.gxq);
        if (guideline != null) {
            i17 = R.id.ilu;
            ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.ilu);
            if (imageView != null) {
                i17 = R.id.imn;
                ProgressBar progressBar = (ProgressBar) q5.b.a(viewInflate, R.id.imn);
                if (progressBar != null) {
                    i17 = R.id.jis;
                    ImageView imageView2 = (ImageView) q5.b.a(viewInflate, R.id.jis);
                    if (imageView2 != null) {
                        i17 = R.id.f42294jj2;
                        ImageView imageView3 = (ImageView) q5.b.a(viewInflate, R.id.f42294jj2);
                        if (imageView3 != null) {
                            i17 = R.id.jj8;
                            TextView textView = (TextView) q5.b.a(viewInflate, R.id.jj8);
                            if (textView != null) {
                                i17 = R.id.jjk;
                                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.jjk);
                                if (textView2 != null) {
                                    i17 = R.id.jjl;
                                    TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.jjl);
                                    if (textView3 != null) {
                                        i17 = R.id.jjm;
                                        TextureView textureView = (TextureView) q5.b.a(viewInflate, R.id.jjm);
                                        if (textureView != null) {
                                            i17 = R.id.jjn;
                                            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.jjn);
                                            if (frameLayout != null) {
                                                i17 = R.id.n0d;
                                                View viewA = q5.b.a(viewInflate, R.id.n0d);
                                                if (viewA != null) {
                                                    i17 = R.id.n0l;
                                                    View viewA2 = q5.b.a(viewInflate, R.id.n0l);
                                                    if (viewA2 != null) {
                                                        this.f309548g = new w0(roundCornerConstraintLayout, roundCornerConstraintLayout, guideline, imageView, progressBar, imageView2, imageView3, textView, textView2, textView3, textureView, frameLayout, viewA, viewA2);
                                                        f fVar = new f(this);
                                                        addView(roundCornerConstraintLayout);
                                                        textureView.setOpaque(false);
                                                        textureView.setSurfaceTextureListener(fVar);
                                                        imageView.setVisibility(8);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    private final String getAnchorSdkUserId() {
        String str = ((x0) this.f309546e.m().a(x0.class)).f444316p.f411178n;
        return str == null ? "" : str;
    }

    public final void a(ViewGroup viewGroup, Bitmap bitmap) {
        ImageView imageView = this.f309552n;
        if (imageView != null) {
            viewGroup.removeView(imageView);
        }
        ImageView imageView2 = this.f309552n;
        if (imageView2 == null) {
            imageView2 = new ImageView(a3.f181960a);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView2.setTag("video_thumb_image");
        }
        this.f309552n = imageView2;
        imageView2.setImageBitmap(bitmap);
        ImageView imageView3 = this.f309552n;
        ViewParent parent = imageView3 != null ? imageView3.getParent() : null;
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f309552n);
        }
        viewGroup.addView(this.f309552n, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void b(String str) {
        StringBuilder sb6 = new StringBuilder("FinderLiveMicPreviewWidget_");
        sb6.append(this.f309545d);
        sb6.append('_');
        p pVar = this.f309549h;
        sb6.append(pVar != null ? pVar.f422719a : null);
        m2.j(sb6.toString(), str, null);
    }

    public final void c() {
        TextureView videoView;
        p pVar = this.f309549h;
        if (pVar != null) {
            b("onPanelDismiss userId: " + pVar.f422719a);
            w0 w0Var = this.f309548g;
            if (w0Var.f379985i.getVisibility() == 0 && this.f309550i != null) {
                boolean zB = o.b(pVar.f422719a, getAnchorSdkUserId());
                TextureView textureView = w0Var.f379985i;
                FrameLayout frameLayout = w0Var.f379986j;
                LivePreviewView livePreviewView = this.f309547f;
                if (zB) {
                    TextureView cameraView = livePreviewView.getCameraView();
                    if (cameraView != null) {
                        frameLayout.removeView(textureView);
                        frameLayout.addView(textureView);
                        SurfaceTexture surfaceTexture = this.f309550i;
                        if (surfaceTexture != null) {
                            cameraView.setSurfaceTexture(surfaceTexture);
                            ViewParent parent = cameraView.getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView(cameraView);
                                viewGroup.addView(cameraView);
                            }
                        }
                        cameraView.setSurfaceTextureListener(this.f309551m);
                    }
                } else {
                    String str = pVar.f422719a;
                    TRTCVideoRatioLayout tRTCVideoRatioLayout = livePreviewView.renderRatioLayout;
                    if (str == null) {
                        str = "";
                    }
                    TXCloudVideoView videoView2 = tRTCVideoRatioLayout.a(str, 0).getVideoView();
                    if (videoView2 != null && (videoView = videoView2.getVideoView()) != null) {
                        frameLayout.removeView(textureView);
                        frameLayout.addView(textureView);
                        SurfaceTexture surfaceTexture2 = this.f309550i;
                        if (surfaceTexture2 != null) {
                            b("showVideoView setSurfaceTexture: " + surfaceTexture2 + " userId: " + pVar.f422719a);
                            videoView.setSurfaceTexture(surfaceTexture2);
                            videoView2.removeVideoView();
                            videoView2.addVideoView(videoView);
                        }
                        videoView.setSurfaceTextureListener(this.f309551m);
                        ImageView imageView = this.f309552n;
                        if (imageView != null) {
                            videoView2.removeView(imageView);
                        }
                    }
                }
            }
        }
        this.f309550i = null;
        this.f309551m = null;
    }

    public final void d(p pVar, ImageView imageView) throws Throwable {
        if (this.f309548g.f379978b.getVisibility() == 0) {
            b("showBlurImage same");
            return;
        }
        this.f309548g.f379978b.setVisibility(0);
        String str = pVar.f422720b;
        if (!(str == null || str.length() == 0)) {
            p1 p1Var = p1.f319052a;
            p1Var.c().c(new n0(pVar.f422720b, f40.f119622f), imageView, p1Var.h(o1.f319029h));
            return;
        }
        Bitmap bitmapDecodeResource = ao.b.decodeResource(getContext().getResources(), R.raw.default_avatar, null);
        int color = getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_4);
        ((t0) t0.f344539d).g(new zi0.d(bitmapDecodeResource, new g(imageView), (4 & 4) != 0 ? 20.0f : 0.0f, (4 & 2) == 0 ? color : 0));
    }

    public final void e() throws Throwable {
        p pVar = this.f309549h;
        if (pVar != null) {
            w0 w0Var = this.f309548g;
            w0Var.f379978b.setVisibility(0);
            w0Var.f379979c.setVisibility(0);
            ImageView loadingBgView = w0Var.f379978b;
            o.f(loadingBgView, "loadingBgView");
            d(pVar, loadingBgView);
        }
    }

    public final void f() {
        p pVar = this.f309549h;
        w0 w0Var = this.f309548g;
        if (pVar != null) {
            w0Var.f379984h.setVisibility(0);
            int i16 = this.f309545d;
            TextView textView = w0Var.f379984h;
            if (i16 == 3) {
                textView.setText(getContext().getResources().getString(R.string.d5o));
            } else {
                m mVarC = bv4.n0.c(pa.class);
                o.f(mVarC, "getService(...)");
                pa paVar = (pa) mVarC;
                TextView textView2 = w0Var.f379982f;
                Context context = textView2.getContext();
                o.f(context, "getContext(...)");
                TextPaint paint = textView2.getPaint();
                o.f(paint, "getPaint(...)");
                textView.setText(pa.Ub(paVar, context, paint, k4.G0(k4.f304092a, pVar.f422721c, pVar.f422722d, false, 4, null), 0, 8, null));
            }
        }
        SurfaceTexture surfaceTexture = this.f309550i;
        if (surfaceTexture != null) {
            b("showVideoView same restart setSurfaceTexture return");
            if (o.b(w0Var.f379985i.getSurfaceTexture(), surfaceTexture)) {
                return;
            }
            w0Var.f379985i.setSurfaceTexture(surfaceTexture);
            return;
        }
        b("showVideoView");
        p pVar2 = this.f309549h;
        if (pVar2 != null) {
            boolean zB = o.b(pVar2.f422719a, getAnchorSdkUserId());
            LivePreviewView livePreviewView = this.f309547f;
            if (zB) {
                TextureView cameraView = livePreviewView.getCameraView();
                if (cameraView != null) {
                    this.f309551m = cameraView.getSurfaceTextureListener();
                    SurfaceTexture surfaceTexture2 = cameraView.getSurfaceTexture();
                    if (surfaceTexture2 != null) {
                        b("showVideoView setSurfaceTexture: " + surfaceTexture2 + " userId: " + pVar2.f422719a);
                        cameraView.setSurfaceTextureListener(new y72.p("FinderLiveMicPreviewWidget_Ori", false));
                        this.f309550i = surfaceTexture2;
                        Bitmap bitmap = cameraView.getBitmap();
                        w0Var.f379985i.setSurfaceTexture(surfaceTexture2);
                        ViewParent parent = cameraView.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(cameraView);
                            viewGroup.addView(cameraView);
                            a(viewGroup, bitmap);
                        }
                        FrameLayout frameLayout = w0Var.f379986j;
                        TextureView textureView = w0Var.f379985i;
                        frameLayout.removeView(textureView);
                        frameLayout.addView(textureView);
                        textureView.getViewTreeObserver().addOnPreDrawListener(new e(this, surfaceTexture2));
                        return;
                    }
                    return;
                }
                return;
            }
            String str = pVar2.f422719a;
            TRTCVideoRatioLayout tRTCVideoRatioLayout = livePreviewView.renderRatioLayout;
            if (str == null) {
                str = "";
            }
            TXCloudVideoView videoView = tRTCVideoRatioLayout.a(str, 0).getVideoView();
            if (videoView == null || videoView.getVideoView() == null) {
                return;
            }
            this.f309551m = videoView.getVideoView().getSurfaceTextureListener();
            TextureView videoView2 = videoView.getVideoView();
            Bitmap bitmap2 = videoView2.getBitmap();
            SurfaceTexture surfaceTexture3 = videoView2.getSurfaceTexture();
            if (surfaceTexture3 != null) {
                b("showVideoView setSurfaceTexture: " + surfaceTexture3 + " userId: " + pVar2.f422719a);
                videoView2.setSurfaceTextureListener(new y72.p("FinderLiveMicPreviewWidget_Ori", false));
                this.f309550i = surfaceTexture3;
                w0Var.f379985i.setSurfaceTexture(surfaceTexture3);
                videoView.removeVideoView();
                videoView.addVideoView(videoView2);
                a(videoView, bitmap2);
            }
            FrameLayout frameLayout2 = w0Var.f379986j;
            TextureView textureView2 = w0Var.f379985i;
            frameLayout2.removeView(textureView2);
            w0Var.f379986j.addView(textureView2);
        }
    }

    public final int getMicType() {
        return this.f309545d;
    }

    public final n92.c getPluginAbility() {
        return this.f309546e;
    }

    public final LivePreviewView getPreviewView() {
        return this.f309547f;
    }

    public final void setCorner(int i16) {
        this.f309548g.f379977a.setRadius(i16);
    }
}
