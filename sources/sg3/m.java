package sg3;

import android.view.MenuItem;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;

/* loaded from: classes3.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356032d;

    public m(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356032d = facingCreateChatRoomAllInOneUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f356032d.finish();
        return false;
    }
}
