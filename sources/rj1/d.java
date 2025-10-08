package rj1;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.cj;
import wq4.x86;

/* loaded from: classes8.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        LinkedList linkedList = nk1.a.a().f412341d;
        x86 x86Var = linkedList != null ? (x86) linkedList.getFirst() : null;
        if (x86Var == null) {
            return;
        }
        String str = "export/xxx" + System.currentTimeMillis();
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        cj cjVar = new cj();
        cjVar.f396447d = x86Var.f414101d;
        cjVar.f396448e = str;
        cjVar.f396449f = 20;
        zVar.u(cjVar);
        zVar.v(x86Var.f414101d, str);
        co.a.makeText(a3.f181960a, "Success!", 1).show();
        cv.f0.f206210a.a();
    }

    public final void b() {
        if (!i.f346490c) {
            m2.s("MicroMsg.BizProcessorCommand", "should not autoReboot now.", null);
            return;
        }
        co.a.makeText(a3.f181960a, "Success! WeChat will kill self in 1 second...", 1).show();
        rd5.u0 u0Var = rd5.t0.f344539d;
        c cVar = c.f346472d;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(cVar, 1000L, false);
    }
}
