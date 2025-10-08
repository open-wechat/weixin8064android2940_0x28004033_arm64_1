package rv3;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;

/* loaded from: classes4.dex */
public abstract class k1 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public static final kotlinx.coroutines.q0 L;
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public ObjectAnimator D;
    public ObjectAnimator E;
    public final PathInterpolator F;
    public final PathInterpolator G;
    public m1 H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f350121J;
    public final Handler K;

    /* renamed from: o, reason: collision with root package name */
    public final View f350122o;

    /* renamed from: p, reason: collision with root package name */
    public final int f350123p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f350124q;

    /* renamed from: r, reason: collision with root package name */
    public final au3.n f350125r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f350126s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f350127t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f350128u;

    /* renamed from: v, reason: collision with root package name */
    public FrameLayout f350129v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f350130w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f350131x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f350132y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f350133z;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        L = new j1(kotlinx.coroutines.p0.f293213d);
    }

    public k1(String str, androidx.lifecycle.y yVar, View view, int i16, boolean z16, mt3.a1 a1Var, au3.n nVar) {
        super(str, yVar, view);
        this.f350122o = view;
        this.f350123p = i16;
        this.f350124q = z16;
        this.f350125r = nVar;
        this.f350126s = oh5.h.a(new v0(this));
        this.f350127t = oh5.h.a(new x0(this));
        this.f350130w = oh5.h.a(new d1(this));
        this.f350131x = oh5.h.a(new z0(this));
        this.f350132y = oh5.h.a(new y0(this));
        this.f350133z = oh5.h.a(new a1(this));
        this.A = oh5.h.a(new c1(this));
        this.B = oh5.h.a(new b1(this));
        this.C = oh5.h.a(new w0(this));
        this.F = new PathInterpolator(0.0f, 0.0f, 0.5f, 1.0f);
        this.G = new PathInterpolator(0.5f, 0.0f, 1.0f, 1.0f);
        this.K = new Handler(Looper.getMainLooper());
    }

    public static final /* synthetic */ ViewGroup A(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMStateSettingBeforeContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        ViewGroup viewGroupD = k1Var.D();
        SnsMethodCalculate.markEndTimeMs("access$getMStateSettingBeforeContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return viewGroupD;
    }

    public static final /* synthetic */ m1 x(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdStateSettingBarInfo$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        m1 m1Var = k1Var.H;
        SnsMethodCalculate.markEndTimeMs("access$getMAdStateSettingBarInfo$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return m1Var;
    }

    public static final /* synthetic */ FrameLayout y(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMBottomStateSettingBarView$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        FrameLayout frameLayout = k1Var.f350129v;
        SnsMethodCalculate.markEndTimeMs("access$getMBottomStateSettingBarView$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return frameLayout;
    }

    public static final /* synthetic */ ViewGroup z(k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMStateSettingAfterContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        ViewGroup viewGroupC = k1Var.C();
        SnsMethodCalculate.markEndTimeMs("access$getMStateSettingAfterContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return viewGroupC;
    }

    public final void B() {
        SnsMethodCalculate.markStartTimeMs("cancelAnimation", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        ObjectAnimator objectAnimator = this.D;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.E;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        SnsMethodCalculate.markEndTimeMs("cancelAnimation", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
    }

    public final ViewGroup C() {
        SnsMethodCalculate.markStartTimeMs("getMStateSettingAfterContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f350132y).getValue();
        SnsMethodCalculate.markEndTimeMs("getMStateSettingAfterContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return viewGroup;
    }

    public final ViewGroup D() {
        SnsMethodCalculate.markStartTimeMs("getMStateSettingBeforeContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f350131x).getValue();
        SnsMethodCalculate.markEndTimeMs("getMStateSettingBeforeContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return viewGroup;
    }

    public final TextView E() {
        SnsMethodCalculate.markStartTimeMs("getMStateSettingLinkDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        TextView textView = (TextView) ((oh5.n) this.B).getValue();
        SnsMethodCalculate.markEndTimeMs("getMStateSettingLinkDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return textView;
    }

    public final TextView F() {
        SnsMethodCalculate.markStartTimeMs("getMStateSettingLinkTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        TextView textView = (TextView) ((oh5.n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getMStateSettingLinkTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return textView;
    }

    public final TextView G() {
        SnsMethodCalculate.markStartTimeMs("getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        TextView textView = (TextView) ((oh5.n) this.f350130w).getValue();
        SnsMethodCalculate.markEndTimeMs("getMStateSettingTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        return textView;
    }

    public final void H(TextView textView, String str, uq3.c1 c1Var, int i16) {
        int iE;
        SnsMethodCalculate.markStartTimeMs("initDiffStageText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (textView != null) {
            if (oj.C()) {
                iE = pw3.m0.e(c1Var != null ? c1Var.b() : null, i16);
            } else {
                iE = pw3.m0.e(c1Var != null ? c1Var.a() : null, i16);
            }
            textView.setTextColor(iE);
        }
        SnsMethodCalculate.markEndTimeMs("initDiffStageText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0406  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.k1.d(java.lang.Object, boolean):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        super.u((SnsInfo) obj);
        this.K.removeCallbacksAndMessages(null);
        FrameLayout frameLayout = this.f350129v;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        B();
        this.f350121J = false;
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
    }
}
