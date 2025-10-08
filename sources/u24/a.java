package u24;

import com.tencent.mm.plugin.subapp.ui.autoadd.AutoAddFriendUI;
import y45.u1;

/* loaded from: classes9.dex */
public class a implements u1 {

    /* renamed from: a */
    public final /* synthetic */ AutoAddFriendUI f369192a;

    public a(AutoAddFriendUI autoAddFriendUI) {
        this.f369192a = autoAddFriendUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        AutoAddFriendUI autoAddFriendUI = this.f369192a;
        if (z16) {
            autoAddFriendUI.f162266i |= 2097152;
        } else {
            autoAddFriendUI.f162266i &= -2097153;
        }
        autoAddFriendUI.f162265h.put(32, z16 ? 1 : 2);
    }
}
