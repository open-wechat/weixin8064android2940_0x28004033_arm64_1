package sm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import java.util.List;
import tw4.t4;
import wq4.fr;

/* loaded from: classes4.dex */
public final class j1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357377d;

    public j1(HistoryCardListUI historyCardListUI) {
        this.f357377d = historyCardListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        k kVar = this.f357377d.f90044o;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        androidx.lifecycle.j0 j0Var = kVar.f357379e;
        List list = (List) kVar.f357378d.getValue();
        j0Var.postValue(list != null ? (fr) list.get(i16) : null);
    }
}
