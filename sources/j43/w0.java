package j43;

import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryListView;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import tw4.j5;

/* loaded from: classes7.dex */
public class w0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276787d;

    public w0(MassSendHistoryUI massSendHistoryUI) {
        this.f276787d = massSendHistoryUI;
    }

    @Override // tw4.j5
    public boolean x5() {
        MassSendHistoryUI massSendHistoryUI = this.f276787d;
        MassSendHistoryListView massSendHistoryListView = massSendHistoryUI.f139750e;
        View childAt = massSendHistoryListView.getChildAt(massSendHistoryListView.getChildCount() - 1);
        return childAt != null && childAt.getBottom() <= massSendHistoryUI.f139750e.getHeight() && massSendHistoryUI.f139750e.getLastVisiblePosition() == massSendHistoryUI.f139750e.getAdapter().getCount() - 1;
    }
}
