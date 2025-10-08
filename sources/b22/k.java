package b22;

import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import oe2.o1;
import oe2.p1;
import oe2.s0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes2.dex */
public class k extends q {

    /* renamed from: g, reason: collision with root package name */
    public ImageView f11272g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f11273h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f11274i;

    /* renamed from: m, reason: collision with root package name */
    public int f11275m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11276n;

    /* renamed from: o, reason: collision with root package name */
    public de5.c f11277o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11278p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.q
    public void B3(int i16, String str) {
        de5.c cVar = this.f11277o;
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    @Override // b22.q
    public void D3() {
        super.D3();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type android.app.Activity");
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.f11275m = displayMetrics.widthPixels;
    }

    @Override // b22.q
    public void E3() {
        super.E3();
        this.f11272g = (ImageView) getActivity().findViewById(R.id.f39324ih);
        this.f11273h = (ImageView) getActivity().findViewById(R.id.f39327ik);
        this.f11274i = (ViewGroup) getActivity().findViewById(R.id.f39326ij);
        J3();
        int i16 = (int) (this.f11275m * 1.3333334f);
        ImageView imageView = this.f11273h;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = i16;
        ImageView imageView2 = this.f11273h;
        if (imageView2 == null) {
            return;
        }
        imageView2.setLayoutParams(layoutParams);
    }

    @Override // b22.q
    public void G3(com.tencent.mm.protobuf.f fVar) {
        if (this.f11276n) {
            return;
        }
        super.G3(fVar);
        if (o1()) {
            N3(r1());
        } else {
            M3(false);
        }
        this.f11276n = true;
    }

    public void J3() {
        ImageView imageView = this.f11272g;
        if (imageView != null) {
            imageView.post(new f(imageView, this));
        }
    }

    public void K3(boolean z16) {
        ViewGroup viewGroup;
        m2.j("Finder.FinderTopicCoverUIC", "adjustView : ignoreCover " + z16, null);
        if (o1() && (viewGroup = this.f11274i) != null) {
            viewGroup.setVisibility(0);
        }
        if (!z16 && o1()) {
            N3(r1());
        }
        this.f11278p = true;
    }

    public int L3(int i16) {
        return (int) (i16 * 1.3333334f);
    }

    public final void M3(boolean z16) {
        if (this.f11278p) {
            K3(z16);
            return;
        }
        FrameLayout frameLayout = this.f11290e;
        if (frameLayout != null) {
            frameLayout.post(new h(this, z16));
        }
    }

    public final void N3(String str) {
        ImageView imageView = this.f11272g;
        if (imageView != null) {
            s0 s0Var = new s0(str);
            p1 p1Var = p1.f319052a;
            gj0.c cVarA = p1Var.e().a(s0Var);
            cVarA.h(p1Var.h(o1.f319039u));
            cVarA.f247285d = new j(str, this, imageView);
            cVarA.c(imageView);
        }
        m2.j("Finder.FinderTopicCoverUIC", "forceCampaignVisible: ", null);
        de5.c cVar = this.f11277o;
        if (cVar != null) {
            cVar.cancel(false);
        }
        u0 u0Var = t0.f344539d;
        g gVar = new g(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.f11277o = t0Var.z(gVar, 2000L, false);
    }

    @Override // b22.q, b22.p
    public void p1() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(true);
        ViewGroup viewGroup = this.f11274i;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ImageView imageView = this.f11273h;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f11272g;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(0);
    }

    @Override // b22.q, b22.p
    public void setNormalStyle() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(oj.C());
        ViewGroup viewGroup = this.f11274i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
