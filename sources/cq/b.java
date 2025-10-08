package cq;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import kotlin.jvm.internal.o;
import wq4.ph0;
import wq4.qh0;
import yy0.j1;

/* loaded from: classes8.dex */
public final class b extends i {
    public b(String groupId, int i16, String str) {
        o.g(groupId, "groupId");
        ph0 ph0Var = new ph0();
        qh0 qh0Var = new qh0();
        ph0Var.f407373f = 0;
        ph0Var.f407371d = groupId;
        ph0Var.f407374g = i16;
        ph0Var.f407372e = null;
        ph0Var.f407375h = !x8.K0(str) ? 1 : 0;
        ph0Var.f407376i = j1.h(str, false);
        l lVar = new l();
        lVar.f66574a = ph0Var;
        lVar.f66575b = qh0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/exchangeemotionpack";
        lVar.f66577d = v2helper.EMethodSetNgStrength;
        lVar.f66578e = 213;
        lVar.f66579f = 1000000213;
        k(lVar.a());
    }
}
