package k13;

import com.tencent.mm.sdk.platformtools.m2;
import s53.d0;
import s53.e0;

/* loaded from: classes10.dex */
public class z implements s53.a0 {
    @Override // s53.a0
    public void T0(e0 e0Var, d0 d0Var) {
        j13.m mVarMa = j13.m.ma();
        mVarMa.getClass();
        if (d0Var.f351945b.equals("delete")) {
            String str = d0Var.f351944a;
            m2.j("MicroMsg.SubCoreLuckyMoney", "update red flag when delete msg: %s", str);
            mVarMa.Ia(str);
        }
    }
}
