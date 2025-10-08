package b45;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class g4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12106d;

    public g4(SelectConversationUI selectConversationUI) {
        this.f12106d = selectConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectConversationUI selectConversationUI = this.f12106d;
        if (selectConversationUI.f197628l2 && selectConversationUI.f197650y1) {
            return true;
        }
        selectConversationUI.f197650y1 = !selectConversationUI.f197650y1;
        selectConversationUI.S6().q(selectConversationUI.f197650y1);
        selectConversationUI.f193525h.q(selectConversationUI.f197650y1);
        selectConversationUI.W7();
        if (selectConversationUI.f197650y1) {
            selectConversationUI.setMMTitle(selectConversationUI.getString(R.string.ig6));
        } else {
            selectConversationUI.setMMTitle(selectConversationUI.getString(R.string.ig9));
        }
        selectConversationUI.V7();
        selectConversationUI.getClass();
        if (selectConversationUI.f197650y1 && selectConversationUI.B1) {
            com.tencent.mm.modelstat.b.b(selectConversationUI.M1, 7);
        }
        return true;
    }
}
