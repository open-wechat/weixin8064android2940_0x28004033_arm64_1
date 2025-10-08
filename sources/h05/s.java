package h05;

import com.tencent.mm.ui.contact.BizContactEntranceView;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.d8;
import com.tencent.mm.ui.contact.f8;

/* loaded from: classes7.dex */
public final class s implements d8 {

    /* renamed from: a */
    public final /* synthetic */ MvvmAddressUIFragment f257322a;

    public s(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257322a = mvvmAddressUIFragment;
    }

    @Override // com.tencent.mm.ui.contact.d8
    public final void a(int i16) {
        MvvmAddressUIFragment mvvmAddressUIFragment = this.f257322a;
        f8 f8Var = mvvmAddressUIFragment.f193677z;
        if (f8Var == null || mvvmAddressUIFragment.f193671t == null) {
            return;
        }
        if (i16 <= 0) {
            if (f8Var != null) {
                f8Var.setVisibility(8);
            }
            BizContactEntranceView bizContactEntranceView = mvvmAddressUIFragment.f193671t;
            if (bizContactEntranceView != null) {
                bizContactEntranceView.c(true);
                return;
            }
            return;
        }
        if (f8Var != null) {
            f8Var.setVisibility(0);
        }
        BizContactEntranceView bizContactEntranceView2 = mvvmAddressUIFragment.f193671t;
        if (bizContactEntranceView2 != null) {
            bizContactEntranceView2.c(false);
        }
    }
}
