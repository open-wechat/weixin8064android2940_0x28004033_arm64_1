package ee3;

import bv4.n0;
import ce3.r;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import java.util.Map;
import r53.i3;
import rg0.j1;
import wq4.b4;

/* loaded from: classes.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f220755d;

    /* renamed from: e */
    public final /* synthetic */ p0 f220756e;

    public i(j jVar, Map map, p0 p0Var) {
        this.f220755d = map;
        this.f220756e = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f220755d;
        String str = (String) map.get(".sysmsg.pat.fromusername");
        String str2 = (String) map.get(".sysmsg.pat.chatusername");
        String str3 = (String) map.get(".sysmsg.pat.pattedusername");
        String str4 = (String) map.get(".sysmsg.pat.template");
        m2.j("PatMsgListener", "fromUser: %s, chatUser: %s, pattedUser: %s, template:%s", str, str2, str3, str4);
        if (((r) n0.c(r.class)).ga()) {
            k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
            p0 p0Var = this.f220756e;
            if (k8VarKa.Ra(p0Var.f66635a.f395294r)) {
                m2.s("PatMsgListener", "ignore insert, msg %d should be deleted!", Long.valueOf(p0Var.f66635a.f395294r));
                return;
            }
            ce3.l lVar = (ce3.l) n0.c(ce3.l.class);
            b4 b4Var = p0Var.f66635a;
            lVar.Ma(str2, str, str3, str4, b4Var.f395291o, b4Var.f395294r);
        }
    }
}
