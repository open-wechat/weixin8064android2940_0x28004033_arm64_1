package i05;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.privacy.CommonSelectChatRoomUI;

/* loaded from: classes.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CommonSelectChatRoomUI f266009d;

    public a(CommonSelectChatRoomUI commonSelectChatRoomUI) {
        this.f266009d = commonSelectChatRoomUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f266009d.finish();
        return false;
    }
}
