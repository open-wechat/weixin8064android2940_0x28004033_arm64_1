package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class LongVideoFullScreenView extends RelativeLayout implements View.OnClickListener, com.tencent.mm.pluginsdk.ui.h1, View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, com.tencent.mm.pluginsdk.ui.j1 {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f156617p1 = 0;
    public String A;
    public boolean B;
    public int C;
    public int D;
    public volatile boolean E;
    public volatile int F;
    public volatile boolean G;
    public volatile boolean H;
    public volatile boolean I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f156618J;
    public volatile boolean K;
    public volatile boolean L;
    public long M;
    public int N;
    public int P;
    public int Q;
    public int R;
    public int S;
    public long T;
    public long U;
    public int V;
    public final View.OnClickListener W;

    /* renamed from: d, reason: collision with root package name */
    public final Context f156619d;

    /* renamed from: e, reason: collision with root package name */
    public final GestureDetector f156620e;

    /* renamed from: f, reason: collision with root package name */
    public View f156621f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f156622g;

    /* renamed from: h, reason: collision with root package name */
    public View f156623h;

    /* renamed from: i, reason: collision with root package name */
    public View f156624i;

    /* renamed from: l1, reason: collision with root package name */
    public final Runnable f156625l1;

    /* renamed from: m, reason: collision with root package name */
    public AdLandingVideoWrapper f156626m;

    /* renamed from: n, reason: collision with root package name */
    public VideoPlayerSeekBar f156627n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f156628o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f156629p;

    /* renamed from: p0, reason: collision with root package name */
    public final oq3.e f156630p0;

    /* renamed from: q, reason: collision with root package name */
    public View f156631q;

    /* renamed from: r, reason: collision with root package name */
    public int f156632r;

    /* renamed from: s, reason: collision with root package name */
    public int f156633s;

    /* renamed from: t, reason: collision with root package name */
    public int f156634t;

    /* renamed from: u, reason: collision with root package name */
    public int f156635u;

    /* renamed from: v, reason: collision with root package name */
    public String f156636v;

    /* renamed from: w, reason: collision with root package name */
    public int f156637w;

    /* renamed from: x, reason: collision with root package name */
    public int f156638x;

    /* renamed from: x0, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.ui.listener.a f156639x0;

    /* renamed from: y, reason: collision with root package name */
    public boolean f156640y;

    /* renamed from: y0, reason: collision with root package name */
    public final Runnable f156641y0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f156642z;

    public LongVideoFullScreenView(Context context) {
        super(context);
        this.f156621f = null;
        this.E = false;
        this.F = 0;
        this.G = true;
        this.H = false;
        this.I = true;
        this.f156618J = false;
        this.K = true;
        this.L = false;
        this.M = 0L;
        this.N = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0L;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        j5 j5Var = new j5(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.W = j5Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        k5 k5Var = new k5(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.f156630p0 = k5Var;
        this.f156641y0 = new l5(this);
        this.f156625l1 = new m5(this);
        this.f156619d = context;
        this.f156620e = new GestureDetector(this);
    }

    public static /* synthetic */ void a(LongVideoFullScreenView longVideoFullScreenView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        longVideoFullScreenView.setFocus(z16);
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public static /* synthetic */ VideoPlayerSeekBar b(LongVideoFullScreenView longVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        VideoPlayerSeekBar videoPlayerSeekBar = longVideoFullScreenView.f156627n;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return videoPlayerSeekBar;
    }

    public static /* synthetic */ AdLandingVideoWrapper d(LongVideoFullScreenView longVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        AdLandingVideoWrapper adLandingVideoWrapper = longVideoFullScreenView.f156626m;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return adLandingVideoWrapper;
    }

    public static /* synthetic */ void e(LongVideoFullScreenView longVideoFullScreenView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        longVideoFullScreenView.z(z16);
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public static /* synthetic */ int f(LongVideoFullScreenView longVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        int i16 = longVideoFullScreenView.f156637w;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return i16;
    }

    private void setFocus(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setFocus", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            if (z16) {
                com.tencent.mm.plugin.sns.ui.listener.a aVar = this.f156639x0;
                if (aVar != null) {
                    ((VideoFullScreenActivity) aVar).M6(true);
                }
                this.f156627n.setVisibility(0);
                this.f156629p.setVisibility(0);
                this.f156628o.setVisibility(0);
                g(this.f156641y0);
            } else {
                this.I = false;
                this.f156627n.setVisibility(4);
                this.f156629p.setVisibility(8);
                this.f156628o.setVisibility(8);
                com.tencent.mm.sdk.platformtools.x3.l(this.f156641y0);
                com.tencent.mm.plugin.sns.ui.listener.a aVar2 = this.f156639x0;
                if (aVar2 != null) {
                    ((VideoFullScreenActivity) aVar2).M6(false);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setFocus", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.R++;
            this.f156626m.m();
            this.f156626m.e();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.E = true;
        this.U = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "mediaId = " + str2 + ", start loading", null);
        SnsMethodCalculate.markEndTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", "online play error, %s", str3);
        this.H = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, 18);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.j1
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onLoopCompletion", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            int currPosSec = this.f156626m.getCurrPosSec();
            if (currPosSec >= this.f156638x) {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "onLoopCompletion, currPosSec is " + currPosSec, null);
                this.R = this.R + 1;
                this.f156626m.a(0.0d, true);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onLoopCompletion", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void g(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
            com.tencent.mm.sdk.platformtools.x3.i(runnable, 4000L);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.E = false;
        this.F = 0;
        i();
        com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "mediaId = " + str2 + ", end loading", null);
        SnsMethodCalculate.markEndTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("calcVideoLoadingTime", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        if (this.U != 0) {
            this.V = (int) (this.V + (System.currentTimeMillis() - this.U));
            this.U = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("calcVideoLoadingTime", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("closeVoice", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.f156629p.setImageDrawable(is4.a.i(this.f156619d, R.raw.icon_volume_off));
            this.f156626m.setMute(true);
            this.f156640y = true;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("closeVoice", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.x3.l(this.f156625l1);
            View view = this.f156631q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "onVideoPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "onVideoPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z(true);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public Intent l() {
        SnsMethodCalculate.markStartTimeMs("createLongVideoIntent", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        Intent intent = new Intent();
        try {
            if (this.f156626m.isPlaying() && this.M != 0) {
                this.T += System.currentTimeMillis() - this.M;
                this.M = 0L;
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "playTimeInterval update", null);
            }
            intent.putExtra("KComponentVideoType", this.f156635u);
            intent.putExtra("KComponentCid", this.f156636v);
            intent.putExtra("KComponentCurrentTime", this.f156626m.getCurrPosSec());
            intent.putExtra("KComponentVoiceType", this.f156640y);
            intent.putExtra("KComponentProgressType", this.f156626m.isPlaying());
            intent.putExtra("KComponentClickPlayControlCount", this.N);
            intent.putExtra("KComponentDoubleClickCount", this.P);
            intent.putExtra("KComponentClickVoiceControlCount", this.Q);
            intent.putExtra("KComponentPlayCompletedCount", this.R);
            intent.putExtra("KComponentPlayCount", this.S);
            intent.putExtra("KComponentPlayTimeInterval", this.T);
            intent.putExtra("KComponentIsWaiting", this.E);
            intent.putExtra("KComponentSeekTimeDueWaiting", this.F);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("createLongVideoIntent", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return intent;
    }

    public final void m() {
        Context context = this.f156619d;
        SnsMethodCalculate.markStartTimeMs("initLandScapeParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            ViewParent parent = this.f156627n.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f156627n);
            }
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g((Activity) context);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f156623h.getLayoutParams();
            layoutParams.leftMargin = is4.a.b(context, 64);
            layoutParams.rightMargin = is4.a.b(context, 64);
            ((RelativeLayout.LayoutParams) this.f156624i.getLayoutParams()).rightMargin = is4.a.b(context, 20);
            ((RelativeLayout.LayoutParams) this.f156628o.getLayoutParams()).rightMargin = is4.a.b(context, 20);
            ((ViewGroup) this.f156623h).addView(this.f156627n, new RelativeLayout.LayoutParams(this.f156633s - is4.a.b(context, x61.b0.CTRL_INDEX), -2));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initLandScapeParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        AdLandingVideoWrapper adLandingVideoWrapper;
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.H = false;
        if (this.f156638x <= 0 && (adLandingVideoWrapper = this.f156626m) != null) {
            this.f156638x = adLandingVideoWrapper.getVideoDurationSec();
        }
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void o() {
        Context context = this.f156619d;
        SnsMethodCalculate.markStartTimeMs("initLongVideoComponents", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.f156623h = this.f156621f.findViewById(R.id.ate);
            this.f156624i = this.f156621f.findViewById(R.id.h5t);
            VideoPlayerSeekBar videoPlayerSeekBar = (VideoPlayerSeekBar) this.f156621f.findViewById(R.id.lbl);
            this.f156627n = videoPlayerSeekBar;
            videoPlayerSeekBar.setVisibility(0);
            this.f156627n.setOnPlayButtonClickListener(this.W);
            this.f156627n.setIplaySeekCallback(this.f156630p0);
            ImageView imageView = (ImageView) findViewById(R.id.f43219n55);
            this.f156628o = imageView;
            imageView.setVisibility(0);
            this.f156628o.setOnClickListener(this);
            ImageView imageView2 = (ImageView) findViewById(R.id.n56);
            this.f156629p = imageView2;
            imageView2.setVisibility(0);
            this.f156629p.setOnClickListener(this);
            View viewFindViewById = this.f156621f.findViewById(R.id.kqc);
            this.f156631q = viewFindViewById;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "initLongVideoComponents", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "initLongVideoComponents", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewParent parent = this.f156627n.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f156627n);
            }
            this.f156626m.setVideoFooterView(this.f156627n);
            if (context.getResources().getConfiguration().orientation == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "ORIENTATION_LANDSCAPE", null);
                m();
            } else if (context.getResources().getConfiguration().orientation == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "ORIENTATION_PORTRAIT", null);
                q();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initLongVideoComponents", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            if (view.getId() == R.id.n56) {
                this.Q++;
                setFocus(true);
                if (this.f156640y) {
                    w();
                } else {
                    j();
                }
            } else if (view.getId() == R.id.f43219n55) {
                com.tencent.mm.sdk.platformtools.x3.l(this.f156625l1);
                View view2 = this.f156631q;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((Activity) this.f156619d).finish();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        super.onConfigurationChanged(configuration);
        try {
            int i16 = configuration.orientation;
            if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "ORIENTATION_LANDSCAPE", null);
                m();
            } else if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "ORIENTATION_PORTRAIT", null);
                q();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "onDoubleTap", null);
            if (!this.H) {
                this.P++;
            }
            g(this.f156641y0);
            if (this.f156626m.isPlaying()) {
                x();
            } else {
                if (this.f156640y) {
                    j();
                } else {
                    w();
                }
                y();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "onSingleTapConfirmed", null);
            if (this.I) {
                this.I = false;
                setFocus(false);
            } else {
                this.I = true;
                setFocus(true);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector gestureDetector = this.f156620e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        return zOnTouchEvent;
    }

    public final void p() {
        Context context = this.f156619d;
        SnsMethodCalculate.markStartTimeMs("initLongVideoPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.bt5, (ViewGroup) this, true);
            this.f156621f = viewInflate;
            this.f156622g = (FrameLayout) viewInflate.findViewById(R.id.oxs);
            AdLandingVideoWrapper adLandingVideoWrapper = new AdLandingVideoWrapper(context, null);
            this.f156626m = adLandingVideoWrapper;
            this.f156622g.addView(adLandingVideoWrapper);
            this.f156626m.setIMMVideoViewCallback(this);
            this.f156626m.setFullScreen(true);
            this.f156626m.i(false, this.A, 0);
            this.f156626m.setClickable(true);
            this.f156626m.setOnTouchListener(this);
            this.f156626m.setLoop(true);
            this.f156626m.setLoopCompletionCallback(this);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initLongVideoPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void q() {
        Context context = this.f156619d;
        SnsMethodCalculate.markStartTimeMs("initPortraitParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            ViewParent parent = this.f156627n.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f156627n);
            }
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g((Activity) context);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f156623h.getLayoutParams();
            layoutParams.leftMargin = is4.a.b(context, 0);
            layoutParams.rightMargin = is4.a.b(context, 0);
            ((RelativeLayout.LayoutParams) this.f156624i.getLayoutParams()).rightMargin = is4.a.b(context, 10);
            ((RelativeLayout.LayoutParams) this.f156628o.getLayoutParams()).rightMargin = is4.a.b(context, 10);
            ((ViewGroup) this.f156623h).addView(this.f156627n, new RelativeLayout.LayoutParams(this.f156632r - is4.a.b(context, 74), -2));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initPortraitParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void r(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("initScreenParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            if (i17 >= i16) {
                this.f156632r = i16;
                this.f156633s = i17;
            } else {
                this.f156633s = i16;
                this.f156632r = i17;
            }
            this.f156634t = is4.a.b(this.f156619d, 32);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initScreenParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void s() {
        SnsMethodCalculate.markStartTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            p();
            o();
            SnsMethodCalculate.markStartTimeMs("initLongVideoPlayStatus", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            try {
                if (this.f156640y) {
                    j();
                } else {
                    w();
                }
                y();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("initLongVideoPlayStatus", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            setFocus(true);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void setProgressBarStatusListener(com.tencent.mm.plugin.sns.ui.listener.a aVar) {
        SnsMethodCalculate.markStartTimeMs("setProgressBarStatusListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.f156639x0 = aVar;
        SnsMethodCalculate.markEndTimeMs("setProgressBarStatusListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void t(int i16, String str, int i17, int i18, boolean z16, boolean z17, String str2, String str3, boolean z18, int i19, int i26) {
        SnsMethodCalculate.markStartTimeMs("initVideoViewParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.G = true;
            this.K = true;
            this.f156635u = i16;
            this.f156636v = str;
            this.f156637w = i17;
            this.f156638x = i18;
            this.f156640y = z16;
            this.f156642z = z17;
            this.A = str3;
            this.B = z18;
            this.C = i19;
            this.D = i26;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initVideoViewParams", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void u() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.f156626m.m();
            com.tencent.mm.sdk.platformtools.x3.l(this.f156641y0);
            com.tencent.mm.sdk.platformtools.x3.l(this.f156625l1);
            i();
            pw3.d0.a("landing_page_video_comp_loading_time", String.valueOf(this.V), 2, 0, "");
            this.f156626m.c();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void v() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            if (!this.K && !this.f156626m.isPlaying() && this.L) {
                y();
                this.L = false;
            }
            this.K = false;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public void w() {
        SnsMethodCalculate.markStartTimeMs("openVoice", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.f156629p.setImageDrawable(is4.a.i(this.f156619d, R.raw.icon_volume_on));
            this.f156626m.setMute(false);
            this.f156640y = false;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void x() {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.x3.h(new i5(this));
            if (this.M != 0) {
                this.T += System.currentTimeMillis() - this.M;
                this.M = 0L;
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "playTimeInterval update", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void y() {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "starting play, downFailed=" + this.H, null);
            if (this.H) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", "last download fail ,try again", null);
                    VideoPlayerSeekBar videoPlayerSeekBar = this.f156627n;
                    if (videoPlayerSeekBar != null && videoPlayerSeekBar.getParent() != null) {
                        ((ViewGroup) this.f156627n.getParent()).removeView(this.f156627n);
                    }
                    this.f156626m.setFullScreen(true);
                    this.f156626m.i(false, this.A, 0);
                    if (this.f156619d.getResources().getConfiguration().orientation == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "ORIENTATION_LANDSCAPE", null);
                        m();
                    } else if (this.f156619d.getResources().getConfiguration().orientation == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "ORIENTATION_PORTRAIT", null);
                        q();
                    }
                    this.f156626m.a(0.0d, true);
                    this.f156626m.l();
                    SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                    return;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
                }
            }
            com.tencent.mm.sdk.platformtools.x3.h(new h5(this));
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public final void z(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        try {
            this.f156627n.setIsPlay(z16);
            this.f156627n.getPlayBtn().getLayoutParams().width = this.f156634t;
            this.f156627n.getPlayBtn().getLayoutParams().height = this.f156634t;
            Context context = this.f156619d;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "startPlay", null);
                this.f156627n.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_on));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "pausePlay", null);
                this.f156627n.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_off));
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
    }

    public LongVideoFullScreenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156621f = null;
        this.E = false;
        this.F = 0;
        this.G = true;
        this.H = false;
        this.I = true;
        this.f156618J = false;
        this.K = true;
        this.L = false;
        this.M = 0L;
        this.N = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0L;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        j5 j5Var = new j5(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.W = j5Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        k5 k5Var = new k5(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.f156630p0 = k5Var;
        this.f156641y0 = new l5(this);
        this.f156625l1 = new m5(this);
        this.f156619d = context;
        this.f156620e = new GestureDetector(this);
    }

    public LongVideoFullScreenView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156621f = null;
        this.E = false;
        this.F = 0;
        this.G = true;
        this.H = false;
        this.I = true;
        this.f156618J = false;
        this.K = true;
        this.L = false;
        this.M = 0L;
        this.N = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0L;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        j5 j5Var = new j5(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.W = j5Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        k5 k5Var = new k5(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
        this.f156630p0 = k5Var;
        this.f156641y0 = new l5(this);
        this.f156625l1 = new m5(this);
        this.f156619d = context;
        this.f156620e = new GestureDetector(this);
    }
}
