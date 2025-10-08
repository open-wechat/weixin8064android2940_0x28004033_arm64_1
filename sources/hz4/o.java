package hz4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.l6;
import hx4.a0;

/* loaded from: classes7.dex */
public class o implements fz4.f {

    /* renamed from: a */
    public final /* synthetic */ q f265925a;

    public o(q qVar) {
        this.f265925a = qVar;
    }

    public boolean a(i8 i8Var, i8 i8Var2) {
        q qVar = this.f265925a;
        nx4.c cVar = qVar.f265891b;
        if (cVar == null || cVar.f315255c.a(a0.class) == null) {
            return false;
        }
        l6 l6Var = (l6) ((a0) qVar.f265891b.f315255c.a(a0.class));
        l6Var.getClass();
        String str = qVar.f265892c;
        if (!(x8.K0(str) ? false : d3.a4(str))) {
            return false;
        }
        m2.j("MicroMsg.ChattingServiceNotifyComponent", "checkIfNeedGroupMsg", null);
        l6Var.m0();
        return l6Var.i0(i8Var, i8Var2);
    }
}
