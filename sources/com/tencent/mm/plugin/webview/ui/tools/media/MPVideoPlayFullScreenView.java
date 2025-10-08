package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.tools.n3;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.x2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import wq4.eg4;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u00a2\u0006\u0004\b0\u00101J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010+\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", BaseSwitches.V, "Loh5/f0;", "onClick", "", "F", "I", "getEnterId", "()I", "setEnterId", "(I)V", "enterId", "", "G", "J", "getEnterTimeInMs", "()J", "setEnterTimeInMs", "(J)V", "enterTimeInMs", "", "H", "Z", "getForbidForward", "()Z", "setForbidForward", "(Z)V", "forbidForward", "Lcom/tencent/mm/plugin/webview/ui/tools/media/y0;", "R", "Lcom/tencent/mm/plugin/webview/ui/tools/media/y0;", "getMpShareVideoReport", "()Lcom/tencent/mm/plugin/webview/ui/tools/media/y0;", "mpShareVideoReport", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/lang/Integer;", "getSubScene", "()Ljava/lang/Integer;", "setSubScene", "(Ljava/lang/Integer;)V", "subScene", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MPVideoPlayFullScreenView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: y0 */
    public static final /* synthetic */ int f175646y0 = 0;
    public final View A;
    public final ProgressBar B;
    public n3 C;
    public double D;
    public boolean E;

    /* renamed from: F, reason: from kotlin metadata */
    public int enterId;

    /* renamed from: G, reason: from kotlin metadata */
    public long enterTimeInMs;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean forbidForward;
    public final int I;

    /* renamed from: J */
    public int f175647J;
    public int K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean P;
    public final by0.c Q;

    /* renamed from: R, reason: from kotlin metadata */
    public final y0 mpShareVideoReport;
    public final float S;
    public boolean T;
    public boolean U;

    /* renamed from: V */
    public Integer subScene;
    public final e4 W;

    /* renamed from: d */
    public final String f175648d;

    /* renamed from: e */
    public final View f175649e;

    /* renamed from: f */
    public final View f175650f;

    /* renamed from: g */
    public final ViewGroup f175651g;

    /* renamed from: h */
    public ViewGroup f175652h;

    /* renamed from: i */
    public final View f175653i;

    /* renamed from: m */
    public final View f175654m;

    /* renamed from: n */
    public final View f175655n;

    /* renamed from: o */
    public final View f175656o;

    /* renamed from: p */
    public final View f175657p;

    /* renamed from: p0 */
    public final long f175658p0;

    /* renamed from: q */
    public final View f175659q;

    /* renamed from: r */
    public final View f175660r;

    /* renamed from: s */
    public final ImageView f175661s;

    /* renamed from: t */
    public final TextView f175662t;

    /* renamed from: u */
    public final MMNeat7extView f175663u;

    /* renamed from: v */
    public final View f175664v;

    /* renamed from: w */
    public final View f175665w;

    /* renamed from: x */
    public rn0.g1 f175666x;

    /* renamed from: x0 */
    public boolean f175667x0;

    /* renamed from: y */
    public com.tencent.xweb.o0 f175668y;

    /* renamed from: z */
    public final RedesignVideoPlayerSeekBar f175669z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPVideoPlayFullScreenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f175648d = "MicroMsg.MPVideoPlayFullScreenView";
        this.I = -3;
        this.f175647J = -3;
        this.K = -1;
        this.Q = new by0.c(context, new t(this, context));
        this.mpShareVideoReport = new y0();
        View.inflate(context, R.layout.c2m, this);
        View viewFindViewById = findViewById(R.id.ozs);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f175649e = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ozr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f175650f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.oy8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f175651g = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ozw);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f175653i = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.jsa);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f175654m = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.p0v);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f175655n = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.jse);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f175664v = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.jsd);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f175661s = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.jsl);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f175662t = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.jsp);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f175663u = (MMNeat7extView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.jsq);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f175665w = viewFindViewById11;
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = (RedesignVideoPlayerSeekBar) findViewById(R.id.ozz);
        this.f175669z = redesignVideoPlayerSeekBar;
        this.A = findViewById(R.id.oeq);
        this.B = (ProgressBar) findViewById(R.id.ozy);
        if (redesignVideoPlayerSeekBar != null) {
            redesignVideoPlayerSeekBar.setOnClickListener(this);
        }
        viewFindViewById4.setOnClickListener(b.f175684d);
        viewFindViewById5.setOnClickListener(c.f175699d);
        viewFindViewById7.setOnClickListener(new d(this, context));
        l6.a(viewFindViewById7);
        View viewFindViewById12 = findViewById(R.id.ozv);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f175656o = viewFindViewById12;
        viewFindViewById12.setOnClickListener(new e(this));
        View viewFindViewById13 = findViewById(R.id.ozx);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f175657p = viewFindViewById13;
        viewFindViewById13.setOnClickListener(new f(this, context));
        View viewFindViewById14 = findViewById(R.id.p00);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f175660r = viewFindViewById14;
        viewFindViewById14.setOnClickListener(new g(context, this));
        View viewFindViewById15 = findViewById(R.id.p10);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f175659q = viewFindViewById15;
        viewFindViewById15.setOnClickListener(new h(this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById11, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById11.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById11, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (redesignVideoPlayerSeekBar != null) {
            redesignVideoPlayerSeekBar.setPlayBtnOnClickListener(this);
        }
        if (redesignVideoPlayerSeekBar != null) {
            redesignVideoPlayerSeekBar.setIplaySeekCallback(new p(this));
        }
        this.S = 1.0f;
        this.W = new e4(new o(this), true);
        this.f175658p0 = 4000L;
    }

    public static final void a(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        mPVideoPlayFullScreenView.getClass();
        x3.h(new n(mPVideoPlayFullScreenView));
    }

    public static final void b(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) throws Resources.NotFoundException {
        int iC = nk.c(mPVideoPlayFullScreenView.getContext());
        int iF = is4.a.f(mPVideoPlayFullScreenView.getContext(), R.dimen.dv);
        double d16 = iF;
        int i16 = (int) (2.5d * d16);
        int i17 = (int) (d16 * 1.5d);
        int i18 = iF * 3;
        int i19 = iF * 2;
        mPVideoPlayFullScreenView.f175653i.setPadding(0, i19, 0, i19 + iC);
        View view = mPVideoPlayFullScreenView.A;
        if (view != null) {
            view.setPadding(0, 0, 0, iC);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = is4.a.h(mPVideoPlayFullScreenView.getContext(), R.dimen.c6);
            view.setLayoutParams(layoutParams2);
        }
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = mPVideoPlayFullScreenView.f175669z;
        kotlin.jvm.internal.o.d(redesignVideoPlayerSeekBar);
        ViewGroup.LayoutParams layoutParams3 = redesignVideoPlayerSeekBar.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.removeRule(1);
        layoutParams4.removeRule(0);
        layoutParams4.removeRule(15);
        layoutParams4.setMargins(i16, i18, i17, 0);
        redesignVideoPlayerSeekBar.setLayoutParams(layoutParams4);
        View view2 = mPVideoPlayFullScreenView.f175656o;
        ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.addRule(3, R.id.ozz);
        layoutParams6.setMargins(i16, i18, 0, 0);
        layoutParams6.removeRule(15);
        view2.setLayoutParams(layoutParams6);
        View view3 = mPVideoPlayFullScreenView.f175657p;
        ViewGroup.LayoutParams layoutParams7 = view3.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
        layoutParams8.addRule(3, R.id.ozz);
        layoutParams8.setMargins(0, i18, i17, 0);
        layoutParams8.removeRule(15);
        view3.setLayoutParams(layoutParams8);
        View view4 = mPVideoPlayFullScreenView.f175660r;
        ViewGroup.LayoutParams layoutParams9 = view4.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
        layoutParams10.addRule(3, R.id.ozz);
        layoutParams10.setMargins(0, i18, i17, 0);
        layoutParams10.removeRule(15);
        view4.setLayoutParams(layoutParams10);
    }

    public static final void c(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        mPVideoPlayFullScreenView.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (mPVideoPlayFullScreenView.f175667x0) {
            return;
        }
        mPVideoPlayFullScreenView.f175667x0 = true;
        View view = mPVideoPlayFullScreenView.f175650f;
        view.getVisibility();
        view.clearAnimation();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation.setFillAfter(true);
        view.startAnimation(alphaAnimation);
        e4 e4Var = mPVideoPlayFullScreenView.W;
        if (!e4Var.e()) {
            e4Var.d();
        }
        long j16 = mPVideoPlayFullScreenView.f175658p0;
        e4Var.c(j16, j16);
        View view2 = mPVideoPlayFullScreenView.f175654m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "showToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "showToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = mPVideoPlayFullScreenView.f175653i;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "showToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "showToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "showToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "showToolBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static final void d(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, boolean z16) {
        mPVideoPlayFullScreenView.E = z16;
        x3.h(new e0(z16, mPVideoPlayFullScreenView));
    }

    public final synchronized void e() {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (this.f175666x == null) {
            return;
        }
        if (!this.N && this.P) {
            this.N = true;
            if (this.f175647J == this.I) {
                this.f175647J = activity.getRequestedOrientation();
            }
            String str = this.f175648d;
            StringBuilder sb6 = new StringBuilder("adjustOrientation width = ");
            rn0.g1 g1Var = this.f175666x;
            kotlin.jvm.internal.o.d(g1Var);
            sb6.append(g1Var.f399820m);
            sb6.append(", height=");
            rn0.g1 g1Var2 = this.f175666x;
            kotlin.jvm.internal.o.d(g1Var2);
            sb6.append(g1Var2.f399821n);
            m2.j(str, sb6.toString(), null);
            rn0.g1 g1Var3 = this.f175666x;
            kotlin.jvm.internal.o.d(g1Var3);
            int i16 = g1Var3.f399820m;
            rn0.g1 g1Var4 = this.f175666x;
            kotlin.jvm.internal.o.d(g1Var4);
            if (i16 <= g1Var4.f399821n) {
                this.K = 1;
                activity.setRequestedOrientation(1);
                this.L = false;
            } else {
                this.L = true;
                this.K = 0;
                activity.setRequestedOrientation(0);
                this.Q.enable();
            }
            int i17 = this.K;
            if (i17 == 0 || i17 == 8) {
                j();
            } else {
                k();
            }
            return;
        }
        m2.j(this.f175648d, "adjustOrientation hasAdjustOrientation=" + this.N + ", hasAddVideoView=" + this.P, null);
    }

    public final void f() {
        WebViewUI webViewUI;
        MMWebView mMWebView;
        Context context = getContext();
        boolean z16 = context instanceof WebViewUI;
        String str = this.f175648d;
        if (!z16 || (mMWebView = (webViewUI = (WebViewUI) context).f173760g) == null) {
            m2.s(str, "should not be here", null);
        } else if (mMWebView != null) {
            m2.j(str, "close click", null);
            o();
            webViewUI.f173760g.m();
            x3.i(new i(this), 500L);
        }
    }

    public final int g(boolean z16) {
        Integer num;
        if (!z16 && (num = this.subScene) != null) {
            kotlin.jvm.internal.o.d(num);
            return num.intValue();
        }
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        int intExtra = ((Activity) context).getIntent().getIntExtra("KOpenArticleSceneFromScene", 10000);
        if (intExtra != 10000) {
            return intExtra;
        }
        Object context2 = getContext();
        com.tencent.mm.plugin.webview.core.v0 v0Var = context2 instanceof com.tencent.mm.plugin.webview.core.v0 ? (com.tencent.mm.plugin.webview.core.v0) context2 : null;
        try {
            return x8.O(Uri.parse(v0Var != null ? ((WebViewUI) v0Var).t7() : null).getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 10000);
        } catch (Exception unused) {
            return intExtra;
        }
    }

    public final int getEnterId() {
        return this.enterId;
    }

    public final long getEnterTimeInMs() {
        return this.enterTimeInMs;
    }

    public final boolean getForbidForward() {
        return this.forbidForward;
    }

    public final y0 getMpShareVideoReport() {
        return this.mpShareVideoReport;
    }

    public final Integer getSubScene() {
        return this.subScene;
    }

    public final void h() {
        ViewTreeObserver viewTreeObserver;
        if (this.C == null) {
            this.C = new n3(getContext());
        }
        rn0.g1 g1Var = this.f175666x;
        if (g1Var == null) {
            this.U = true;
            return;
        }
        this.U = false;
        int i16 = g1Var.f347278u;
        kotlin.jvm.internal.o.d(g1Var);
        int i17 = g1Var.f347279v;
        rn0.g1 g1Var2 = this.f175666x;
        kotlin.jvm.internal.o.d(g1Var2);
        int i18 = g1Var2.f347280w;
        rn0.g1 g1Var3 = this.f175666x;
        kotlin.jvm.internal.o.d(g1Var3);
        int i19 = g1Var3.f347281x;
        n3 n3Var = this.C;
        if (n3Var != null) {
            n3Var.e(i16, i17, i18, i19);
        }
        n3 n3Var2 = this.C;
        if (n3Var2 != null) {
            n3Var2.f197285n = 1.0f;
        }
        if (n3Var2 != null) {
            n3Var2.f197286o = 0;
            n3Var2.f197287p = 0;
        }
        ViewGroup viewGroup = this.f175652h;
        if (viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a0(this));
    }

    public final void i(boolean z16) {
        m2.j(this.f175648d, "handleFullScreenStatusBar forwardUiVisibility " + this.M, null);
        if (!z16) {
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            View decorView = activity.getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setSystemUiVisibility(this.M);
            activity.getWindow().clearFlags(1024);
            return;
        }
        Context context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        Activity activity2 = (Activity) context2;
        View decorView2 = activity2.getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView2;
        this.M = viewGroup.getSystemUiVisibility();
        viewGroup.setOnSystemUiVisibilityChangeListener(new k(this, viewGroup));
        viewGroup.setSystemUiVisibility(4102);
        activity2.getWindow().addFlags(1024);
    }

    public final void j() {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View decorView = ((Activity) context).getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new l(decorView, this));
    }

    public final void k() {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View decorView = ((Activity) context).getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new m(decorView, this));
    }

    public final void l() {
        rn0.g1 g1Var = this.f175666x;
        if (g1Var == null) {
            return;
        }
        kotlin.jvm.internal.o.d(g1Var);
        g1Var.f347282y = this.enterId;
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        com.tencent.mm.plugin.webview.stub.v0 v0Var = ((WebViewUI) context).B1;
        y0 y0Var = this.mpShareVideoReport;
        if (v0Var != null) {
            try {
                rn0.g1 g1Var2 = this.f175666x;
                kotlin.jvm.internal.o.d(g1Var2);
                y0Var.f175780h = v0Var.Ca(g1Var2.f399823p);
                y0Var.f175778f = 141;
                y0Var.f175779g = g(true);
            } catch (Exception unused) {
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.enterTimeInMs = jCurrentTimeMillis;
        int i16 = (int) (jCurrentTimeMillis / 1000);
        this.enterId = i16;
        y0Var.b(this.f175666x, 1, i16, 101);
        y0Var.b(this.f175666x, 5, this.enterId, 101);
        y0Var.f175781i = 0;
    }

    public final void m() throws Exception {
        MultiTaskInfo multiTaskInfo;
        eg4 eg4VarE0;
        MMNeat7extView mMNeat7extView = this.f175663u;
        mMNeat7extView.getPaint().setFakeBoldText(true);
        TextView textView = this.f175662t;
        textView.getPaint().setFakeBoldText(true);
        rn0.g1 g1Var = this.f175666x;
        String string = null;
        mMNeat7extView.b(g1Var != null ? g1Var.f399817g : null);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        rn0.g1 g1Var2 = this.f175666x;
        String str = g1Var2 != null ? g1Var2.f399824q : null;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        if (this.forbidForward) {
            View view = this.f175657p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f175660r;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f175657p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f175660r;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Context context2 = getContext();
        if (context2 instanceof WebViewUI) {
            rn0.g1 g1Var3 = this.f175666x;
            if (x8.K0(g1Var3 != null ? g1Var3.B : null)) {
                mk4.d dVar = ((WebViewUI) context2).f173801v2;
                if (dVar != null && (multiTaskInfo = dVar.f13397a) != null && (eg4VarE0 = multiTaskInfo.E0()) != null) {
                    string = eg4VarE0.getString(5);
                }
            } else {
                rn0.g1 g1Var4 = this.f175666x;
                if (g1Var4 != null) {
                    string = g1Var4.B;
                }
            }
            vu0.a aVarB = vu0.a.b();
            wu0.f fVar = new wu0.f();
            fVar.f417299t = true;
            fVar.f417294o = R.drawable.bgo;
            aVarB.h(string, this.f175661s, fVar.a());
        }
    }

    public final void n() {
        gj4.m mVar;
        if (getVisibility() == 8) {
            return;
        }
        setVisibility(8);
        this.f175651g.removeAllViews();
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        ((WebViewUI) context).setMMOrientation();
        m2.j(this.f175648d, "onExitMpVideoFullPage", null);
        this.N = false;
        this.P = false;
        if (this.f175666x == null) {
            return;
        }
        y0 y0Var = this.mpShareVideoReport;
        y0Var.f175776d = (int) (System.currentTimeMillis() - this.enterTimeInMs);
        y0Var.f175775c = (int) (this.D * 1000);
        y0Var.b(this.f175666x, 6, this.enterId, 101);
        y0Var.b(this.f175666x, 2, this.enterId, 101);
        Context context2 = getContext();
        if ((context2 instanceof WebViewUI) && (mVar = ((WebViewUI) context2).f173806x0) != null) {
            rn0.g1 g1Var = this.f175666x;
            kotlin.jvm.internal.o.d(g1Var);
            String str = g1Var.f399816f;
            int i16 = (int) this.D;
            if (mVar.f247431i) {
                HashMap map = new HashMap();
                map.put("videoVid", str);
                map.put("videoCurrTime", Integer.valueOf(i16));
                map.put("action", "onExitMpVideoFullPage");
                mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onMPPageAction", map, mVar.f247439q, mVar.f247440r) + ")", null);
            }
        }
        this.f175666x = null;
    }

    public final void o() {
        int i16 = this.f175647J;
        int i17 = this.I;
        if (i16 != i17) {
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).setRequestedOrientation(this.f175647J);
            this.f175647J = i17;
            this.Q.disable();
        }
        i(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null && view.getId() == R.id.kwj) {
            if (this.E) {
                com.tencent.xweb.o0 o0Var = this.f175668y;
                if (o0Var != null) {
                    o0Var.c();
                }
            } else {
                com.tencent.xweb.o0 o0Var2 = this.f175668y;
                if (o0Var2 != null) {
                    o0Var2.h();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i16 = newConfig.orientation;
        if (i16 == 1) {
            k();
        } else if (i16 == 2) {
            j();
        }
    }

    public final void p() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (this.f175667x0) {
            this.f175667x0 = false;
            View view = this.f175650f;
            view.getVisibility();
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(150);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setInterpolator(new AccelerateInterpolator(10.0f));
            alphaAnimation.setFillAfter(false);
            alphaAnimation.setAnimationListener(new j(this));
            view.clearAnimation();
            view.startAnimation(alphaAnimation);
        }
    }

    public final void setEnterId(int i16) {
        this.enterId = i16;
    }

    public final void setEnterTimeInMs(long j16) {
        this.enterTimeInMs = j16;
    }

    public final void setForbidForward(boolean z16) {
        this.forbidForward = z16;
    }

    public final void setSubScene(Integer num) {
        this.subScene = num;
    }
}
