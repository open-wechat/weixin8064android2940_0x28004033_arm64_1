package te2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.w3;

/* loaded from: classes6.dex */
public final class y0 implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f364130d;

    public y0(a1 a1Var) {
        this.f364130d = a1Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) throws Resources.NotFoundException {
        a1 a1Var = this.f364130d;
        com.tencent.mm.sdk.platformtools.m2.j(a1Var.f363852d, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        boolean z17 = i16 > 0;
        if (a1Var.f363856h == z17) {
            return;
        }
        a1Var.f363856h = z17;
        g gVar = a1Var.f363854f;
        if (gVar != null) {
            o2 o2Var = (o2) gVar;
            View view = o2Var.H;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            int dimensionPixelOffset = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36543dn);
            if (layoutParams2 != null) {
                if (z17) {
                    int i17 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
                    View view2 = o2Var.H;
                    int height = view2 != null ? view2.getHeight() : 0;
                    int[] iArr = new int[2];
                    View view3 = o2Var.f364008q;
                    if (view3 != null) {
                        view3.getLocationOnScreen(iArr);
                    }
                    int i18 = iArr[1];
                    View view4 = o2Var.f364008q;
                    int height2 = view4 != null ? view4.getHeight() : 0;
                    int i19 = ((i17 - dimensionPixelOffset) - height) - (i18 + height2);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", "adjustConfirmBtnLayout screenHeight:" + i17 + ", bottomSpaceHeight:" + dimensionPixelOffset + ", confirmBtnContainerH:" + height + ",descContainerY:" + i18 + ",itemHeight:" + height2 + ",leftHeight:" + i19 + ",height:" + i16, null);
                    if (height == 0 || i18 == 0 || i19 <= i16) {
                        View view5 = o2Var.f364005p;
                        if (view5 != null) {
                            int id6 = view5.getId();
                            layoutParams2.removeRule(2);
                            layoutParams2.removeRule(12);
                            layoutParams2.addRule(3, id6);
                            layoutParams2.bottomMargin = 0;
                        }
                    } else {
                        layoutParams2.removeRule(2);
                        layoutParams2.removeRule(3);
                        layoutParams2.addRule(12);
                        layoutParams2.bottomMargin = i16;
                    }
                } else {
                    layoutParams2.removeRule(2);
                    layoutParams2.removeRule(3);
                    layoutParams2.addRule(12);
                    layoutParams2.bottomMargin = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36544dp);
                }
                View view6 = o2Var.H;
                ViewParent parent = view6 != null ? view6.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.updateViewLayout(o2Var.H, layoutParams2);
                }
            }
        }
    }
}
