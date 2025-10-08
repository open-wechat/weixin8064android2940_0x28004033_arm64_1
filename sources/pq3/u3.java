package pq3;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.wj;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class u3 {

    /* renamed from: l, reason: collision with root package name */
    public static final m3 f330078l = new m3(null);

    /* renamed from: a, reason: collision with root package name */
    public HeroSeekBarView f330079a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f330080b;

    /* renamed from: c, reason: collision with root package name */
    public View f330081c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f330082d;

    /* renamed from: e, reason: collision with root package name */
    public Activity f330083e;

    /* renamed from: f, reason: collision with root package name */
    public OnlineVideoView f330084f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f330085g;

    /* renamed from: h, reason: collision with root package name */
    public q84 f330086h;

    /* renamed from: i, reason: collision with root package name */
    public int f330087i;

    /* renamed from: j, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f330088j = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: k, reason: collision with root package name */
    public final n3 f330089k = new n3(this);

    public static final /* synthetic */ HeroSeekBarView a(u3 u3Var) {
        SnsMethodCalculate.markStartTimeMs("access$getSeekBarView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        HeroSeekBarView heroSeekBarView = u3Var.f330079a;
        SnsMethodCalculate.markEndTimeMs("access$getSeekBarView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        return heroSeekBarView;
    }

    public final void b(Configuration configuration) {
        s84 s84Var;
        HeroSeekBarView heroSeekBarView;
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (configuration != null && configuration.orientation == 2) {
            SnsMethodCalculate.markStartTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            OnlineVideoView onlineVideoView = this.f330084f;
            View videoContainer = onlineVideoView != null ? onlineVideoView.getVideoContainer() : null;
            if (videoContainer == null) {
                SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            } else {
                wj.d(videoContainer, 0);
                wj.e(videoContainer, 0);
                videoContainer.requestLayout();
                HeroSeekBarView heroSeekBarView2 = this.f330079a;
                if (heroSeekBarView2 == null) {
                    SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                } else {
                    int iH = is4.a.h(this.f330083e, R.dimen.ajf);
                    heroSeekBarView2.setPadding(iH, heroSeekBarView2.getPaddingTop(), iH, is4.a.h(this.f330083e, R.dimen.ajw));
                    SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                }
            }
        } else {
            if (configuration != null && configuration.orientation == 1) {
                SnsMethodCalculate.markStartTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                q84 q84Var = this.f330086h;
                if (q84Var == null || (s84Var = q84Var.f408109p) == null || s84Var.f409681d <= 0.0f || s84Var.f409682e <= 0.0f || (heroSeekBarView = this.f330079a) == null) {
                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                } else {
                    Activity activity = this.f330083e;
                    WindowManager windowManager = (WindowManager) (activity != null ? activity.getSystemService("window") : null);
                    if (windowManager == null) {
                        SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                    } else {
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                        int i16 = displayMetrics.widthPixels;
                        int i17 = displayMetrics.heightPixels;
                        if (i17 <= 0) {
                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                        } else {
                            int i18 = this.f330087i;
                            int iH2 = is4.a.h(this.f330083e, R.dimen.aii);
                            heroSeekBarView.setPadding(iH2, heroSeekBarView.getPaddingTop(), iH2, heroSeekBarView.getPaddingBottom());
                            ImageView imageView = this.f330080b;
                            if (imageView != null) {
                                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                                layoutParams.height = is4.a.b(this.f330083e, 170) + i18;
                                imageView.setLayoutParams(layoutParams);
                            }
                            int iP = oj.p(this.f330083e);
                            s84 s84Var2 = q84Var.f408109p;
                            float f16 = s84Var2.f409681d;
                            float f17 = s84Var2.f409682e;
                            int i19 = f16 / f17 > ((float) (i16 / i17)) ? (int) ((f17 * i16) / f16) : i17;
                            int i26 = i17 - i19;
                            int i27 = i26 / 2;
                            m3 m3Var = f330078l;
                            int iA = m3Var.a(this.f330083e, this.f330082d, true);
                            int i28 = iA + i18;
                            if (i27 > i28) {
                                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                            } else if (((i26 - iA) - iP) - i18 >= 0) {
                                int i29 = i28 - i27;
                                OnlineVideoView onlineVideoView2 = this.f330084f;
                                View videoContainer2 = onlineVideoView2 != null ? onlineVideoView2.getVideoContainer() : null;
                                if (videoContainer2 == null) {
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                } else {
                                    c(videoContainer2, i29);
                                    SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                }
                            } else {
                                int iA2 = m3Var.a(this.f330083e, false, false);
                                if (!this.f330082d || ((i26 - i18) - iP) - iA2 < 0) {
                                    int iH3 = is4.a.h(this.f330083e, R.dimen.ajw);
                                    int i36 = (i17 - iP) - i19;
                                    if ((i36 - iH3) - i18 > 0) {
                                        int i37 = (i18 + iH3) - i27;
                                        OnlineVideoView onlineVideoView3 = this.f330084f;
                                        View videoContainer3 = onlineVideoView3 != null ? onlineVideoView3.getVideoContainer() : null;
                                        if (videoContainer3 == null) {
                                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                        } else {
                                            c(videoContainer3, i37);
                                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                        }
                                    } else if (i36 > 0) {
                                        int i38 = i36 - i27;
                                        OnlineVideoView onlineVideoView4 = this.f330084f;
                                        View videoContainer4 = onlineVideoView4 != null ? onlineVideoView4.getVideoContainer() : null;
                                        if (videoContainer4 == null) {
                                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                        } else {
                                            c(videoContainer4, i38);
                                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                        }
                                    } else {
                                        OnlineVideoView onlineVideoView5 = this.f330084f;
                                        View videoView = onlineVideoView5 != null ? onlineVideoView5.getVideoView() : null;
                                        if (videoView == null) {
                                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                        } else {
                                            ViewGroup.LayoutParams layoutParams2 = videoView.getLayoutParams();
                                            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                                            layoutParams3.addRule(12);
                                            videoView.setLayoutParams(layoutParams3);
                                            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                        }
                                    }
                                } else {
                                    int i39 = (iA2 + i18) - i27;
                                    OnlineVideoView onlineVideoView6 = this.f330084f;
                                    View videoContainer5 = onlineVideoView6 != null ? onlineVideoView6.getVideoContainer() : null;
                                    if (videoContainer5 == null) {
                                        SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                    } else {
                                        c(videoContainer5, i39);
                                        SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
    }

    public final void c(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("setViewMargin", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (i16 > 0) {
            wj.d(view, i16 * 2);
            view.requestLayout();
        } else {
            wj.e(view, (-i16) * 2);
            view.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setViewMargin", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
    }
}
