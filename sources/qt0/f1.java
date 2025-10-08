package qt0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f7;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.q3;
import java.util.Set;
import nt0.b2;
import nt0.n8;

/* loaded from: classes7.dex */
public class f1 implements f7 {
    @Override // com.tencent.mm.storage.f7
    public int g0(d3 d3Var, boolean z16) {
        return 0;
    }

    @Override // com.tencent.mm.storage.f7
    public d3 get(String str) {
        return null;
    }

    @Override // com.tencent.mm.storage.f7
    public void o0(h7 h7Var, d3 d3Var) {
        String strH1 = d3Var.h1();
        if (d3.E3(d3Var.h1())) {
            d3Var.c2(d3.K4(d3Var.h1()));
        }
        if (x8.K0(d3Var.Y0())) {
            d3Var.W1(yy0.k.b(d3Var.S0()));
        }
        if (x8.K0(d3Var.Z0())) {
            d3Var.X1(yy0.k.a(d3Var.S0()));
        }
        if (x8.K0(d3Var.I0())) {
            d3Var.C1(yy0.k.b(d3Var.F0()));
        }
        if (x8.K0(d3Var.G0())) {
            d3Var.A1(yy0.k.a(d3Var.F0()));
        }
        Set set = b2.f314095a;
        boolean z16 = false;
        if (d3.E4(d3Var.h1()) && d3Var.u2()) {
            z16 = true;
        }
        if (z16) {
            d3Var.Y1(43);
            d3Var.W1(yy0.k.b(d3Var.k2()));
            d3Var.X1(yy0.k.a(d3Var.k2()));
            d3Var.A1(yy0.k.a(d3Var.l2()));
            d3Var.C1(d3Var.l2());
            return;
        }
        if (b2.B(strH1)) {
            d3Var.Q2();
            d3Var.W2(4);
            d3Var.Y1(33);
            d3Var.c2(strH1);
            d3Var.Q2();
            nt0.h7.c(d3Var);
            d3Var.V2();
        }
        if (d3Var.w2()) {
            d3Var.Y1(d3Var.h2());
        }
        if (d3.b4(strH1)) {
            m2.j("MicroMsg.MMCore", "update official account helper showhead %d", 31);
            d3Var.Y1(31);
        }
        if (d3Var.r2()) {
            ((q3) n8.b().s()).R(new String[]{strH1}, "@blacklist");
        }
        d3Var.Y0();
    }
}
