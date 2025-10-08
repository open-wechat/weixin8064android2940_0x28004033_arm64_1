package t62;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import r62.u;
import tb2.e;
import wq4.ku1;
import zd2.t4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class c extends u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e liveContext) {
        super(liveContext);
        o.g(liveContext, "liveContext");
    }

    @Override // r62.u
    public void d(LinkedList msgList) {
        o.g(msgList, "msgList");
        e eVar = this.f342855a;
        ((t4) eVar.a(t4.class)).f444088i.clear();
        ((t4) eVar.a(t4.class)).f444088i.addAll(msgList);
    }

    @Override // r62.u
    public boolean e(ku1 appMsg) {
        o.g(appMsg, "appMsg");
        v0 v0Var = (v0) this.f342855a.a(v0.class);
        return !v0Var.f444212r4.contains(appMsg.getString(9));
    }

    @Override // r62.u
    public int[] f() {
        return new int[]{10017};
    }
}
