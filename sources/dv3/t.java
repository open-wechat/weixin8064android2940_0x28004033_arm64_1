package dv3;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import mt3.a1;
import uq3.l1;

/* loaded from: classes4.dex */
public abstract class t extends com.tencent.mm.plugin.sns.ui.widget.l {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final PathInterpolator f216517J;
    public float K;
    public AnimatorSet L;

    /* renamed from: o, reason: collision with root package name */
    public final View f216518o;

    /* renamed from: p, reason: collision with root package name */
    public final int f216519p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f216520q;

    /* renamed from: r, reason: collision with root package name */
    public final au3.n f216521r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f216522s;

    /* renamed from: t, reason: collision with root package name */
    public Context f216523t;

    /* renamed from: u, reason: collision with root package name */
    public l1 f216524u;

    /* renamed from: v, reason: collision with root package name */
    public float f216525v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f216526w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f216527x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f216528y;

    /* renamed from: z, reason: collision with root package name */
    public FrameLayout f216529z;

    public t(String str, y yVar, View view, int i16, boolean z16, a1 a1Var, au3.n nVar) {
        super(str, yVar, view);
        this.f216518o = view;
        this.f216519p = i16;
        this.f216520q = z16;
        this.f216521r = nVar;
        this.f216522s = oh5.h.a(new n(this));
        this.f216527x = oh5.h.a(new k(this));
        this.f216528y = oh5.h.a(new p(this));
        this.A = oh5.h.a(new o(this));
        this.B = oh5.h.a(new m(this));
        this.C = oh5.h.a(new i(this));
        this.D = oh5.h.a(new l(this));
        this.E = oh5.h.a(new g(this));
        this.F = oh5.h.a(new h(this));
        this.G = oh5.h.a(new f(this));
        this.H = oh5.h.a(new q(this));
        this.I = oh5.h.a(new j(this));
        this.f216517J = new PathInterpolator(0.66f, 0.0f, 0.32f, 1.0f);
    }

    public static final /* synthetic */ AdFrameLayout A(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        AdFrameLayout adFrameLayoutJ = tVar.J();
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return adFrameLayoutJ;
    }

    public static final View B(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMTouchMaskView", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        tVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMTouchMaskView", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        View view = (View) ((oh5.n) tVar.H).getValue();
        SnsMethodCalculate.markEndTimeMs("getMTouchMaskView", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMTouchMaskView", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return view;
    }

    public static final /* synthetic */ Context x(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        Context context = tVar.f216523t;
        SnsMethodCalculate.markEndTimeMs("access$getMContext$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return context;
    }

    public static final LinearLayout y(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        tVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) tVar.f216527x).getValue();
        SnsMethodCalculate.markEndTimeMs("getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return linearLayout;
    }

    public static final /* synthetic */ ImageView z(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMProductIcon", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        ImageView imageViewH = tVar.H();
        SnsMethodCalculate.markEndTimeMs("access$getMProductIcon", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return imageViewH;
    }

    public final void C(GradientDrawable gradientDrawable, int i16) {
        SnsMethodCalculate.markStartTimeMs("drawHighlightBackground", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        gradientDrawable.setShape(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setCornerRadii(new float[]{G(), G(), G(), G(), G(), G(), G(), G()});
        SnsMethodCalculate.markStartTimeMs("getAlphaColor", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        SnsMethodCalculate.markEndTimeMs("getAlphaColor", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        gradientDrawable.setColors(new int[]{(((int) (0.8f * 255)) << 24) | (16777215 & i16), i16});
        SnsMethodCalculate.markEndTimeMs("drawHighlightBackground", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
    }

    public final WeImageView D() {
        SnsMethodCalculate.markStartTimeMs("getMActionBtnArrow", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        WeImageView weImageView = (WeImageView) ((oh5.n) this.G).getValue();
        SnsMethodCalculate.markEndTimeMs("getMActionBtnArrow", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return weImageView;
    }

    public final TextView E() {
        SnsMethodCalculate.markStartTimeMs("getMActionBtnTitle", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        TextView textView = (TextView) ((oh5.n) this.F).getValue();
        SnsMethodCalculate.markEndTimeMs("getMActionBtnTitle", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return textView;
    }

    public final View F() {
        SnsMethodCalculate.markStartTimeMs("getMBrandBackgroundView", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        View view = (View) ((oh5.n) this.C).getValue();
        SnsMethodCalculate.markEndTimeMs("getMBrandBackgroundView", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return view;
    }

    public final float G() {
        SnsMethodCalculate.markStartTimeMs("getMCornerRadius", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        float fFloatValue = ((Number) ((oh5.n) this.I).getValue()).floatValue();
        SnsMethodCalculate.markEndTimeMs("getMCornerRadius", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return fFloatValue;
    }

    public final ImageView H() {
        SnsMethodCalculate.markStartTimeMs("getMProductIcon", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        ImageView imageView = (ImageView) ((oh5.n) this.D).getValue();
        SnsMethodCalculate.markEndTimeMs("getMProductIcon", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return imageView;
    }

    public final FrameLayout I() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAdBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.B).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSnsAdBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return frameLayout;
    }

    public final AdFrameLayout J() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        AdFrameLayout adFrameLayout = (AdFrameLayout) ((oh5.n) this.f216522s).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return adFrameLayout;
    }

    public final RoundedCornerFrameLayout K() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAdSingleProductBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) ((oh5.n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSnsAdSingleProductBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        return roundedCornerFrameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b7  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r13, boolean r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dv3.t.d(java.lang.Object, boolean):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        super.u((SnsInfo) obj);
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        FrameLayout frameLayout = this.f216529z;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        m2.j(j(), "resetComponentState", null);
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
    }
}
