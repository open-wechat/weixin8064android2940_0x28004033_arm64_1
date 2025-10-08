package od2;

import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.List;

/* loaded from: classes7.dex */
public final class k6 extends com.tencent.mm.ui.contact.e5 {
    public k6(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16) {
        super(mMBaseSelectContactUI, list, z16, 0);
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
