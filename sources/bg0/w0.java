package bg0;

import com.tencent.mm.sdk.platformtools.i9;

/* loaded from: classes9.dex */
public class w0 implements uf0.b {

    /* renamed from: a */
    public final /* synthetic */ b1 f15381a;

    public w0(b1 b1Var) {
        this.f15381a = b1Var;
    }

    @Override // uf0.b
    public Object getData() {
        Integer num = (Integer) rg0.j1.u().d().l(9, null);
        if (i9.MeSetPrivacyAddByQQ.h() || num == null || num.intValue() == 0) {
            return Boolean.FALSE;
        }
        b1 b1Var = this.f15381a;
        return Boolean.valueOf((b1.b(b1Var, 8) && b1.b(b1Var, 16)) ? false : true);
    }
}
