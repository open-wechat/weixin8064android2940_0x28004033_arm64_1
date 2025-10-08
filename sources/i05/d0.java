package i05;

import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.privacy.FinderBlockListUI;

/* loaded from: classes7.dex */
public class d0 extends y {

    /* renamed from: s */
    public final /* synthetic */ FinderBlockListUI f266021s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderBlockListUI finderBlockListUI, k4 k4Var) {
        super(finderBlockListUI, k4Var);
        this.f266021s = finderBlockListUI;
    }

    @Override // i05.y
    public com.tencent.mm.ui.contact.item.d t(int i16, String str) {
        com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
        n0Var.f193980x = str;
        return n0Var;
    }

    @Override // i05.y
    public String v() {
        int i16 = this.f266021s.G;
        if (i16 == 2) {
            return "@finder.block.my.liked.android";
        }
        if (i16 == 1) {
            return "@finder.block.his.liked.android";
        }
        return null;
    }
}
