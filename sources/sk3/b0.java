package sk3;

import com.tencent.mm.sdk.platformtools.m2;
import s53.e0;

/* loaded from: classes9.dex */
public class b0 implements s53.a0 {
    @Override // s53.a0
    public void T0(e0 e0Var, s53.d0 d0Var) {
        rk3.p pVarDa = rk3.p.da();
        pVarDa.getClass();
        if (d0Var.f351945b.equals("delete")) {
            String str = d0Var.f351944a;
            m2.j("MicroMsg.SubCoreRemittance", "update red flag when delete msg: %s", str);
            pVarDa.Ba(str, null, null);
        }
    }
}
