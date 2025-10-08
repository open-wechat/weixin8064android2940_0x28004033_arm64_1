package od2;

import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.List;

/* loaded from: classes7.dex */
public final class d8 extends com.tencent.mm.ui.contact.e5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(MMBaseSelectContactUI selectContactUI, List list, boolean z16) {
        super(selectContactUI, list, z16, 0);
        kotlin.jvm.internal.o.g(selectContactUI, "selectContactUI");
    }

    @Override // com.tencent.mm.ui.contact.e5, d90.z0
    public com.tencent.mm.ui.contact.item.d a(int i16, int i17) {
        w4 w4Var = new w4(i17);
        w4Var.B = this.f194112d.getActivity().getResources().getString(i16);
        return w4Var;
    }

    @Override // com.tencent.mm.ui.contact.e5, d90.z0
    public com.tencent.mm.ui.contact.item.d d(int i16) {
        d90.a1 a1Var = this.f193755m;
        int i17 = (i16 - ((c90.o0) a1Var).f20958f) - 1;
        j6 j6Var = new j6(i16);
        j6Var.f193925p = ((c90.o0) a1Var).f20966n;
        kotlin.jvm.internal.o.e(a1Var, "null cannot be cast to non-null type com.tencent.mm.feature.selectcontact.api.IMMSearchContactDelegateExt");
        j6Var.D = (fs2.w) ((c90.o0) ((d90.c1) a1Var)).f20963k.get(i17);
        j6Var.f193914e = this.f194114f;
        return j6Var;
    }
}
