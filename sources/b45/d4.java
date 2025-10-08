package b45;

import android.view.MenuItem;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.wework.api.IWWAPI;

/* loaded from: classes7.dex */
public class d4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12026d;

    public d4(SelectConversationUI selectConversationUI) {
        this.f12026d = selectConversationUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        SelectConversationUI selectConversationUI = this.f12026d;
        if (itemId == 1) {
            SelectConversationUI.n7(selectConversationUI, IWWAPI.WWAppType.WwAppTypeWxwork);
        } else {
            if (itemId != 2) {
                return;
            }
            SelectConversationUI.n7(selectConversationUI, IWWAPI.WWAppType.WwAppTypeLocal);
        }
    }
}
