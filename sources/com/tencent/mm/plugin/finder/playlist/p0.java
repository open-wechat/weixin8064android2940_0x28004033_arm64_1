package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public final class p0 extends LinearLayout {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f115482o = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f115483d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f115484e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f115485f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f115486g;

    /* renamed from: h, reason: collision with root package name */
    public final ProgressBar f115487h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f115488i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f115489m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f115490n;

    /* JADX WARN: Illegal instructions before constructor call */
    public p0(Context context, boolean z16, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        attributeSet = (i17 & 4) != 0 ? null : attributeSet;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, attributeSet, i16);
        this.f115483d = context;
        this.f115484e = z16;
        View viewInflate = ad.b(context).inflate(R.layout.e6f, (ViewGroup) null);
        this.f115485f = viewInflate != null ? (WeImageView) viewInflate.findViewById(R.id.tbh) : null;
        this.f115486g = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.tbj) : null;
        this.f115487h = viewInflate != null ? (ProgressBar) viewInflate.findViewById(R.id.tbi) : null;
        this.f115488i = viewInflate != null ? (ViewGroup) viewInflate.findViewById(R.id.t3f) : null;
    }

    public static final void a(p0 p0Var) {
        p0Var.getClass();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(p0Var);
        j42.o0.d(p0Var, "last_time_view", "view_clk", false, p0Var.getReportSdkFeedInfo(), null, 20, null);
    }

    private final Map<String, Object> getReportSdkFeedInfo() {
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qh5.m mVar = new qh5.m();
        d2 d2Var = ((ap.i) mVarC).f8373g;
        Long l16 = d2Var.f115382b;
        mVar.put("feed_id", ah0.v.t(l16 != null ? l16.longValue() : 0L));
        if (d2Var.f115381a != null) {
            mVar.put("comment_scene", Integer.valueOf(this.f115484e ? u51.p.CTRL_INDEX : u51.a0.CTRL_INDEX));
            return mVar;
        }
        ph5.b1.b(mVar);
        return null;
    }

    private final void setIconDirection(boolean z16) {
        WeImageView weImageView = this.f115485f;
        if (weImageView == null) {
            return;
        }
        weImageView.setRotation(z16 ? 0.0f : 180.0f);
    }

    private final void setLastWatchedCount(int i16) {
        TextView textView = this.f115486g;
        if (textView == null) {
            return;
        }
        textView.setText(this.f115483d.getResources().getString(R.string.nri, Integer.valueOf(i16)));
    }

    public final void b(boolean z16) {
        this.f115489m = z16;
        ProgressBar progressBar = this.f115487h;
        if (progressBar != null) {
            progressBar.setVisibility(z16 ? 0 : 8);
        }
        WeImageView weImageView = this.f115485f;
        if (weImageView == null) {
            return;
        }
        weImageView.setVisibility(z16 ? 8 : 0);
    }

    public final void c(boolean z16) {
        TranslateAnimation translateAnimation;
        if (z16) {
            translateAnimation = new TranslateAnimation(getRealRootView() != null ? r1.getWidth() : 0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            translateAnimation = new TranslateAnimation(0.0f, getRealRootView() != null ? r1.getWidth() : 0.0f, 0.0f, 0.0f);
        }
        translateAnimation.setDuration(300L);
        translateAnimation.setInterpolator(AnimationUtils.loadInterpolator(this.f115483d, android.R.anim.accelerate_interpolator));
        translateAnimation.setAnimationListener(new o0(this));
        View realRootView = getRealRootView();
        if (realRootView != null) {
            realRootView.startAnimation(translateAnimation);
        }
    }

    public final void d(Integer num, Boolean bool, Integer num2) {
        if (num2 != null) {
            View realRootView = getRealRootView();
            if (realRootView == null) {
                return;
            }
            int iIntValue = num2.intValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(realRootView, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue", "updateData", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            realRootView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(realRootView, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue", "updateData", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f115490n) {
            return;
        }
        if (num == null || bool == null) {
            View realRootView2 = getRealRootView();
            if (realRootView2 != null && realRootView2.getVisibility() == 0) {
                c(false);
                View realRootView3 = getRealRootView();
                if (realRootView3 == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(realRootView3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue", "updateData", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                realRootView3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(realRootView3, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue", "updateData", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        setIconDirection(bool.booleanValue());
        setLastWatchedCount(num.intValue());
        View realRootView4 = getRealRootView();
        if (realRootView4 != null && realRootView4.getVisibility() == 4) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(this);
            j42.o0.d(this, "last_time_view", "view_exp", false, getReportSdkFeedInfo(), null, 20, null);
            View realRootView5 = getRealRootView();
            if (realRootView5 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(realRootView5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue", "updateData", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                realRootView5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(realRootView5, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue", "updateData", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            c(true);
        }
    }

    public final View getRealRootView() {
        return this.f115488i;
    }

    public final void setClickListener(di5.a listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        View realRootView = getRealRootView();
        if (realRootView != null) {
            realRootView.setOnClickListener(new n0(listener, this));
        }
    }
}
