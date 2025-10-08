package sm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class z0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357435d;

    public z0(HistoryCardListUI historyCardListUI) {
        this.f357435d = historyCardListUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        int i16 = HistoryCardListUI.f90041s;
        HistoryCardListUI historyCardListUI = this.f357435d;
        historyCardListUI.getClass();
        if (bool == null) {
            return;
        }
        r3 r3VarG = null;
        if (bool.booleanValue()) {
            r3VarG = r3.g(historyCardListUI.getContext(), historyCardListUI.getString(R.string.f46576zq), true, 3, null);
        } else {
            r3 r3Var = historyCardListUI.f90047r;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        historyCardListUI.f90047r = r3VarG;
    }
}
