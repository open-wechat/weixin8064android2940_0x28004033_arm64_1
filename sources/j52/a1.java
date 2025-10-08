package j52;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a1 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f276896d;

    public a1(v1 v1Var) {
        this.f276896d = v1Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        v1 v1Var = this.f276896d;
        com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        qc2.f0 f0Var = (qc2.f0) ((oh5.n) v1Var.f277265w).getValue();
        if (((LiveBottomSheetPanel) ((oh5.n) f0Var.f335456c).getValue()).isShowing) {
            Integer numValueOf = Integer.valueOf(f0Var.f335475v);
            int iIntValue = numValueOf.intValue();
            if (!(iIntValue >= 0 && iIntValue < ((qc2.p) ((oh5.n) f0Var.f335461h).getValue()).getItemCount())) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue2 = numValueOf.intValue();
                oh5.g gVar = f0Var.f335460g;
                ViewGroup.LayoutParams layoutParams = ((WxRecyclerView) ((oh5.n) gVar).getValue()).getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(f0Var.f335455b, "[onKeyBoardChange], height = " + i16 + ", pos = " + iIntValue2, null);
                    layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, i16);
                    ((WxRecyclerView) ((oh5.n) gVar).getValue()).setLayoutParams(layoutParams2);
                    if (i16 > 0) {
                        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVar).getValue();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(iIntValue2));
                        Collections.reverse(arrayList);
                        ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView", "onKeyBoardChange", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                        wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView", "onKeyBoardChange", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                }
            }
        }
    }
}
