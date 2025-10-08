package h05;

import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.o3;
import com.tencent.mm.ui.contact.p3;

/* loaded from: classes7.dex */
public final class t implements o3 {

    /* renamed from: a */
    public final /* synthetic */ MvvmAddressUIFragment f257323a;

    public t(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257323a = mvvmAddressUIFragment;
    }

    @Override // com.tencent.mm.ui.contact.o3
    public final void a(int i16) {
        p3 p3Var = this.f257323a.A;
        if (p3Var == null) {
            return;
        }
        if (i16 <= 0) {
            if (p3Var == null) {
                return;
            }
            p3Var.setVisibility(8);
        } else {
            if (p3Var == null) {
                return;
            }
            p3Var.setVisibility(0);
        }
    }
}
