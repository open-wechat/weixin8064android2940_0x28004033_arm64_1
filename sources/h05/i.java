package h05;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import com.tencent.mm.ui.contact.p3;
import r53.z2;

/* loaded from: classes7.dex */
public final class i implements z2 {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257309d;

    public i(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257309d = mvvmAddressUIFragment;
    }

    @Override // r53.z2
    public void f(d3 d3Var) {
        m2.j("MicroMsg.MvvmAddressUIFragment.IContactRelationUpdateCallback", "beforeAddOpenIMContact", null);
        p3 p3Var = this.f257309d.A;
        if (p3Var != null) {
            p3Var.b();
        }
    }

    @Override // r53.z2
    public void p(d3 d3Var) {
        m2.j("MicroMsg.MvvmAddressUIFragment.IContactRelationUpdateCallback", "beforeAddContact", null);
    }

    @Override // r53.z2
    public void r(d3 d3Var) {
        m2.j("MicroMsg.MvvmAddressUIFragment.IContactRelationUpdateCallback", "beforeDelOpenIMContact", null);
        p3 p3Var = this.f257309d.A;
        if (p3Var != null) {
            p3Var.b();
        }
    }

    @Override // r53.z2
    public void v(d3 d3Var) {
        m2.j("MicroMsg.MvvmAddressUIFragment.IContactRelationUpdateCallback", "beforeDelContact", null);
    }
}
