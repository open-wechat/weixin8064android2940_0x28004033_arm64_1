package com.tencent.mm.plugin.sight.decode.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.py;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.pluginsdk.ui.tools.i8;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.s3;
import com.tencent.mm.pluginsdk.ui.tools.t3;
import com.tencent.mm.pluginsdk.ui.tools.u3;
import com.tencent.mm.pluginsdk.ui.tools.v3;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nt0.g;
import nt0.i;
import nt3.b;
import oq3.a0;
import oq3.d;
import oq3.s;
import oq3.t;
import oq3.u;
import oq3.v;
import oq3.y;
import oq3.z;
import rg0.j1;

/* loaded from: classes4.dex */
public class VideoPlayView extends RelativeLayout implements g, w3 {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public boolean B;
    public long C;
    public final Animation D;
    public final Animation E;
    public final Runnable F;
    public int G;

    /* renamed from: d, reason: collision with root package name */
    public int f152755d;

    /* renamed from: e, reason: collision with root package name */
    public int f152756e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f152757f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f152758g;

    /* renamed from: h, reason: collision with root package name */
    public a0 f152759h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f152760i;

    /* renamed from: m, reason: collision with root package name */
    public w3 f152761m;

    /* renamed from: n, reason: collision with root package name */
    public d f152762n;

    /* renamed from: o, reason: collision with root package name */
    public double f152763o;

    /* renamed from: p, reason: collision with root package name */
    public View f152764p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f152765q;

    /* renamed from: r, reason: collision with root package name */
    public String f152766r;

    /* renamed from: s, reason: collision with root package name */
    public final q3 f152767s;

    /* renamed from: t, reason: collision with root package name */
    public View f152768t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f152769u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f152770v;

    /* renamed from: w, reason: collision with root package name */
    public String f152771w;

    /* renamed from: x, reason: collision with root package name */
    public int f152772x;

    /* renamed from: y, reason: collision with root package name */
    public int f152773y;

    /* renamed from: z, reason: collision with root package name */
    public int f152774z;

    public VideoPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f152755d = km.f31538e;
        this.f152756e = 240;
        this.f152757f = true;
        this.f152761m = null;
        this.f152763o = 0.0d;
        this.f152766r = "";
        this.f152767s = new q3();
        this.f152770v = true;
        this.f152772x = 0;
        this.f152773y = 0;
        this.f152774z = 0;
        this.A = false;
        this.B = false;
        this.C = 0L;
        this.D = new AlphaAnimation(1.0f, 0.0f);
        this.E = new AlphaAnimation(0.0f, 1.0f);
        this.F = new v(this);
        this.G = 0;
        d();
    }

    @Override // nt0.g
    public void M5() {
    }

    @Override // nt0.g
    public void P0() {
    }

    @Override // nt0.g
    public void W3() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) {
        f(d16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean b(Context context, boolean z16) {
        return this.f152761m.b(context, z16);
    }

    public void c() {
        Object obj = this.f152762n;
        if (obj != null) {
            View view = (View) obj;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "hideBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "hideBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f152768t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "hideBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "hideBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f152769u.setVisibility(8);
        View view3 = this.f152764p;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "hideBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "hideBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // nt0.g
    public void c3() {
    }

    public final void d() {
        this.D.setDuration(200L);
        this.E.setDuration(200L);
        View.inflate(getContext(), R.layout.d3l, this);
        this.f152768t = findViewById(R.id.kwk);
        ImageView imageView = (ImageView) findViewById(R.id.jgc);
        this.f152769u = imageView;
        imageView.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        this.f152758g = (ProgressBar) findViewById(R.id.lc6);
        this.f152760i = (ViewGroup) findViewById(R.id.oy7);
        w3 w3VarA = i8.a(getContext());
        this.f152761m = w3VarA;
        w3VarA.setLoop(false);
        this.f152760i.addView((View) this.f152761m, 0, new RelativeLayout.LayoutParams(-1, -1));
        TextView textView = (TextView) findViewById(R.id.mva);
        this.f152765q = textView;
        this.f152764p = textView;
        this.f152761m.setVideoCallback(new s(this));
        w3 w3Var = this.f152761m;
        if (w3Var instanceof VideoSightView) {
            ((VideoSightView) w3Var).setEnableConfigChanged(false);
        }
        setOnTouchListener(new t(this));
        c();
        ((View) this.f152761m).post(new u(this));
    }

    public final void e(int i16) {
        this.f152763o = i16 >= 0 ? i16 : this.f152761m.getLastProgresstime();
        m2.j("MicroMsg.VideoPlayView", "pause play " + this.f152763o + " lastTime: " + i16 + " last " + this.f152761m.getLastProgresstime(), null);
        this.f152761m.pause();
        this.f152767s.post(new y(this));
        a0 a0Var = this.f152759h;
        if (a0Var != null) {
            SnsMethodCalculate.markStartTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
            int i17 = VideoAdPlayerUI.U;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            VideoAdPlayerUI videoAdPlayerUI = ((py) a0Var).f160307a;
            i iVar = videoAdPlayerUI.f157929e;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            iVar.a();
            b bVar = VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i;
            int i18 = bVar.f314649c;
            long j16 = VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314653g;
            boolean z16 = x8.f182599a;
            bVar.f314649c = i18 + ((int) (SystemClock.elapsedRealtime() - j16));
            VideoAdPlayerUI.L6(videoAdPlayerUI, false);
            SnsMethodCalculate.markEndTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        this.f152761m.f(d16);
        this.f152762n.a((int) d16);
    }

    public final void g() {
        View view = (View) this.f152762n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "showBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "showBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f152768t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "showBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "showBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f152770v) {
            this.f152769u.setVisibility(0);
        }
        if ((this.G == 2 || x8.K0(this.f152766r)) ? false : true) {
            View view3 = this.f152764p;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "tryShowMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView", "tryShowMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q3 q3Var = this.f152767s;
        Runnable runnable = this.F;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 3000L);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        return this.f152761m.getCurrentPosition();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        int i16 = this.f152772x;
        return i16 == 0 ? this.f152761m.getDuration() : i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        return Math.max(this.f152763o, this.f152761m.getLastProgresstime());
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public long getLastSurfaceUpdateTime() {
        return 0L;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /* renamed from: getVideoPath */
    public String getF164603m() {
        return this.f152771w;
    }

    public final void h(boolean z16) {
        this.f152761m.f(this.f152763o);
        this.f152761m.start();
        m2.j("MicroMsg.VideoPlayView", "startplay get duration " + this.f152772x + " lastPlayProgressTime: " + this.f152763o, null);
        a0 a0Var = this.f152759h;
        if (a0Var != null) {
            SnsMethodCalculate.markStartTimeMs("onStartPlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
            VideoAdPlayerUI videoAdPlayerUI = ((py) a0Var).f160307a;
            if (z16) {
                VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314652f = videoAdPlayerUI.getResources().getConfiguration().orientation == 2 ? 2 : 1;
                b bVar = VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i;
                boolean z17 = x8.f182599a;
                bVar.f314653g = SystemClock.elapsedRealtime();
                VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314651e = 2;
                VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314649c = 0;
            }
            int i16 = VideoAdPlayerUI.U;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            boolean z18 = videoAdPlayerUI.Q;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            if (!z18) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                VideoPlayView videoPlayView = videoAdPlayerUI.f157930f;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                if (((int) videoPlayView.getLastProgresstime()) == 0) {
                    VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314647a++;
                }
            }
            b bVar2 = VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i;
            boolean z19 = x8.f182599a;
            bVar2.f314653g = SystemClock.elapsedRealtime();
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            i iVar = videoAdPlayerUI.f157929e;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            VideoPlayView videoPlayView2 = videoAdPlayerUI.f157930f;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            iVar.c(videoPlayView2);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            int i17 = videoAdPlayerUI.M;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            if (i17 != 0) {
                StringBuilder sb6 = new StringBuilder("1,1,0,");
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                String str = videoAdPlayerUI.N;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                sb6.append(str);
                sb6.append(",");
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                String str2 = videoAdPlayerUI.P;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                sb6.append(str2);
                sb6.append(",");
                sb6.append(x8.i1());
                sb6.append(",");
                SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                String str3 = videoAdPlayerUI.L;
                SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                sb6.append(str3);
                sb6.append(",");
                sb6.append(VideoAdPlayerUI.M6(videoAdPlayerUI));
                com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(13227, sb6.toString(), (int) x8.i1());
                j1.i();
                j1.n().f345592b.g(uVar);
            }
            VideoAdPlayerUI.L6(videoAdPlayerUI, true);
            SnsMethodCalculate.markEndTimeMs("onStartPlay", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
        }
    }

    public final void i(int i16) {
        this.B = true;
        if (this.f152774z == 0 || this.f152773y == 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int i17 = displayMetrics.heightPixels;
            this.f152774z = i17;
            int i18 = displayMetrics.widthPixels;
            this.f152773y = i18;
            if (i17 < i18) {
                this.f152774z = i18;
                this.f152773y = i17;
            }
            m2.j("MicroMsg.VideoPlayView", "getScreen screen_height:" + this.f152774z + " screen_width:" + this.f152773y, null);
        }
        ViewGroup.LayoutParams layoutParams = this.f152760i.getLayoutParams();
        Object obj = this.f152762n;
        RelativeLayout.LayoutParams layoutParams2 = obj == null ? null : (RelativeLayout.LayoutParams) ((View) obj).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        if (i16 == 1) {
            int i19 = this.f152773y;
            layoutParams3.width = i19;
            layoutParams3.height = (int) (((i19 * 1.0d) * this.f152756e) / this.f152755d);
            if (this.f152762n != null) {
                layoutParams2.bottomMargin = j.d(getContext(), 0.0f);
            }
        } else {
            int i26 = this.f152773y;
            layoutParams3.height = i26;
            layoutParams3.width = (int) (((i26 * 1.0d) * this.f152755d) / this.f152756e);
            if (this.f152762n != null) {
                layoutParams2.bottomMargin = j.d(getContext(), 0.0f);
            }
        }
        d dVar = this.f152762n;
        if (dVar != null) {
            dVar.g();
            ((View) this.f152762n).setLayoutParams(layoutParams2);
            if (this.f152762n instanceof AdVideoPlayerLoadingBar) {
                this.f152767s.postDelayed(new z(this), 500L);
            }
        }
        m2.j("MicroMsg.VideoPlayView", "orientation " + i16 + " " + layoutParams3.width + " " + layoutParams3.height, null);
        ((View) this.f152761m).setLayoutParams(layoutParams3);
        w3 w3Var = this.f152761m;
        if (w3Var instanceof com.tencent.mm.plugin.sight.decode.model.a) {
            ((com.tencent.mm.plugin.sight.decode.model.a) w3Var).d(layoutParams3.width, layoutParams3.height);
        }
        layoutParams.height = layoutParams3.height;
        layoutParams.width = layoutParams3.width;
        this.f152760i.setLayoutParams(layoutParams);
        ((View) this.f152761m).requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        return this.f152761m.isPlaying();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
        this.f152761m.onDetach();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        e(-1);
    }

    public void setForceScaleFullScreen(boolean z16) {
    }

    public void setIsDownloading(boolean z16) {
        this.A = z16;
        w3 w3Var = this.f152761m;
        if (w3Var == null || !(w3Var instanceof VideoSightView)) {
            return;
        }
        VideoSightView videoSightView = (VideoSightView) w3Var;
        if (videoSightView.getController() != null) {
            videoSightView.getController().f152713u = !z16;
        }
    }

    public void setLeftButtonOnClickListener(View.OnClickListener onClickListener) {
        this.f152768t.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
        this.f152761m.setLoop(z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSurfaceCallback(u3 u3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
        this.f152761m.setPlayProgressCallback(z16);
    }

    public void setRightButtonOnCliclListener(View.OnClickListener onClickListener) {
        this.f152769u.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
        this.f152761m.setThumb(bitmap);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        this.f152761m.setVideoCallback(r3Var);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        this.f152771w = str;
        m2.j("MicroMsg.VideoPlayView", "videoPath  %s", str);
        this.f152761m.setVideoPath(this.f152771w);
    }

    public void setVideoPlayViewEvent(a0 a0Var) {
        this.f152759h = a0Var;
    }

    public void setVideoTotalTime(int i16) {
        if (this.f152762n.getVideoTotalTime() != i16) {
            this.f152762n.setVideoTotalTime(i16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        h(true);
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        this.f152761m.stop();
    }

    public VideoPlayView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f152755d = km.f31538e;
        this.f152756e = 240;
        this.f152757f = true;
        this.f152761m = null;
        this.f152763o = 0.0d;
        this.f152766r = "";
        this.f152767s = new q3();
        this.f152770v = true;
        this.f152772x = 0;
        this.f152773y = 0;
        this.f152774z = 0;
        this.A = false;
        this.B = false;
        this.C = 0L;
        this.D = new AlphaAnimation(1.0f, 0.0f);
        this.E = new AlphaAnimation(0.0f, 1.0f);
        this.F = new v(this);
        this.G = 0;
        d();
    }
}
