package h64;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import e64.y1;
import mh4.d2;

/* loaded from: classes9.dex */
public final class q1 extends s44.o0 {
    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        e64.j0 j0Var = this.f351847b;
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "9")) {
            return false;
        }
        d2 d2Var = new d2();
        d2Var.f305075a = context;
        d2Var.f305076b = 92;
        try {
            byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
            y1 y1Var = new y1();
            y1Var.parseFrom(bArrDecode);
            d2Var.f305078d = y1Var.f219394d;
        } catch (Throwable th6) {
            m2.n("WebSearchStatusService", th6, "doJumpSource err", new Object[0]);
        }
        q10.q qVar = (q10.q) bv4.n0.c(q10.q.class);
        int i16 = d2Var.f305076b;
        ((o10.u) qVar).getClass();
        d2Var.f305079e = es2.n.k(i16);
        d2Var.f305080f = true;
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
        return true;
    }

    @Override // s44.o0
    public boolean j() {
        return false;
    }

    @Override // s44.o0
    public void n() {
    }
}
