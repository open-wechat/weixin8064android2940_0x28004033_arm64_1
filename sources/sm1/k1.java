package sm1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import java.util.List;

/* loaded from: classes4.dex */
public final class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f357385e;

    public k1(HistoryCardListUI historyCardListUI, List list) {
        this.f357384d = historyCardListUI;
        this.f357385e = list;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        HistoryCardListUI historyCardListUI = this.f357384d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) historyCardListUI.getContext(), 1, false);
        i1Var.f198461i = new i1(this.f357385e);
        i1Var.f198469q = new j1(historyCardListUI);
        i1Var.u();
        return false;
    }
}
