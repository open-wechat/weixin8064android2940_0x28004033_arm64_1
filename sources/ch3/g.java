package ch3;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.Map;
import nt0.bc;
import wk5.n0;
import yy0.j1;

/* loaded from: classes7.dex */
public final class g implements bc {

    /* renamed from: d */
    public final /* synthetic */ m f23829d;

    public g(m mVar) {
        this.f23829d = mVar;
    }

    @Override // nt0.bc
    public void D0(p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        String strG = j1.g(addMsgInfo.f66635a.f395287h);
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC != null && kotlin.jvm.internal.o.b(mapC.get(".sysmsg.addcontact.type"), "1")) {
            String str = (String) mapC.get(".sysmsg.addcontact.username");
            String str2 = (String) mapC.get(".sysmsg.addcontact.encryptusername");
            if (!(str == null || n0.K(str))) {
                if (!(str2 == null || n0.K(str2))) {
                    d3 d3Var = new d3();
                    d3Var.c2(str);
                    d3Var.P1(str2);
                    this.f23829d.e(d3Var);
                    return;
                }
            }
            m2.e("MicroMsg.RadarAddContact", "error! server return incorrect content! : %s", strG);
        }
    }

    @Override // nt0.bc
    public void U0(r0 r0Var) {
        throw new oh5.k("An operation is not implemented: not implemented");
    }
}
