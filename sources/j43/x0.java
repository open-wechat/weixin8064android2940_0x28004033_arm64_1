package j43;

import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryListView;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import tw4.k5;

/* loaded from: classes7.dex */
public class x0 implements k5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276790d;

    public x0(MassSendHistoryUI massSendHistoryUI) {
        this.f276790d = massSendHistoryUI;
    }

    @Override // tw4.k5
    public boolean E0() {
        MassSendHistoryListView massSendHistoryListView = this.f276790d.f139750e;
        View childAt = massSendHistoryListView.getChildAt(massSendHistoryListView.getFirstVisiblePosition());
        return childAt != null && childAt.getTop() == 0;
    }
}
