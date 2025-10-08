package az0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes10.dex */
public final class r extends x {

    /* renamed from: f, reason: collision with root package name */
    public boolean f10424f;

    /* renamed from: g, reason: collision with root package name */
    public View f10425g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10426h;

    /* renamed from: i, reason: collision with root package name */
    public View f10427i;

    /* renamed from: j, reason: collision with root package name */
    public zy0.f f10428j;

    /* renamed from: k, reason: collision with root package name */
    public int f10429k;

    /* renamed from: l, reason: collision with root package name */
    public int f10430l;

    /* renamed from: m, reason: collision with root package name */
    public int f10431m;

    /* renamed from: n, reason: collision with root package name */
    public int f10432n;

    /* renamed from: o, reason: collision with root package name */
    public int f10433o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(zy0.a pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // az0.x
    public String c() {
        return "MircoMsg.LivePhotoTagViewPc";
    }

    @Override // az0.x
    public void d(bz0.a config) {
        kotlin.jvm.internal.o.g(config, "config");
        super.d(config);
        StringBuilder sb6 = new StringBuilder("needTagView: ");
        sb6.append(this.f10424f);
        sb6.append(" has customTagView: ");
        sb6.append(this.f10425g != null);
        sb6.append(" fixedPosition: ");
        bz0.d dVar = config.f18679a;
        sb6.append(dVar.f18688c);
        f(sb6.toString());
        this.f10424f = dVar.f18686a;
        this.f10425g = dVar.f18687b;
        this.f10426h = dVar.f18688c;
    }

    public final void k(int i16) {
        int iB;
        View view;
        f("calculateLocation >> bottomHeight: " + i16 + " locationDepends: " + this.f10429k + " thumbWidth: " + this.f10430l + " thumbHeight: " + this.f10431m + " startMargin:" + this.f10433o + " bottomMargin: " + this.f10432n + " tagViewIsFixedPosition: " + this.f10426h);
        if (!this.f10424f || this.f10428j == null || (iB = i16 + is4.a.b(b(), 16)) == this.f10432n) {
            return;
        }
        pg pgVarA = qg.a(b());
        zy0.f fVar = this.f10428j;
        kotlin.jvm.internal.o.d(fVar);
        int iA = fVar.a();
        int i17 = pgVarA.f196354a;
        int iCeil = (int) Math.ceil(((i17 * 1.0f) / this.f10430l) * this.f10431m);
        float f16 = iCeil > iA ? 0.0f : (iA - iCeil) / 2.0f;
        if (this.f10433o == 0) {
            if (iCeil <= iA) {
                p pVar = (p) a(p.class);
                int i18 = iCeil + 2;
                pVar.f("changeVideoContainerHeight >> " + i18);
                FrameLayout frameLayout = pVar.f10413f;
                if (frameLayout == null) {
                    kotlin.jvm.internal.o.o("videoViewContainer");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.height = i18;
                FrameLayout frameLayout2 = pVar.f10413f;
                if (frameLayout2 == null) {
                    kotlin.jvm.internal.o.o("videoViewContainer");
                    throw null;
                }
                frameLayout2.setLayoutParams(layoutParams2);
                this.f10433o = is4.a.b(b(), 16);
            } else {
                float f17 = ((this.f10430l * iA) / this.f10431m) * 1.0f;
                p pVar2 = (p) a(p.class);
                int iCeil2 = ((int) Math.ceil(f17)) + 2;
                pVar2.f("changeVideoContainerWidth >> " + iCeil2);
                FrameLayout frameLayout3 = pVar2.f10413f;
                if (frameLayout3 == null) {
                    kotlin.jvm.internal.o.o("videoViewContainer");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams3 = frameLayout3.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                layoutParams4.width = iCeil2;
                FrameLayout frameLayout4 = pVar2.f10413f;
                if (frameLayout4 == null) {
                    kotlin.jvm.internal.o.o("videoViewContainer");
                    throw null;
                }
                frameLayout4.setLayoutParams(layoutParams4);
                this.f10433o = is4.a.b(b(), 16);
            }
        }
        int iB2 = (int) (f16 + is4.a.b(b(), 16));
        f("screenWidth: " + i17 + " showMaxHeight: " + iA + " showHeight: " + iCeil + " outSideSafeBottomMargin: " + iB + " dependsThumbBottomMargin: " + iB2 + " startMargin: " + this.f10433o);
        if (iB2 > iB) {
            iB = iB2;
        }
        this.f10432n = iB;
        if (this.f10426h || (view = this.f10427i) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.setMarginStart(this.f10433o);
        layoutParams6.bottomMargin = this.f10432n;
        view.setLayoutParams(layoutParams6);
        this.f10429k = 1;
    }

    public RelativeLayout.LayoutParams l() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        if (this.f10426h) {
            layoutParams.setMarginStart(is4.a.b(b(), 16));
            layoutParams.bottomMargin = is4.a.b(b(), 16);
        }
        return layoutParams;
    }
}
