package p03;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import bv4.n0;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.sdk.platformtools.m2;
import e64.j0;
import i40.d0;
import i40.g0;
import kotlin.jvm.internal.o;
import s44.o0;

/* loaded from: classes8.dex */
public final class b extends o0 {
    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        j0 j0Var;
        if (context == null || (j0Var = this.f351847b) == null || !o.b(j0Var.f219189d, "17")) {
            return false;
        }
        byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
        v03.a aVar = new v03.a();
        aVar.parseFrom(bArrDecode);
        d0 d0Var = new d0();
        String str = aVar.f377725f;
        if (str == null || str.length() == 0) {
            d0Var.f266634o = R.anim.f34733ea;
            d0Var.f266635p = R.anim.f34736ed;
        } else if (o.b(aVar.f377725f, "modal")) {
            d0Var.f266634o = R.anim.f34723e0;
            d0Var.f266635p = R.anim.f34724e1;
        } else if (o.b(aVar.f377725f, FlattProperty.PROC_PUSH)) {
            d0Var.f266634o = R.anim.f34733ea;
            d0Var.f266635p = R.anim.f34736ed;
        }
        d0Var.f266620a = aVar.f377723d;
        d0Var.f266621b = aVar.f377724e;
        d0Var.f266628i = aVar.f377726g ? 1 : 0;
        d0Var.f266623d = Boolean.valueOf(aVar.f377728i);
        d0Var.f266629j = aVar.f377727h;
        d0Var.f266625f = aVar.f377729m;
        m2.j("MicroMsg.LiteAppStatusProvider", "doJumpSource appId:" + d0Var.f266620a + " page:" + d0Var.f266621b, null);
        ((i) ((g0) n0.c(g0.class))).de(context, d0Var, new a());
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
