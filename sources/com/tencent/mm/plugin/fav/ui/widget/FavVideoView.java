package com.tencent.mm.plugin.fav.ui.widget;

import a12.a1;
import a12.b1;
import a12.c1;
import a12.p0;
import a12.q0;
import a12.r0;
import a12.s0;
import a12.t0;
import a12.u0;
import a12.v0;
import a12.w0;
import a12.y0;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.ShowVideoUI$$m;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.vfs.w6;
import eo.h;
import gb0.z0;
import hb0.m0;
import ie0.a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import lh3.i;
import mh3.q;
import mu0.r;
import n90.e;
import oh3.t1;
import rg0.j1;
import ul.n;
import vz1.g4;
import wv.j;
import xv.y;

/* loaded from: classes3.dex */
public class FavVideoView extends RelativeLayout implements r3, View.OnClickListener {
    public MMPinProgressBtn A;
    public String B;
    public int C;
    public int D;
    public b1 E;
    public c1 F;
    public RelativeLayout G;
    public boolean H;
    public final e4 I;

    /* renamed from: J */
    public final e4 f95880J;
    public boolean K;
    public final a1 L;

    /* renamed from: d */
    public final String f95881d;

    /* renamed from: e */
    public final q3 f95882e;

    /* renamed from: f */
    public ImageView f95883f;

    /* renamed from: g */
    public w3 f95884g;

    /* renamed from: h */
    public TextView f95885h;

    /* renamed from: i */
    public LinearLayout f95886i;

    /* renamed from: m */
    public View f95887m;

    /* renamed from: n */
    public ImageView f95888n;

    /* renamed from: o */
    public VideoPlayerSeekBar f95889o;

    /* renamed from: p */
    public RelativeLayout f95890p;

    /* renamed from: q */
    public String f95891q;

    /* renamed from: r */
    public boolean f95892r;

    /* renamed from: s */
    public boolean f95893s;

    /* renamed from: t */
    public int f95894t;

    /* renamed from: u */
    public boolean f95895u;

    /* renamed from: v */
    public int f95896v;

    /* renamed from: w */
    public boolean f95897w;

    /* renamed from: x */
    public boolean f95898x;

    /* renamed from: y */
    public boolean f95899y;

    /* renamed from: z */
    public ProgressBar f95900z;

    public FavVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    public void a() {
        if (!this.f95897w) {
            m2.j(this.f95881d, "handleSingleClck isPrepared:false", null);
        } else if (this.f95898x) {
            c();
        } else {
            k();
        }
    }

    public final void b() {
        boolean zK = oj.k(getContext());
        int iJ = oj.j(getContext());
        m2.j(this.f95881d, "%d handleVerticalUI image gallery ui isNavBarVisibility %b navBarHeight %d footerMargin %d", Integer.valueOf(hashCode()), Boolean.valueOf(zK), Integer.valueOf(iJ), Integer.valueOf(this.D));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f95887m.getLayoutParams());
        layoutParams.addRule(12);
        if (!zK) {
            iJ = 0;
        }
        layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, iJ + this.D);
        this.f95890p.setLayoutParams(layoutParams);
    }

    public void c() {
        m2.j(this.f95881d, "hide video tool bar", null);
        View view = this.f95887m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "hideVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "hideVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f95888n.setVisibility(8);
        this.f95898x = false;
        c1 c1Var = this.F;
        if (c1Var != null) {
            ((ShowVideoUI$$m) c1Var).a(false);
        }
    }

    public boolean d() {
        w3 w3Var = this.f95884g;
        if (w3Var == null) {
            return false;
        }
        return ((VideoPlayerTextureView) w3Var).isPlaying();
    }

    public void e() {
        a1 a1Var = this.L;
        String str = this.f95881d;
        m2.j(str, "VideoPlay:   onDestroy()", null);
        this.K = false;
        this.I.d();
        e4 e4Var = this.f95880J;
        e4Var.d();
        this.f95889o.a(0);
        setVideoStateIv(true);
        e4Var.d();
        try {
            ((j) ((y) n0.c(y.class))).fa(a1Var);
            ((t1) ((i) ((q) n0.c(q.class))).Ia()).d1(a1Var);
            ((o) ((g4) n0.c(g4.class))).Ma().y0(a1Var);
            ((VideoPlayerTextureView) this.f95884g).stop();
        } catch (Throwable th6) {
            m2.e(str, "onDestroy() %s %s", th6.getClass().getSimpleName(), th6.getMessage());
        }
    }

    public void f() {
        Object[] objArr = {Boolean.valueOf(this.f95899y)};
        String str = this.f95881d;
        m2.j(str, "VideoPlay:   onResume() isStartAfterPrepared:%s", objArr);
        t1 t1Var = (t1) ((i) ((q) n0.c(q.class))).Ia();
        a1 a1Var = this.L;
        t1Var.x0(a1Var);
        ((o) ((g4) n0.c(g4.class))).Ma().C1(a1Var);
        ((j) ((y) n0.c(y.class))).aa(a1Var);
        if (this.f95892r) {
            return;
        }
        boolean zK0 = x8.K0(this.f95891q);
        q3 q3Var = this.f95882e;
        if (zK0 || !w6.k(this.f95891q)) {
            m2.j(str, "VideoPlay: fullPath is  null, show error, toggleVideo()", null);
            q3Var.post(new u0(this, false));
        } else {
            m2.j(str, "VideoPlay: fullPath is not null,exist,  toggleVideo()", null);
            q3Var.post(new p0(this));
            g(this.f95891q);
        }
    }

    public void g(String str) {
        String str2 = this.f95881d;
        m2.j(str2, "VideoPlay: prepareVideo", null);
        if (x8.K0(str)) {
            m2.e(str2, "VideoPlay: %d prepare video but filepath is null.", Integer.valueOf(hashCode()));
            return;
        }
        w3 w3Var = this.f95884g;
        if (w3Var != null) {
            if (w3Var instanceof VideoPlayerTextureView) {
                ((VideoPlayerTextureView) w3Var).setNeedResetExtractor(j1.u().d().o(y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, false));
            }
            View view = (View) this.f95884g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "prepareVideo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "prepareVideo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = (View) this.f95884g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "prepareVideo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            a.f(view2, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "prepareVideo", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            this.f95883f.setVisibility(0);
            this.f95884g.setVideoPath(str);
        }
        if (((Integer) j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0)).intValue() == 1) {
            TextView textView = this.f95885h;
            ((e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
            textView.setText(com.tencent.mm.plugin.sight.base.e.d(str));
            this.f95885h.setVisibility(0);
        }
    }

    public int getPalyPosition() {
        return this.f95884g.getCurrentPosition();
    }

    public View getRoot() {
        return this.G;
    }

    public View getVideoView() {
        return (View) this.f95884g;
    }

    public void h() {
        i(this.f95889o.getmPosition());
        this.I.c(500L, 500L);
        setVideoStateIv(false);
        if (this.f95898x) {
            this.f95880J.c(4000L, 4000L);
        }
    }

    public void i(int i16) {
        m2.j(this.f95881d, "VideoPlay: seek second is %d", Integer.valueOf(i16));
        this.f95884g.f(i16 * 1000);
    }

    public void j(String str, boolean z16, String str2) {
        this.f95891q = str;
        if (z16) {
            this.f95882e.post(new y0(this));
            this.B = str2;
        }
    }

    public void k() {
        m2.j(this.f95881d, "show video tool bar", null);
        View view = this.f95887m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "showVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "showVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.H) {
            this.f95888n.setVisibility(0);
        }
        this.f95898x = true;
        this.f95880J.c(4000L, 4000L);
        c1 c1Var = this.F;
        if (c1Var != null) {
            ((ShowVideoUI$$m) c1Var).a(true);
        }
    }

    public final void l() {
        this.K = true;
        this.f95882e.post(new u0(this, true));
        this.f95895u = ((VideoPlayerTextureView) this.f95884g).start();
        int duration = this.f95884g.getDuration() / 1000;
        this.I.c(500L, 500L);
        setVideoStateIv(false);
        m2.j(this.f95881d, "VideoPlay: startPlay(),duration is %d", Integer.valueOf(duration));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.kwj) {
            Object[] objArr = {Boolean.valueOf(this.K), Boolean.valueOf(d())};
            String str = this.f95881d;
            m2.j(str, "toggle video hasCalledStartPlay:%s isPlaying:%s", objArr);
            if (!this.K) {
                l();
            } else if (d()) {
                if (((VideoPlayerTextureView) this.f95884g).isPlaying()) {
                    m2.j(str, "VideoPlay: pausePlay()", null);
                    ((VideoPlayerTextureView) this.f95884g).pause();
                }
                this.I.d();
                setVideoStateIv(true);
                this.f95880J.d();
            } else {
                h();
            }
        }
        a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        m2.j(this.f95881d, "%d on completion", Integer.valueOf(hashCode()));
        if (h.b(18) || !this.f95893s) {
            i(0);
            return;
        }
        w3 w3Var = this.f95884g;
        if (w3Var != null) {
            w3Var.stop();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        Object[] objArr = {Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(this.f95893s)};
        String str = this.f95881d;
        m2.e(str, "VideoPlay: %d on play video error what %d extra %d. isMMVideoPlayer[%b]", objArr);
        if (this.f95895u) {
            onCompletion();
            return;
        }
        this.f95894t = i17;
        String f164603m = this.f95884g.getF164603m();
        ((VideoPlayerTextureView) this.f95884g).stop();
        this.f95892r = true;
        u0 u0Var = new u0(this, false);
        q3 q3Var = this.f95882e;
        q3Var.post(u0Var);
        if (this.f95894t == -1) {
            int i18 = this.C + 1;
            this.C = i18;
            if (i18 <= 3) {
                x3.h(new v0(this));
                return;
            }
        }
        if (x8.K0(f164603m) || !w6.k(f164603m)) {
            return;
        }
        m2.e(str, "VideoPlay: start third player to play", null);
        q3Var.post(new w0(this, f164603m));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        this.f95894t = 0;
        this.f95897w = true;
        if (this.f95899y) {
            l();
        } else {
            k();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }

    public void setCallback(b1 b1Var) {
        this.E = b1Var;
    }

    public void setFooterMargin(int i16) {
        this.D = i16;
        b();
    }

    public void setSeekbarVisibilityCallback(c1 c1Var) {
        this.F = c1Var;
    }

    public void setShowCloseBtn(boolean z16) {
        this.H = z16;
        ImageView imageView = this.f95888n;
        if (imageView != null) {
            imageView.setVisibility(z16 ? 0 : 8);
        }
    }

    public void setStartAfterPrepared(boolean z16) {
        this.f95899y = z16;
    }

    public void setThumbView(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!w6.k(str)) {
            this.f95883f.setImageResource(R.drawable.c02);
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f95881d;
        Bitmap bitmapA = null;
        if (zIsEmpty) {
            m2.e(str2, "getByCache err :%s", str);
        } else {
            bitmapA = (Bitmap) n.a(n.b("local_cdn_img_cache"), str, null);
        }
        if (bitmapA == null) {
            bitmapA = com.tencent.mm.sdk.platformtools.j.a(str, 1.0f);
            if (TextUtils.isEmpty(str)) {
                m2.e(str2, "push err :%s", str);
            } else {
                n.c("local_cdn_img_cache", str, bitmapA);
            }
        }
        this.f95883f.setImageBitmap(bitmapA);
    }

    public void setVideoData(String str) {
        this.f95891q = str;
    }

    public void setVideoScaleType(k1 k1Var) {
        w3 w3Var = this.f95884g;
        if (w3Var != null) {
            if (w3Var instanceof VideoPlayerTextureView) {
                ((VideoPlayerTextureView) w3Var).setScaleType(k1Var);
            } else if (w3Var instanceof VideoTextureView) {
                ((VideoTextureView) w3Var).setScaleType(k1Var);
            }
        }
    }

    public void setVideoStateIv(boolean z16) {
        try {
            this.f95889o.setIsPlay(!z16);
        } catch (Exception e16) {
            m2.e(this.f95881d, "set video state iv error : " + e16.toString(), null);
        }
    }

    public FavVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        String str = "MicroMsg.FavVideoView@" + hashCode();
        this.f95881d = str;
        this.f95882e = new q3(Looper.getMainLooper());
        this.f95892r = false;
        this.f95893s = false;
        this.f95894t = 0;
        this.f95895u = false;
        this.f95896v = 0;
        this.f95897w = false;
        this.f95898x = false;
        this.f95899y = true;
        this.B = "";
        this.C = 0;
        this.D = 0;
        this.H = true;
        this.I = new e4(new q0(this), true);
        this.f95880J = new e4(new r0(this), false);
        s0 s0Var = new s0(this);
        this.K = false;
        this.L = new a1(this, null);
        LayoutInflater.from(context).inflate(R.layout.ac8, this);
        this.f95883f = (ImageView) findViewById(R.id.p0l);
        this.G = (RelativeLayout) findViewById(R.id.h88);
        ((TextView) findViewById(R.id.oyr)).setVisibility(8);
        this.A = (MMPinProgressBtn) findViewById(R.id.p01);
        this.f95900z = (ProgressBar) findViewById(R.id.ozc);
        this.f95886i = (LinearLayout) findViewById(R.id.du_);
        this.f95888n = (ImageView) findViewById(R.id.oy5);
        this.f95890p = (RelativeLayout) findViewById(R.id.cna);
        this.f95887m = findViewById(R.id.oz2);
        this.f95889o = (VideoPlayerSeekBar) findViewById(R.id.ozz);
        this.f95885h = (TextView) findViewById(R.id.p0r);
        ((z0) ((m0) n0.c(m0.class))).getClass();
        r.da();
        this.f95893s = true;
        VideoPlayerTextureView videoPlayerTextureView = new VideoPlayerTextureView(context, null);
        this.f95884g = videoPlayerTextureView;
        m2.j(str, "ui init view. videoView:%s %s", videoPlayerTextureView, Integer.valueOf(videoPlayerTextureView.hashCode()));
        this.f95884g.setVideoCallback(this);
        c();
        setVideoStateIv(true);
        this.f95889o.setIplaySeekCallback(s0Var);
        this.f95889o.setPlayBtnOnClickListener(this);
        this.f95888n.setOnClickListener(new t0(this));
        this.f95889o.setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.G.addView((View) this.f95884g, layoutParams);
        b();
    }
}
