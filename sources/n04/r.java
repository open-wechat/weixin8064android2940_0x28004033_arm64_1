package n04;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.blur.mask.BlurMaskBackgroundView;
import com.tencent.mm.ui.blur.mask.BlurMaskView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.InsectLinearLayout;
import com.tencent.mm.ui.wj;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import pw3.x0;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class r implements e {

    /* renamed from: a, reason: collision with root package name */
    public FrameLayout f308033a;

    /* renamed from: b, reason: collision with root package name */
    public ExpandableHeroSeekBarView f308034b;

    /* renamed from: d, reason: collision with root package name */
    public Activity f308036d;

    /* renamed from: e, reason: collision with root package name */
    public OnlineVideoView f308037e;

    /* renamed from: f, reason: collision with root package name */
    public w3 f308038f;

    /* renamed from: g, reason: collision with root package name */
    public q84 f308039g;

    /* renamed from: k, reason: collision with root package name */
    public BlurMaskView f308043k;

    /* renamed from: l, reason: collision with root package name */
    public BlurMaskBackgroundView f308044l;

    /* renamed from: m, reason: collision with root package name */
    public BlurMaskView f308045m;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f308035c = true;

    /* renamed from: h, reason: collision with root package name */
    public int f308040h = -1;

    /* renamed from: i, reason: collision with root package name */
    public final q3 f308041i = new q3(Looper.getMainLooper());

    /* renamed from: j, reason: collision with root package name */
    public final h f308042j = new h(this);

    public static final /* synthetic */ OnlineVideoView d(r rVar) {
        SnsMethodCalculate.markStartTimeMs("access$getOnlineView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        OnlineVideoView onlineVideoView = rVar.f308037e;
        SnsMethodCalculate.markEndTimeMs("access$getOnlineView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        return onlineVideoView;
    }

    public static final /* synthetic */ ExpandableHeroSeekBarView e(r rVar) {
        SnsMethodCalculate.markStartTimeMs("access$getSeekBarView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        ExpandableHeroSeekBarView expandableHeroSeekBarView = rVar.f308034b;
        SnsMethodCalculate.markEndTimeMs("access$getSeekBarView$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        return expandableHeroSeekBarView;
    }

    @Override // n04.f
    public int a() {
        SnsMethodCalculate.markStartTimeMs("getVideoMoveMargin", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        SnsMethodCalculate.markEndTimeMs("getVideoMoveMargin", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        return 0;
    }

    @Override // n04.f
    public void b(Activity context, ViewStub stub, OnlineVideoView onlineView, q84 q84Var) throws Resources.NotFoundException {
        BlurMaskBackgroundView blurMaskBackgroundView;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(stub, "stub");
        kotlin.jvm.internal.o.g(onlineView, "onlineView");
        this.f308039g = q84Var;
        this.f308037e = onlineView;
        this.f308036d = context;
        KeyEvent.Callback videoView = onlineView.getVideoView();
        this.f308038f = videoView instanceof w3 ? (w3) videoView : null;
        stub.setLayoutResource(R.layout.ecf);
        stub.inflate();
        SnsMethodCalculate.markStartTimeMs("initControlBar", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        Activity activity = this.f308036d;
        if (activity == null) {
            SnsMethodCalculate.markEndTimeMs("initControlBar", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        } else {
            this.f308033a = (FrameLayout) activity.findViewById(R.id.txg);
            InsectLinearLayout insectLinearLayout = (InsectLinearLayout) activity.findViewById(R.id.t_i);
            if (insectLinearLayout != null) {
                insectLinearLayout.setInsectCallback(new i(this));
            }
            ExpandableHeroSeekBarView expandableHeroSeekBarView = (ExpandableHeroSeekBarView) activity.findViewById(R.id.ncv);
            this.f308034b = expandableHeroSeekBarView;
            if (expandableHeroSeekBarView == null) {
                SnsMethodCalculate.markEndTimeMs("initControlBar", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            } else {
                TextView textView = (TextView) activity.findViewById(R.id.t8s);
                TextView textView2 = (TextView) activity.findViewById(R.id.t8t);
                ExpandableHeroSeekBarView expandableHeroSeekBarView2 = this.f308034b;
                kotlin.jvm.internal.o.d(expandableHeroSeekBarView2);
                SuspendableHeroSeekBarView mediaControlBar = expandableHeroSeekBarView2.getMediaControlBar();
                mediaControlBar.setIndCurrentTimeTv(textView);
                mediaControlBar.setIndTotalTimeTv(textView2);
                mediaControlBar.setVisibleChangeListener(new j(this));
                ExpandableHeroSeekBarView expandableHeroSeekBarView3 = this.f308034b;
                if (expandableHeroSeekBarView3 != null) {
                    expandableHeroSeekBarView3.setExpandStatusChangeListener(new k(this));
                }
                OnlineVideoView onlineVideoView = this.f308037e;
                HeroSeekBarView.h(mediaControlBar, onlineVideoView != null ? onlineVideoView.getVideoSpeedRatio() : 1.0f, false, 2, null);
                mediaControlBar.setVideoSpeedChangeListener(new l(this));
                mediaControlBar.setHeroSeekBarChangeListener(new m(mediaControlBar, this));
                OnlineVideoView onlineVideoView2 = this.f308037e;
                if (onlineVideoView2 != null) {
                    onlineVideoView2.setSeekBarHelperCallback(new n(mediaControlBar, this));
                }
                mediaControlBar.setTotalTimeMs((this.f308039g != null ? fi5.d.b(r10.R) : 0) * 1000);
                mediaControlBar.setVideoPlayDurationProvider(new o(this));
                mediaControlBar.f();
                kotlin.jvm.internal.o.d(this.f308038f);
                mediaControlBar.setEnableDrag(!TextUtils.isEmpty(r10.getF164603m()));
                SnsMethodCalculate.markEndTimeMs("initControlBar", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            }
        }
        ExpandableHeroSeekBarView expandableHeroSeekBarView4 = this.f308034b;
        kotlin.jvm.internal.o.d(expandableHeroSeekBarView4);
        SnsMethodCalculate.markStartTimeMs("initPlayStatus", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        SuspendableHeroSeekBarView mediaControlBar2 = expandableHeroSeekBarView4.getMediaControlBar();
        mediaControlBar2.l(onlineView.t());
        mediaControlBar2.setVideoPlayStatusListener(new p(new WeakReference(onlineView)));
        onlineView.setVideoCallback(new q(new WeakReference(mediaControlBar2), onlineView));
        SnsMethodCalculate.markEndTimeMs("initPlayStatus", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        SnsMethodCalculate.markStartTimeMs("initBarExpandStatus", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        Activity activity2 = this.f308036d;
        this.f308043k = activity2 != null ? (BlurMaskView) activity2.findViewById(R.id.f43688u41) : null;
        Activity activity3 = this.f308036d;
        this.f308044l = activity3 != null ? (BlurMaskBackgroundView) activity3.findViewById(R.id.u4m) : null;
        Activity activity4 = this.f308036d;
        this.f308045m = activity4 != null ? (BlurMaskView) activity4.findViewById(R.id.u47) : null;
        if (this.f308043k != null && (blurMaskBackgroundView = this.f308044l) != null) {
            blurMaskBackgroundView.setCacheEnabled(true);
            BlurMaskView blurMaskView = this.f308043k;
            kotlin.jvm.internal.o.d(blurMaskView);
            blurMaskView.setBlurBackground(this.f308044l);
            BlurMaskView blurMaskView2 = this.f308043k;
            kotlin.jvm.internal.o.d(blurMaskView2);
            blurMaskView2.setOverlayColor(0);
            BlurMaskView blurMaskView3 = this.f308043k;
            kotlin.jvm.internal.o.d(blurMaskView3);
            blurMaskView3.setBlurEnabled(true);
            BlurMaskView blurMaskView4 = this.f308045m;
            if (blurMaskView4 != null) {
                blurMaskView4.setBlurBackground(this.f308044l);
                BlurMaskView blurMaskView5 = this.f308045m;
                kotlin.jvm.internal.o.d(blurMaskView5);
                blurMaskView5.setBlurEnabled(true);
            }
        }
        q84 q84Var2 = this.f308039g;
        int iB = (q84Var2 != null ? fi5.d.b(q84Var2.R) : 0) * 1000;
        SnsMethodCalculate.markStartTimeMs("getSnsVideoExpandSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_expand_seekbar_duration, 15000);
        m2.j("MicroMsg.SnsVideoConfig", "getSnsVideoExpandSeekBarDurationMs: " + iSa, null);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoExpandSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
        this.f308035c = x0.i0() || iB >= iSa;
        ExpandableHeroSeekBarView expandableHeroSeekBarView5 = this.f308034b;
        if (expandableHeroSeekBarView5 != null) {
            expandableHeroSeekBarView5.d(this.f308035c, false);
        }
        ExpandableHeroSeekBarView expandableHeroSeekBarView6 = this.f308034b;
        if (expandableHeroSeekBarView6 != null) {
            expandableHeroSeekBarView6.setBarVisible(iB != 0);
        }
        SnsMethodCalculate.markEndTimeMs("initBarExpandStatus", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
    }

    @Override // n04.f
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeSeekBarVisible", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f308034b;
        if (expandableHeroSeekBarView != null) {
            expandableHeroSeekBarView.setBarVisible(i16 == 0);
        }
        SnsMethodCalculate.markEndTimeMs("changeSeekBarVisible", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
    }

    @Override // n04.f
    public void destroy() {
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f308034b;
        if (expandableHeroSeekBarView != null) {
            SuspendableHeroSeekBarView mediaControlBar = expandableHeroSeekBarView.getMediaControlBar();
            mediaControlBar.isSeekBarActive = false;
            de5.c cVar = mediaControlBar.hideTask;
            if (cVar != null) {
                cVar.cancel(false);
            }
            q2 q2Var = expandableHeroSeekBarView.f180672r;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
        }
        this.f308037e = null;
        this.f308036d = null;
        this.f308034b = null;
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
    }

    public final void f(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("setViewMargin", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        if (i16 > 0) {
            wj.d(view, i16 * 2);
            view.requestLayout();
        } else {
            wj.e(view, (-i16) * 2);
            view.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setViewMargin", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
    }

    @Override // n04.f
    public void onConfigurationChanged(Configuration configuration) {
        s84 s84Var;
        FrameLayout frameLayout;
        Activity activity;
        WindowManager windowManager;
        FrameLayout frameLayout2;
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        boolean z16 = configuration != null && configuration.orientation == 2;
        z04.e eVar = z04.e.f440989a;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            OnlineVideoView onlineVideoView = this.f308037e;
            View videoContainer = onlineVideoView != null ? onlineVideoView.getVideoContainer() : null;
            if (videoContainer == null) {
                SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            } else {
                wj.d(videoContainer, 0);
                wj.e(videoContainer, 0);
                videoContainer.requestLayout();
                Activity activity2 = this.f308036d;
                if (activity2 == null || (frameLayout2 = this.f308033a) == null) {
                    SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                } else {
                    int iH = is4.a.h(activity2, R.dimen.ajf);
                    int i16 = eVar.a(activity2).right;
                    frameLayout2.setPadding(iH, frameLayout2.getPaddingTop(), i16 > 0 ? i16 + iH : iH, 0);
                    SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                }
            }
        } else {
            if (configuration != null && configuration.orientation == 1) {
                SnsMethodCalculate.markStartTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                q84 q84Var = this.f308039g;
                if (q84Var == null || (s84Var = q84Var.f408109p) == null || s84Var.f409681d <= 0.0f || s84Var.f409682e <= 0.0f || (frameLayout = this.f308033a) == null || (activity = this.f308036d) == null || (windowManager = (WindowManager) activity.getSystemService("window")) == null) {
                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                } else {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                    int iH2 = is4.a.h(activity, R.dimen.aih);
                    int i17 = displayMetrics.widthPixels;
                    int i18 = displayMetrics.heightPixels;
                    if (i18 <= 0) {
                        SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                    } else {
                        int i19 = this.f308040h;
                        int iH3 = is4.a.h(activity, R.dimen.aii);
                        if (eVar.a(activity).bottom == 0) {
                            iH2 = is4.a.h(activity, R.dimen.ail);
                        }
                        frameLayout.setPadding(iH3, frameLayout.getPaddingTop(), iH3, iH2);
                        int iP = oj.p(activity);
                        s84 s84Var2 = q84Var.f408109p;
                        float f16 = s84Var2.f409681d;
                        float f17 = s84Var2.f409682e;
                        int i26 = f16 / f17 > ((float) (i17 / i18)) ? (int) ((f17 * i17) / f16) : i18;
                        int i27 = i18 - i26;
                        int i28 = i27 / 2;
                        SnsMethodCalculate.markStartTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                        int iH4 = is4.a.h(activity, R.dimen.f36506cn) + is4.a.b(activity, 14) + is4.a.h(activity, R.dimen.f36462bl) + is4.a.h(activity, R.dimen.f36506cn) + is4.a.h(activity, R.dimen.f36518cz);
                        SnsMethodCalculate.markEndTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                        int i29 = iH4 + i19;
                        if (i28 > i29) {
                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                        } else if (((i27 - iH4) - iP) - i19 >= 0) {
                            int i36 = i29 - i28;
                            OnlineVideoView onlineVideoView2 = this.f308037e;
                            View videoContainer2 = onlineVideoView2 != null ? onlineVideoView2.getVideoContainer() : null;
                            if (videoContainer2 == null) {
                                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                            } else {
                                f(videoContainer2, i36);
                                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                            }
                        } else {
                            int iH5 = is4.a.h(this.f308036d, R.dimen.ajw);
                            int i37 = (i18 - iP) - i26;
                            if ((i37 - iH5) - i19 > 0) {
                                int i38 = (i19 + iH5) - i28;
                                OnlineVideoView onlineVideoView3 = this.f308037e;
                                View videoContainer3 = onlineVideoView3 != null ? onlineVideoView3.getVideoContainer() : null;
                                if (videoContainer3 == null) {
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                                } else {
                                    f(videoContainer3, i38);
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                                }
                            } else if (i37 > 0) {
                                int i39 = i37 - i28;
                                OnlineVideoView onlineVideoView4 = this.f308037e;
                                View videoContainer4 = onlineVideoView4 != null ? onlineVideoView4.getVideoContainer() : null;
                                if (videoContainer4 == null) {
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                                } else {
                                    f(videoContainer4, i39);
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                                }
                            } else {
                                OnlineVideoView onlineVideoView5 = this.f308037e;
                                View videoView = onlineVideoView5 != null ? onlineVideoView5.getVideoView() : null;
                                if (videoView == null) {
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                                } else {
                                    ViewGroup.LayoutParams layoutParams = videoView.getLayoutParams();
                                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                                    layoutParams2.addRule(12);
                                    videoView.setLayoutParams(layoutParams2);
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                                }
                            }
                        }
                    }
                }
            }
        }
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f308034b;
        if (expandableHeroSeekBarView != null) {
            expandableHeroSeekBarView.a();
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
    }

    @Override // n04.f
    public void onTouchExplorationStateChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onTouchExplorationStateChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f308034b;
        if (expandableHeroSeekBarView != null) {
            expandableHeroSeekBarView.isAccessibilityEnable = z16;
            if (z16) {
                q2 q2Var = expandableHeroSeekBarView.f180672r;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                expandableHeroSeekBarView.d(true, true);
            } else {
                expandableHeroSeekBarView.d(expandableHeroSeekBarView.f180676v, true);
                expandableHeroSeekBarView.a();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onTouchExplorationStateChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
    }
}
