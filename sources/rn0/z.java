package rn0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.w6;
import nt0.x7;
import r53.i3;

/* loaded from: classes4.dex */
public final class z implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f347550a;

    public z(String str) {
        this.f347550a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        e65.b bVarC = e65.u.c();
        o3 o3VarFa = ((u1) ((i3) rg0.j1.s(i3.class))).fa();
        String str = this.f347550a;
        d3 d3VarN = o3VarFa.n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0 || !d3VarN.o2()) {
            m2.j("MicroMsg.AppMsgBizClickHandler", "contact do not exist.(username : %s)", str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 2, 1L, false);
            ((w6) x7.a()).a(str, "", new y(str, bVarC));
        } else {
            bVarC.c(Boolean.TRUE);
        }
        return Boolean.FALSE;
    }
}
