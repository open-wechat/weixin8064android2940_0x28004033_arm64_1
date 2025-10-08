package km3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.ringtone.widget.at.RingtoneAtSomeoneSearchDataSource;
import com.tencent.mm.storage.d3;
import es2.x;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.List;
import ph5.c0;
import r53.i3;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class q implements x {

    /* renamed from: d */
    public final qb3.c f291517d;

    /* renamed from: e */
    public final k0 f291518e;

    /* renamed from: f */
    public final /* synthetic */ RingtoneAtSomeoneSearchDataSource f291519f;

    public q(RingtoneAtSomeoneSearchDataSource ringtoneAtSomeoneSearchDataSource, qb3.c request, k0 channel) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f291519f = ringtoneAtSomeoneSearchDataSource;
        this.f291517d = request;
        this.f291518e = channel;
    }

    @Override // es2.x
    public void H0(u uVar) {
        if (uVar != null) {
            if ((kotlin.jvm.internal.o.b(uVar.f233127b, this.f291519f.f149246e) ? uVar : null) != null) {
                int i16 = uVar.f233128c;
                k0 k0Var = this.f291518e;
                boolean z16 = true;
                if (i16 != 0) {
                    zk5.s.a(k0Var, null, 1, null);
                    return;
                }
                qb3.d dVar = new qb3.d(this.f291517d);
                List list = uVar.f233130e;
                if (list != null) {
                    int i17 = 0;
                    for (Object obj : list) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            c0.p();
                            throw null;
                        }
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(((w) obj).f233145e, z16);
                        ArrayList arrayList = dVar.f335204c;
                        kotlin.jvm.internal.o.d(d3VarN);
                        p pVar = new p(i17, d3VarN, 1, null, 8, null);
                        pVar.f291512g = uVar.f233129d;
                        arrayList.add(pVar);
                        z16 = true;
                        i17 = i18;
                    }
                }
                k0Var.g(dVar);
            }
        }
    }
}
