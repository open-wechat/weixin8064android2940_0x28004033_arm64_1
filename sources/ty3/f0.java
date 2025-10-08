package ty3;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.blur.mask.BlurMaskView;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.InsectLinearLayout;
import com.tencent.mm.ui.wj;
import java.util.ArrayList;
import java.util.Collections;
import pq3.m3;
import pq3.u3;
import pw3.x0;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class f0 extends UIComponent implements eq4.d0 {

    /* renamed from: d */
    public FlexibleVideoView f368138d;

    /* renamed from: e */
    public ExpandableHeroSeekBarView f368139e;

    /* renamed from: f */
    public HeroSeekBarView f368140f;

    /* renamed from: g */
    public SnsInfo f368141g;

    /* renamed from: h */
    public final oh5.g f368142h;

    /* renamed from: i */
    public int f368143i;

    /* renamed from: m */
    public long f368144m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f368142h = oh5.h.a(new e0(this));
    }

    public static final /* synthetic */ FlexibleVideoView B3(f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getFlexibleVideoView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        FlexibleVideoView flexibleVideoView = f0Var.f368138d;
        SnsMethodCalculate.markEndTimeMs("access$getFlexibleVideoView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        return flexibleVideoView;
    }

    public final void C3(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("setViewMargin", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        if (i16 > 0) {
            wj.d(view, i16 * 2);
            view.requestLayout();
        } else {
            wj.e(view, (-i16) * 2);
            view.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("setViewMargin", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    public final void a() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        fz3.d dVar = fz3.d.f234378a;
        View view = dVar.r() ? this.f368139e : this.f368140f;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        FlexibleVideoView flexibleVideoView = this.f368138d;
        if (flexibleVideoView != null) {
            wj.d(flexibleVideoView, 0);
        }
        FlexibleVideoView flexibleVideoView2 = this.f368138d;
        if (flexibleVideoView2 != null) {
            wj.e(flexibleVideoView2, 0);
        }
        FlexibleVideoView flexibleVideoView3 = this.f368138d;
        if (flexibleVideoView3 != null) {
            flexibleVideoView3.requestLayout();
        }
        int iH = is4.a.h(getContext(), R.dimen.ajf);
        view.setPadding(iH, view.getPaddingTop(), (!dVar.r() || (i16 = z04.e.f440989a.a(getActivity()).right) <= 0) ? iH : i16 + iH, dVar.r() ? 0 : is4.a.h(getContext(), R.dimen.ajw));
        SnsMethodCalculate.markEndTimeMs("layoutLandScape", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    public final void b() {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        SnsInfo snsInfo = this.f368141g;
        if (snsInfo == null || (timeLine = snsInfo.getTimeLine()) == null) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        if (timeLine.ContentObj.f408750h.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(0);
        s84 s84Var = q84Var.f408109p;
        if (s84Var == null) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        if (s84Var.f409681d <= 0.0f || s84Var.f409682e <= 0.0f) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        fz3.d dVar = fz3.d.f234378a;
        View view = dVar.r() ? this.f368139e : this.f368140f;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        if (windowManager == null) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i16 = displayMetrics.widthPixels;
        int i17 = displayMetrics.heightPixels;
        if (i17 <= 0) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        int i18 = this.f368143i;
        int iH = is4.a.h(getContext(), R.dimen.aii);
        view.setPadding(iH, view.getPaddingTop(), iH, dVar.r() ? z04.e.f440989a.a(getActivity()).bottom == 0 ? is4.a.h(getActivity(), R.dimen.ail) : is4.a.h(getContext(), R.dimen.aii) : view.getPaddingBottom());
        SnsMethodCalculate.markStartTimeMs("getSeekBarBgImg", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        View view2 = (View) ((oh5.n) this.f368142h).getValue();
        SnsMethodCalculate.markEndTimeMs("getSeekBarBgImg", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = is4.a.b(getContext(), 170) + i18;
            view2.setLayoutParams(layoutParams);
        }
        int iP = oj.p(getContext());
        s84 s84Var2 = q84Var.f408109p;
        float f16 = s84Var2.f409681d;
        float f17 = s84Var2.f409682e;
        int i19 = f16 / f17 > ((float) (i16 / i17)) ? (int) ((f17 * i16) / f16) : i17;
        int i26 = i17 - i19;
        int i27 = i26 / 2;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p pVar = (p) zVar.a((AppCompatActivity) context).a(p.class);
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("shouldShowView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        boolean z16 = pVar.f368199m;
        SnsMethodCalculate.markEndTimeMs("shouldShowView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        m3 m3Var = u3.f330078l;
        int iA = m3Var.a(getContext(), z16, true);
        int i28 = iA + i18;
        if (i27 > i28) {
            SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        if (((i26 - iA) - iP) - i18 >= 0) {
            int i29 = i28 - i27;
            FlexibleVideoView flexibleVideoView = this.f368138d;
            if (flexibleVideoView == null) {
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            } else {
                C3(flexibleVideoView, i29);
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            }
        }
        int iA2 = m3Var.a(getContext(), false, false);
        if (z16 && ((i26 - i18) - iP) - iA2 >= 0) {
            int i36 = (iA2 + i18) - i27;
            FlexibleVideoView flexibleVideoView2 = this.f368138d;
            if (flexibleVideoView2 == null) {
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            } else {
                C3(flexibleVideoView2, i36);
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            }
        }
        int iH2 = is4.a.h(getContext(), R.dimen.ajw);
        int i37 = (i17 - iP) - i19;
        if ((i37 - iH2) - i18 > 0) {
            int i38 = (i18 + iH2) - i27;
            FlexibleVideoView flexibleVideoView3 = this.f368138d;
            if (flexibleVideoView3 == null) {
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            } else {
                C3(flexibleVideoView3, i38);
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            }
        }
        if (i37 > 0) {
            int i39 = i37 - i27;
            FlexibleVideoView flexibleVideoView4 = this.f368138d;
            if (flexibleVideoView4 == null) {
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            } else {
                C3(flexibleVideoView4, i39);
                SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                return;
            }
        }
        FlexibleVideoView flexibleVideoView5 = this.f368138d;
        if (flexibleVideoView5 != null) {
            SnsMethodCalculate.markStartTimeMs("alignVideoViewToBottom", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            int i46 = 0;
            while (true) {
                RelativeLayout relativeLayout = flexibleVideoView5.videoContainer;
                if (!(i46 < relativeLayout.getChildCount())) {
                    SnsMethodCalculate.markEndTimeMs("alignVideoViewToBottom", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                    break;
                }
                int i47 = i46 + 1;
                View childAt = relativeLayout.getChildAt(i46);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams3.addRule(12);
                childAt.setLayoutParams(layoutParams3);
                i46 = i47;
            }
        }
        SnsMethodCalculate.markEndTimeMs("layoutPortrait", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    @Override // eq4.d0
    public void b0(SeekBar seekBar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onStopTrackingTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        FlexibleVideoView flexibleVideoView = this.f368138d;
        if (flexibleVideoView != null) {
            HeroSeekBarView heroSeekBarView = this.f368140f;
            kotlin.jvm.internal.o.d(heroSeekBarView);
            flexibleVideoView.u((int) heroSeekBarView.c(i16), true);
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p) zVar.a((AppCompatActivity) context).a(p.class)).B3(true);
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f368139e;
        if (expandableHeroSeekBarView != null) {
            expandableHeroSeekBarView.setBarVisibleExcludeControlArea(0);
        }
        SnsMethodCalculate.markEndTimeMs("onStopTrackingTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    @Override // eq4.d0
    public void o3(SeekBar seekBar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onStartTrackingTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        FlexibleVideoView flexibleVideoView = this.f368138d;
        if (flexibleVideoView != null) {
            flexibleVideoView.k(false);
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p) zVar.a((AppCompatActivity) context).a(p.class)).B3(false);
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f368139e;
        if (expandableHeroSeekBarView != null) {
            expandableHeroSeekBarView.setBarVisibleExcludeControlArea(4);
        }
        SnsMethodCalculate.markEndTimeMs("onStartTrackingTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i16 = newConfig.orientation;
        if (i16 == 2) {
            a();
        } else if (i16 == 1) {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        TimeLineObject timeLine;
        boolean z16;
        TimeLineObject timeLine2;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        if (this.f368141g == null) {
            String stringExtra = getIntent().getStringExtra("intent_localid");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.f368141g = l4.ic().J1(stringExtra);
        }
        boolean z17 = false;
        getIntent().getIntExtra("intent_bottom_height", 0);
        this.f368138d = (FlexibleVideoView) findViewById(R.id.rpo);
        SnsInfo snsInfo = this.f368141g;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            return;
        }
        q84 q84Var = (q84) snsInfo.getTimeLine().ContentObj.f408750h.get(0);
        kotlin.jvm.internal.o.d(q84Var);
        SnsMethodCalculate.markStartTimeMs("initSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        View viewFindViewById = findViewById(R.id.gzz);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleSeekbarUIC", "initSeekBar", "(Lcom/tencent/mm/protocal/protobuf/MediaObj;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleSeekbarUIC", "initSeekBar", "(Lcom/tencent/mm/protocal/protobuf/MediaObj;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewStub viewStub = (ViewStub) findViewById(R.id.txh);
        if (viewStub != null) {
            if (fz3.d.f234378a.r()) {
                viewStub.setLayoutResource(R.layout.ecf);
            } else {
                viewStub.setLayoutResource(R.layout.ech);
            }
            viewStub.inflate();
        }
        fz3.d dVar = fz3.d.f234378a;
        if (dVar.r()) {
            ExpandableHeroSeekBarView expandableHeroSeekBarView = (ExpandableHeroSeekBarView) findViewById(R.id.ncv);
            this.f368139e = expandableHeroSeekBarView;
            this.f368140f = expandableHeroSeekBarView != null ? expandableHeroSeekBarView.getMediaControlBar() : null;
            ExpandableHeroSeekBarView expandableHeroSeekBarView2 = this.f368139e;
            SuspendableHeroSeekBarView mediaControlBar = expandableHeroSeekBarView2 != null ? expandableHeroSeekBarView2.getMediaControlBar() : null;
            if (mediaControlBar != null) {
                mediaControlBar.setVideoPlayStatusListener(new w(this));
            }
            ExpandableHeroSeekBarView expandableHeroSeekBarView3 = this.f368139e;
            BlurMaskView blurMaskView = expandableHeroSeekBarView3 != null ? (BlurMaskView) expandableHeroSeekBarView3.findViewById(R.id.u41) : null;
            if (blurMaskView != null) {
                blurMaskView.setBlurEnabled(false);
            }
            Drawable drawableI = is4.a.i(getContext(), R.drawable.cyr);
            if (blurMaskView != null) {
                blurMaskView.setBackground(drawableI);
            }
            if (getResources().getConfiguration().orientation == 2) {
                a();
            } else {
                b();
            }
        } else {
            this.f368140f = (HeroSeekBarView) findViewById(R.id.ncv);
        }
        TextView textView = (TextView) findViewById(R.id.t8s);
        TextView textView2 = (TextView) findViewById(R.id.t8t);
        HeroSeekBarView heroSeekBarView = this.f368140f;
        if (heroSeekBarView != null) {
            heroSeekBarView.setIndCurrentTimeTv(textView);
        }
        HeroSeekBarView heroSeekBarView2 = this.f368140f;
        if (heroSeekBarView2 != null) {
            heroSeekBarView2.setIndTotalTimeTv(textView2);
        }
        HeroSeekBarView heroSeekBarView3 = this.f368140f;
        if (heroSeekBarView3 != null) {
            heroSeekBarView3.setVisibility(0);
        }
        HeroSeekBarView heroSeekBarView4 = this.f368140f;
        if (heroSeekBarView4 != null) {
            heroSeekBarView4.setTotalTimeMs((long) (q84Var.R * 1000));
        }
        HeroSeekBarView heroSeekBarView5 = this.f368140f;
        if (heroSeekBarView5 != null) {
            heroSeekBarView5.setHeroSeekBarChangeListener(this);
        }
        HeroSeekBarView heroSeekBarView6 = this.f368140f;
        if (heroSeekBarView6 != null) {
            heroSeekBarView6.setVideoPlayDurationProvider(new x(this));
        }
        if (dVar.r()) {
            ExpandableHeroSeekBarView expandableHeroSeekBarView4 = this.f368139e;
            if (expandableHeroSeekBarView4 != null) {
                SnsMethodCalculate.markStartTimeMs("isDefaultExpandSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                if (x0.i0()) {
                    SnsMethodCalculate.markEndTimeMs("isDefaultExpandSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                    z16 = true;
                } else {
                    SnsInfo snsInfo2 = this.f368141g;
                    if (snsInfo2 == null || (timeLine2 = snsInfo2.getTimeLine()) == null) {
                        SnsMethodCalculate.markEndTimeMs("isDefaultExpandSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                        z16 = false;
                    } else {
                        int iB = fi5.d.b(((q84) timeLine2.ContentObj.f408750h.get(0)).R * 1000);
                        SnsMethodCalculate.markStartTimeMs("getSnsVideoExpandSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
                        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_expand_seekbar_duration, 15000);
                        m2.j("MicroMsg.SnsVideoConfig", "getSnsVideoExpandSeekBarDurationMs: " + iSa, null);
                        SnsMethodCalculate.markEndTimeMs("getSnsVideoExpandSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
                        z16 = iB >= iSa;
                        SnsMethodCalculate.markEndTimeMs("isDefaultExpandSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                    }
                }
                expandableHeroSeekBarView4.d(z16, false);
            }
        } else {
            HeroSeekBarView heroSeekBarView7 = this.f368140f;
            if (heroSeekBarView7 != null) {
                SnsMethodCalculate.markStartTimeMs("isDefaultShowSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                if (x0.i0()) {
                    SnsMethodCalculate.markEndTimeMs("isDefaultShowSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                } else {
                    SnsInfo snsInfo3 = this.f368141g;
                    if (snsInfo3 == null || (timeLine = snsInfo3.getTimeLine()) == null) {
                        SnsMethodCalculate.markEndTimeMs("isDefaultShowSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                    } else {
                        int iRound = Math.round(((q84) timeLine.ContentObj.f408750h.get(0)).R * 1000);
                        SnsMethodCalculate.markStartTimeMs("getSnsVideoShowSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
                        int iSa2 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_show_seekbar_duration, 16000);
                        m2.j("MicroMsg.SnsVideoConfig", "getSnsVideoShowSeekBarDurationMs: " + iSa2, null);
                        SnsMethodCalculate.markEndTimeMs("getSnsVideoShowSeekBarDurationMs", "com.tencent.mm.plugin.sns.ui.SnsVideoPlayConfig");
                        if (iRound < iSa2) {
                            SnsMethodCalculate.markEndTimeMs("isDefaultShowSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("isDefaultShowSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
                        }
                    }
                    heroSeekBarView7.setInitVisible(z17);
                }
                z17 = true;
                heroSeekBarView7.setInitVisible(z17);
            }
        }
        HeroSeekBarView heroSeekBarView8 = this.f368140f;
        if (heroSeekBarView8 != null) {
            heroSeekBarView8.f();
        }
        HeroSeekBarView heroSeekBarView9 = this.f368140f;
        if (heroSeekBarView9 != null) {
            heroSeekBarView9.setEnableDrag(true);
        }
        HeroSeekBarView heroSeekBarView10 = this.f368140f;
        if (heroSeekBarView10 != null) {
            heroSeekBarView10.setVideoSpeedChangeListener(new y(this));
        }
        if (dVar.r()) {
            ExpandableHeroSeekBarView expandableHeroSeekBarView5 = this.f368139e;
            SuspendableHeroSeekBarView mediaControlBar2 = expandableHeroSeekBarView5 != null ? expandableHeroSeekBarView5.getMediaControlBar() : null;
            if (mediaControlBar2 != null) {
                mediaControlBar2.setVisibleChangeListener(new z());
            }
        } else {
            HeroSeekBarView heroSeekBarView11 = this.f368140f;
            if (heroSeekBarView11 != null) {
                heroSeekBarView11.setVisibleChangeListener(new a0(this));
            }
        }
        InsectLinearLayout insectLinearLayout = (InsectLinearLayout) findViewById(R.id.t_i);
        if (insectLinearLayout != null) {
            insectLinearLayout.setInsectCallback(new b0(this));
        }
        FlexibleVideoView flexibleVideoView = this.f368138d;
        if (flexibleVideoView != null) {
            flexibleVideoView.setOnFirstFrameAvailable(new d0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initSeekBar", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        HeroSeekBarView heroSeekBarView = this.f368140f;
        if (heroSeekBarView != null) {
            heroSeekBarView.isSeekBarActive = false;
            de5.c cVar = heroSeekBarView.hideTask;
            if (cVar != null) {
                cVar.cancel(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }

    @Override // eq4.d0
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        if (z16) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f368144m >= 10) {
                this.f368144m = jCurrentTimeMillis;
                HeroSeekBarView heroSeekBarView = this.f368140f;
                kotlin.jvm.internal.o.d(heroSeekBarView);
                int iC = (int) heroSeekBarView.c(i16);
                FlexibleVideoView flexibleVideoView = this.f368138d;
                if (flexibleVideoView != null) {
                    flexibleVideoView.u(iC, false);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
    }
}
