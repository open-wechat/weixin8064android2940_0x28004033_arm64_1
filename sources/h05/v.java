package h05;

import com.tencent.mm.ui.contact.address.AddressLiveList;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import pb3.n0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MvvmAddressUIFragment mvvmAddressUIFragment) {
        super(0);
        this.f257325d = mvvmAddressUIFragment;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmAddressUIFragment mvvmAddressUIFragment = this.f257325d;
        return new AddressLiveList((qb3.f) ((oh5.n) mvvmAddressUIFragment.H).getValue(), new n0(), mvvmAddressUIFragment);
    }
}
