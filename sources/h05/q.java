package h05;

import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.g0;

/* loaded from: classes7.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmAddressUIFragment f257320d;

    public q(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257320d = mvvmAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = this.f257320d.f193675x;
        if (g0Var != null) {
            g0Var.setVisible(true);
        }
    }
}
