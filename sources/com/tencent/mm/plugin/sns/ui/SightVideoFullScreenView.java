package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class SightVideoFullScreenView extends RelativeLayout implements View.OnClickListener, View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f156910x0 = 0;
    public volatile boolean A;
    public volatile boolean B;
    public int C;
    public String D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f156911J;
    public final View.OnClickListener K;
    public final oq3.e L;
    public com.tencent.mm.plugin.sns.ui.listener.a M;
    public long N;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public long U;
    public e9 V;
    public final Runnable W;

    /* renamed from: d, reason: collision with root package name */
    public View f156912d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f156913e;

    /* renamed from: f, reason: collision with root package name */
    public View f156914f;

    /* renamed from: g, reason: collision with root package name */
    public View f156915g;

    /* renamed from: h, reason: collision with root package name */
    public OfflineVideoView f156916h;

    /* renamed from: i, reason: collision with root package name */
    public VideoPlayerSeekBar f156917i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f156918m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f156919n;

    /* renamed from: o, reason: collision with root package name */
    public View f156920o;

    /* renamed from: p, reason: collision with root package name */
    public int f156921p;

    /* renamed from: p0, reason: collision with root package name */
    public final Runnable f156922p0;

    /* renamed from: q, reason: collision with root package name */
    public int f156923q;

    /* renamed from: r, reason: collision with root package name */
    public int f156924r;

    /* renamed from: s, reason: collision with root package name */
    public final Context f156925s;

    /* renamed from: t, reason: collision with root package name */
    public String f156926t;

    /* renamed from: u, reason: collision with root package name */
    public final GestureDetector f156927u;

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f156928v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f156929w;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f156930x;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f156931y;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f156932z;

    public SightVideoFullScreenView(Context context) {
        super(context);
        this.f156912d = null;
        this.f156928v = false;
        this.f156929w = false;
        this.f156930x = true;
        this.f156931y = true;
        this.f156932z = false;
        this.A = true;
        this.B = false;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        a9 a9Var = new a9(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.K = a9Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        b9 b9Var = new b9(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.L = b9Var;
        this.N = 0L;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0L;
        this.W = new c9(this);
        this.f156922p0 = new d9(this);
        this.f156925s = context;
        this.f156927u = new GestureDetector(this);
    }

    public static /* synthetic */ OfflineVideoView b(SightVideoFullScreenView sightVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        OfflineVideoView offlineVideoView = sightVideoFullScreenView.f156916h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return offlineVideoView;
    }

    public static void c(SightVideoFullScreenView sightVideoFullScreenView, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        sightVideoFullScreenView.getClass();
        SnsMethodCalculate.markStartTimeMs("updateProgressBarSeek", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.x3.h(new x8(sightVideoFullScreenView, i16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateProgressBarSeek", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public static /* synthetic */ void d(SightVideoFullScreenView sightVideoFullScreenView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        sightVideoFullScreenView.A(z16);
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public static /* synthetic */ View e(SightVideoFullScreenView sightVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        View view = sightVideoFullScreenView.f156920o;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return view;
    }

    public static /* synthetic */ void f(SightVideoFullScreenView sightVideoFullScreenView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        sightVideoFullScreenView.setFocus(z16);
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public static /* synthetic */ int g(SightVideoFullScreenView sightVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        int i16 = sightVideoFullScreenView.E;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return i16;
    }

    public static /* synthetic */ VideoPlayerSeekBar h(SightVideoFullScreenView sightVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        VideoPlayerSeekBar videoPlayerSeekBar = sightVideoFullScreenView.f156917i;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return videoPlayerSeekBar;
    }

    public static /* synthetic */ boolean i(SightVideoFullScreenView sightVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        boolean z16 = sightVideoFullScreenView.H;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return z16;
    }

    public static void j(SightVideoFullScreenView sightVideoFullScreenView) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        sightVideoFullScreenView.getClass();
        SnsMethodCalculate.markStartTimeMs("initsightVideoThumbImage", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            String strL = mx3.t0.l("adId", sightVideoFullScreenView.I);
            if (com.tencent.mm.vfs.w6.k(strL)) {
                sightVideoFullScreenView.f156916h.e(strL);
            } else {
                mx3.t0.b("adId", sightVideoFullScreenView.I, false, 1000000001, 0, new u8(sightVideoFullScreenView));
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initsightVideoThumbImage", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    private void setFocus(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            if (z16) {
                com.tencent.mm.plugin.sns.ui.listener.a aVar = this.M;
                if (aVar != null) {
                    ((VideoFullScreenActivity) aVar).M6(true);
                }
                this.f156917i.setVisibility(0);
                this.f156919n.setVisibility(0);
                this.f156918m.setVisibility(0);
                k(this.W);
            } else {
                this.f156931y = false;
                this.f156917i.setVisibility(4);
                this.f156919n.setVisibility(8);
                this.f156918m.setVisibility(8);
                com.tencent.mm.sdk.platformtools.x3.l(this.W);
                com.tencent.mm.plugin.sns.ui.listener.a aVar2 = this.M;
                if (aVar2 != null) {
                    ((VideoFullScreenActivity) aVar2).M6(false);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void A(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            this.f156917i.setIsPlay(z16);
            this.f156917i.getPlayBtn().getLayoutParams().width = this.f156924r;
            this.f156917i.getPlayBtn().getLayoutParams().height = this.f156924r;
            Context context = this.f156925s;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "startPlay", null);
                this.f156917i.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_on));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "pausePlay", null);
                this.f156917i.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_off));
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void a() {
        Context context;
        AudioManager audioManager;
        SnsMethodCalculate.markStartTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            context = this.f156925s;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", "abandonAudioFocus has something wrong!", null);
        }
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", "context is null", null);
            SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            return;
        }
        if (this.V != null && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
            audioManager.abandonAudioFocus(this.V);
            this.V = null;
        }
        SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void k(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
            com.tencent.mm.sdk.platformtools.x3.i(runnable, 4000L);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void l() {
        SnsMethodCalculate.markStartTimeMs("closeVoice", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            this.f156919n.setImageDrawable(is4.a.i(this.f156925s, R.raw.icon_volume_off));
            this.f156916h.setMute(true);
            this.G = true;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("closeVoice", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public Intent m() {
        SnsMethodCalculate.markStartTimeMs("createSightVideoIntent", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        Intent intent = new Intent();
        try {
            if (this.f156916h.h() && this.N != 0) {
                this.U += System.currentTimeMillis() - this.N;
                this.N = 0L;
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "playTimeInterval update", null);
            }
            intent.putExtra("KComponentVideoType", this.C);
            intent.putExtra("KComponentCid", this.D);
            intent.putExtra("KComponentCurrentTime", this.f156916h.getCurrentPositionMs());
            intent.putExtra("KComponentVoiceType", this.G);
            intent.putExtra("KComponentProgressType", this.f156916h.h());
            intent.putExtra("KComponentClickPlayControlCount", this.P);
            intent.putExtra("KComponentDoubleClickCount", this.Q);
            intent.putExtra("KComponentClickVoiceControlCount", this.R);
            intent.putExtra("KComponentPlayCompletedCount", this.S);
            intent.putExtra("KComponentPlayCount", this.T);
            intent.putExtra("KComponentPlayTimeInterval", this.U);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("createSightVideoIntent", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return intent;
    }

    public final void n() {
        Context context = this.f156925s;
        SnsMethodCalculate.markStartTimeMs("initLandScapeParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g((Activity) context);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f156914f.getLayoutParams();
            layoutParams.leftMargin = is4.a.b(context, 64);
            layoutParams.rightMargin = is4.a.b(context, 64);
            ((RelativeLayout.LayoutParams) this.f156915g.getLayoutParams()).rightMargin = is4.a.b(context, 20);
            ((RelativeLayout.LayoutParams) this.f156918m.getLayoutParams()).rightMargin = is4.a.b(context, 20);
            ((RelativeLayout.LayoutParams) this.f156917i.getLayoutParams()).width = this.f156923q - is4.a.b(context, x61.b0.CTRL_INDEX);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initLandScapeParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void o() {
        Context context = this.f156925s;
        SnsMethodCalculate.markStartTimeMs("initPortraitParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g((Activity) context);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f156914f.getLayoutParams();
            layoutParams.leftMargin = is4.a.b(context, 0);
            layoutParams.rightMargin = is4.a.b(context, 0);
            ((RelativeLayout.LayoutParams) this.f156915g.getLayoutParams()).rightMargin = is4.a.b(context, 10);
            ((RelativeLayout.LayoutParams) this.f156918m.getLayoutParams()).rightMargin = is4.a.b(context, 10);
            ((RelativeLayout.LayoutParams) this.f156917i.getLayoutParams()).width = this.f156921p - is4.a.b(context, 74);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initPortraitParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            if (view.getId() == R.id.n56) {
                this.R++;
                setFocus(true);
                if (this.G) {
                    w();
                } else {
                    l();
                }
            } else if (view.getId() == R.id.f43219n55) {
                com.tencent.mm.sdk.platformtools.x3.l(this.f156922p0);
                View view2 = this.f156920o;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((Activity) this.f156925s).finish();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        super.onConfigurationChanged(configuration);
        try {
            int i16 = configuration.orientation;
            if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "ORIENTATION_LANDSCAPE", null);
                n();
            } else if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "ORIENTATION_PORTRAIT", null);
                o();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "onDoubleTap", null);
            this.Q++;
            k(this.W);
            if (this.f156916h.h()) {
                y();
            } else {
                if (this.G) {
                    l();
                } else {
                    w();
                }
                z();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "onSingleTapConfirmed", null);
            if (this.f156931y) {
                this.f156931y = false;
                setFocus(false);
            } else {
                this.f156931y = true;
                setFocus(true);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector gestureDetector = this.f156927u;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        return zOnTouchEvent;
    }

    public void p(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("initScreenParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            if (i17 >= i16) {
                this.f156921p = i16;
                this.f156923q = i17;
            } else {
                this.f156923q = i16;
                this.f156921p = i17;
            }
            this.f156924r = is4.a.b(this.f156925s, 32);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initScreenParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void q() {
        Context context = this.f156925s;
        SnsMethodCalculate.markStartTimeMs("initSightVideoComponents", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.cns, (ViewGroup) this, true);
            this.f156912d = viewInflate;
            this.f156913e = (FrameLayout) viewInflate.findViewById(R.id.oxs);
            this.f156914f = this.f156912d.findViewById(R.id.ate);
            this.f156915g = this.f156912d.findViewById(R.id.h5t);
            this.f156917i = (VideoPlayerSeekBar) this.f156912d.findViewById(R.id.lbl);
            OfflineVideoView offlineVideoView = new OfflineVideoView(context, null);
            this.f156916h = offlineVideoView;
            offlineVideoView.setClickable(true);
            this.f156916h.setOnTouchListener(this);
            this.f156916h.setSource(2);
            this.f156913e.addView(this.f156916h);
            this.f156917i.setVisibility(0);
            this.f156917i.setOnPlayButtonClickListener(this.K);
            this.f156917i.setIplaySeekCallback(this.L);
            ImageView imageView = (ImageView) findViewById(R.id.f43219n55);
            this.f156918m = imageView;
            imageView.setVisibility(0);
            this.f156918m.setOnClickListener(this);
            ImageView imageView2 = (ImageView) findViewById(R.id.n56);
            this.f156919n = imageView2;
            imageView2.setVisibility(0);
            this.f156919n.setOnClickListener(this);
            View viewFindViewById = this.f156912d.findViewById(R.id.kqc);
            this.f156920o = viewFindViewById;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "initSightVideoComponents", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView", "initSightVideoComponents", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (context.getResources().getConfiguration().orientation == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "ORIENTATION_LANDSCAPE", null);
                n();
            } else if (context.getResources().getConfiguration().orientation == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "ORIENTATION_PORTRAIT", null);
                o();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initSightVideoComponents", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void r() {
        SnsMethodCalculate.markStartTimeMs("initVideoStatus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            int videoTotalTime = this.f156917i.getVideoTotalTime();
            int i16 = this.F;
            if (videoTotalTime != i16 / 1000) {
                this.f156917i.setVideoTotalTime(i16 / 1000);
            }
            this.f156917i.a(this.E / 1000);
            A(this.H);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initVideoStatus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void s() {
        SnsMethodCalculate.markStartTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            q();
            r();
            SnsMethodCalculate.markStartTimeMs("initSightVideoPlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            try {
                this.f156916h.setVideoCallback(new w8(this));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("initSightVideoPlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            this.f156916h.q();
            setFocus(true);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initVideoView", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void setProgressBarStatusListener(com.tencent.mm.plugin.sns.ui.listener.a aVar) {
        SnsMethodCalculate.markStartTimeMs("setProgressBarStatusListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.M = aVar;
        SnsMethodCalculate.markEndTimeMs("setProgressBarStatusListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void t(int i16, String str, int i17, int i18, boolean z16, boolean z17, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("initVideoViewParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            this.f156930x = true;
            this.A = true;
            this.C = i16;
            this.D = str;
            this.E = i17;
            this.F = i18;
            this.G = z16;
            this.H = z17;
            this.I = str2;
            this.f156911J = str3;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initVideoViewParams", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void u() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            a();
            com.tencent.mm.sdk.platformtools.x3.l(this.W);
            com.tencent.mm.sdk.platformtools.x3.l(this.f156922p0);
            this.f156916h.i();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void v() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            if (this.A) {
                x();
            } else if (!this.f156916h.h() && this.B) {
                z();
                this.B = false;
            }
            this.A = false;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void w() {
        SnsMethodCalculate.markStartTimeMs("openVoice", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            this.f156919n.setImageDrawable(is4.a.i(this.f156925s, R.raw.icon_volume_on));
            this.f156916h.setMute(false);
            this.G = false;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void x() {
        Context context;
        SnsMethodCalculate.markStartTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
            context = this.f156925s;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", "requestAudioFocus has something wrong!", null);
        }
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", "context is null", null);
            SnsMethodCalculate.markEndTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            return;
        }
        if (this.V == null) {
            this.V = new e9(this);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                int iRequestAudioFocus = audioManager.requestAudioFocus(this.V, 3, 2);
                if (iRequestAudioFocus == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "requestAudioFocus successfully!", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "requestAudioFocus is not granted. value = " + iRequestAudioFocus, null);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public final void y() {
        SnsMethodCalculate.markStartTimeMs("sightVideoPausePlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        com.tencent.mm.sdk.platformtools.x3.h(new z8(this));
        if (this.N != 0) {
            this.U += System.currentTimeMillis() - this.N;
            this.N = 0L;
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "playTimeInterval update", null);
        }
        SnsMethodCalculate.markEndTimeMs("sightVideoPausePlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public void z() {
        SnsMethodCalculate.markStartTimeMs("sightVideoStartPlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        try {
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        if (this.f156928v) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", "last download fail, try again", null);
            this.f156916h.q();
            SnsMethodCalculate.markEndTimeMs("sightVideoStartPlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            return;
        }
        if (!this.f156929w && !TextUtils.isEmpty(this.f156926t)) {
            this.f156916h.j(this.f156926t);
            this.f156929w = true;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new y8(this));
        this.N = System.currentTimeMillis();
        this.T++;
        SnsMethodCalculate.markEndTimeMs("sightVideoStartPlay", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
    }

    public SightVideoFullScreenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156912d = null;
        this.f156928v = false;
        this.f156929w = false;
        this.f156930x = true;
        this.f156931y = true;
        this.f156932z = false;
        this.A = true;
        this.B = false;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        a9 a9Var = new a9(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.K = a9Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        b9 b9Var = new b9(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.L = b9Var;
        this.N = 0L;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0L;
        this.W = new c9(this);
        this.f156922p0 = new d9(this);
        this.f156925s = context;
        this.f156927u = new GestureDetector(this);
    }

    public SightVideoFullScreenView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156912d = null;
        this.f156928v = false;
        this.f156929w = false;
        this.f156930x = true;
        this.f156931y = true;
        this.f156932z = false;
        this.A = true;
        this.B = false;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        a9 a9Var = new a9(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.K = a9Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        b9 b9Var = new b9(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
        this.L = b9Var;
        this.N = 0L;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0L;
        this.W = new c9(this);
        this.f156922p0 = new d9(this);
        this.f156925s = context;
        this.f156927u = new GestureDetector(this);
    }
}
