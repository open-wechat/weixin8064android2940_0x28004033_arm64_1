package h05;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.g0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257321d;

    public r(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257321d = mvvmAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((u1) ((i3) j1.s(i3.class))).fa().w("@social.black.android", null, null) > 0) {
            j1.u().d().x(y2.USERINFO_CHATONLY_ENTRANCE_BOOLEAN, Boolean.TRUE);
            MvvmAddressUIFragment mvvmAddressUIFragment = this.f257321d;
            g0 g0Var = mvvmAddressUIFragment.f193675x;
            if (g0Var != null) {
                g0Var.post(new q(mvvmAddressUIFragment));
            }
        }
    }
}
