package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class wl {

    /* renamed from: a */
    public final ViewGroup f113532a;

    /* renamed from: b */
    public final String f113533b;

    /* renamed from: c */
    public ValueAnimator f113534c;

    /* renamed from: d */
    public final ImageView f113535d;

    /* renamed from: e */
    public final View f113536e;

    /* renamed from: f */
    public final TextView f113537f;

    /* renamed from: g */
    public final TextView f113538g;

    /* renamed from: h */
    public final TextView f113539h;

    /* renamed from: i */
    public final TextView f113540i;

    /* renamed from: j */
    public final TextView f113541j;

    /* renamed from: k */
    public final TextView f113542k;

    /* renamed from: l */
    public int f113543l;

    /* renamed from: m */
    public tb2.e f113544m;

    /* renamed from: n */
    public final ViewGroup f113545n;

    /* renamed from: o */
    public final Runnable f113546o;

    /* renamed from: p */
    public final oh5.g f113547p;

    /* renamed from: q */
    public com.tencent.mm.sdk.platformtools.e4 f113548q;

    public wl(ViewGroup root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f113532a = root;
        this.f113533b = "FinderLiveLoadingTipWidget";
        this.f113547p = oh5.h.a(new nl(this));
        View viewFindViewById = root.findViewById(R.id.iap);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113535d = (ImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.iao);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f113536e = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.iaq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113537f = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f6_);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f113538g = textView;
        TextView textView2 = (TextView) root.findViewById(R.id.o7n);
        this.f113539h = textView2;
        View viewFindViewById5 = root.findViewById(R.id.f68);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f113540i = (TextView) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.f66);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f113541j = (TextView) viewFindViewById6;
        this.f113542k = (TextView) root.findViewById(R.id.f65);
        View viewFindViewById7 = root.findViewById(R.id.f7w);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById7;
        this.f113545n = viewGroup;
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
        this.f113546o = new ll(this);
        viewGroup.setClickable(false);
        viewGroup.setElevation(md2.k4.f304092a.A1() ? root.getContext().getResources().getDimensionPixelSize(R.dimen.a42) : root.getContext().getResources().getDimensionPixelSize(R.dimen.a3z));
    }

    public static void d(wl wlVar, boolean z16, int i16, Object obj) {
        int i17;
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(wlVar.f113533b, "hideTimeCount", null);
        TextView textView = wlVar.f113539h;
        if (textView != null && textView.getVisibility() == 0) {
            if (z16) {
                if ((textView != null && textView.getVisibility() == 0) && (i17 = wlVar.f113543l) > 0) {
                    p62.p8.b(p62.p8.f325054a, 2, i17, 0, false, 12, null);
                }
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var = wlVar.f113548q;
            if (e4Var != null) {
                e4Var.d();
            }
        }
    }

    public final void a() {
        Window window;
        ViewGroup viewGroup = this.f113545n;
        if (viewGroup.getWidth() == 0 && viewGroup.getHeight() == 0) {
            String str = this.f113533b;
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkIfNeedAddToDecorView: width and height = 0", null);
            Context context = this.f113532a.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
            FrameLayout frameLayout = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
            if (frameLayout == null) {
                return;
            }
            ViewParent parent = viewGroup.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 == null || kotlin.jvm.internal.o.b(viewGroup2, frameLayout)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkIfNeedAddToDecorView: add to decor view", null);
            viewGroup2.removeView(viewGroup);
            frameLayout.addView(viewGroup);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.wl.b(java.lang.String, boolean):boolean");
    }

    public final void c() {
        View view = this.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "hideProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget", "hideProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f113537f.setVisibility(8);
    }

    public final void e() {
        com.tencent.mm.sdk.platformtools.e4 e4Var;
        tb2.e eVar = this.f113544m;
        if (eVar != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = ((zd2.v0) eVar.a(zd2.v0.class)).J4;
            this.f113543l = (1L > j16 ? 1 : (1L == j16 ? 0 : -1)) <= 0 && (j16 > jElapsedRealtime ? 1 : (j16 == jElapsedRealtime ? 0 : -1)) < 0 ? (int) ((jElapsedRealtime - ((zd2.v0) eVar.a(zd2.v0.class)).J4) / 1000) : ((zd2.v0) eVar.a(zd2.v0.class)).K4;
            com.tencent.mm.sdk.platformtools.m2.j(this.f113533b, "startPauseTime: curTime:" + jElapsedRealtime + ", anchorPauseStartTime:" + ((zd2.v0) eVar.a(zd2.v0.class)).J4 + ", anchorPauseTimeCount:" + ((zd2.v0) eVar.a(zd2.v0.class)).K4 + ", pauseTime:" + this.f113543l, null);
            if (this.f113543l < 0) {
                d(this, false, 1, null);
                return;
            }
            TextView textView = this.f113539h;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(xi0.m.f423963a.b(this.f113543l, ":"));
            }
            if (this.f113548q == null) {
                this.f113548q = new com.tencent.mm.sdk.platformtools.e4("LiveVisitorPause::Timer", (com.tencent.mm.sdk.platformtools.d4) new vl(this, eVar), true);
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f113548q;
            if (!(e4Var2 != null && e4Var2.e()) || (e4Var = this.f113548q) == null) {
                return;
            }
            e4Var.c(1000L, 1000L);
        }
    }
}
