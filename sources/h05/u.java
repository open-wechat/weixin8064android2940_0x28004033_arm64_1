package h05;

import com.tencent.mm.ui.contact.BizContactEntranceView;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.e8;

/* loaded from: classes7.dex */
public final class u implements e8 {

    /* renamed from: a */
    public final /* synthetic */ MvvmAddressUIFragment f257324a;

    public u(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257324a = mvvmAddressUIFragment;
    }

    @Override // com.tencent.mm.ui.contact.e8
    public final void a(boolean z16) {
        BizContactEntranceView bizContactEntranceView = this.f257324a.f193671t;
        if (bizContactEntranceView == null || bizContactEntranceView == null) {
            return;
        }
        bizContactEntranceView.c(!z16);
    }
}
