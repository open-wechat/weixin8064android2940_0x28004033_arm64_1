package h05;

import c75.r;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import h05.f;
import pb3.t0;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257315d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MvvmAddressUIFragment mvvmAddressUIFragment) {
        super(0);
        this.f257315d = mvvmAddressUIFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MvvmAddressUIFragment.S;
        t0 t0Var = new t0(this.f257315d.e0(), new c75.s() { // from class: com.tencent.mm.ui.contact.address.MvvmAddressUIFragment$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return new f();
            }
        }, false, 4, null);
        t0Var.setHasStableIds(true);
        return t0Var;
    }
}
