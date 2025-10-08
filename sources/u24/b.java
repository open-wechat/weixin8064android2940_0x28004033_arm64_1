package u24;

import com.tencent.mm.plugin.subapp.ui.autoadd.AutoAddFriendUI;
import y45.u1;

/* loaded from: classes9.dex */
public class b implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoAddFriendUI f369193a;

    public b(AutoAddFriendUI autoAddFriendUI) {
        this.f369193a = autoAddFriendUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        AutoAddFriendUI autoAddFriendUI = this.f369193a;
        if (z16) {
            autoAddFriendUI.f162266i |= 32;
        } else {
            autoAddFriendUI.f162266i &= -33;
        }
        autoAddFriendUI.f162265h.put(4, z16 ? 1 : 2);
    }
}
