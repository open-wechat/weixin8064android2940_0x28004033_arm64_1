package xf4;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletMaxHeightLinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class l0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423087d;

    public l0(s0 s0Var) {
        this.f423087d = s0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        s0 s0Var = this.f423087d;
        LinearLayout linearLayout = s0Var.f423163o;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("headerView");
            throw null;
        }
        int height = linearLayout.getHeight();
        LinearLayout linearLayout2 = s0Var.f423168t;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("buttonLayout");
            throw null;
        }
        int height2 = linearLayout2.getHeight();
        int iK = is4.a.k(s0Var.f423155d);
        int iP = oj.p(s0Var.f423155d);
        int iB = is4.a.b(s0Var.f423155d, 56);
        int iB2 = ((((iK + iP) - iB) - height) - height2) - is4.a.b(s0Var.f423155d, 64);
        StringBuilder sb6 = new StringBuilder("onGlobalLayout: ");
        sb6.append(iK);
        sb6.append('+');
        sb6.append(iP);
        sb6.append('-');
        sb6.append(iB);
        sb6.append('-');
        sb6.append(height);
        sb6.append('-');
        sb6.append(height2);
        sb6.append(" max:");
        sb6.append(iB2);
        sb6.append(" now:");
        RecyclerView recyclerView = s0Var.B;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("dayListView");
            throw null;
        }
        sb6.append(recyclerView.getHeight());
        m2.j("MicroMsg.WalletComplexDatePicker", sb6.toString(), null);
        WalletMaxHeightLinearLayout walletMaxHeightLinearLayout = s0Var.f423165q;
        if (walletMaxHeightLinearLayout == null) {
            kotlin.jvm.internal.o.o("sectionLayout");
            throw null;
        }
        walletMaxHeightLinearLayout.setMaxHeightPx(iB2);
        a1 a1Var = s0Var.f423154J;
        if (a1Var != null) {
            float fC = (((is4.a.c(s0Var.f423155d, iB2) - 56) - 54) - 52) - ((a1Var.f423014n + 17) * ((((ArrayList) s0Var.E).size() - 2) - ((j1) ph5.n0.g0(s0Var.E)).f423078b));
            if (fC > 0.0f) {
                a1Var.f423013m = (int) fC;
            }
            m2.j("MicroMsg.WalletComplexDatePicker", "onGlobalLayout last is " + fC, null);
        }
        View view = s0Var.f423156e;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        } else {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
    }
}
