package sm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;

/* loaded from: classes4.dex */
public final class f1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357345d;

    public f1(HistoryCardListUI historyCardListUI) {
        this.f357345d = historyCardListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f357345d.finish();
        return false;
    }
}
