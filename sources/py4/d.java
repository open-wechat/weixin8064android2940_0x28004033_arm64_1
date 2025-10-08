package py4;

import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.adapter.m;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;

/* loaded from: classes7.dex */
public abstract class d {
    public static final boolean a(i8 oldMsg, i8 newMsg) {
        o.g(oldMsg, "oldMsg");
        o.g(newMsg, "newMsg");
        g gVar = m.f186799a;
        if (((cx4.a) ((n) m.f186799a).getValue()).f206761a.contains(Integer.valueOf(oldMsg.getType())) || !oldMsg.compareContent(newMsg)) {
            return false;
        }
        d8 d8Var = oldMsg.W1;
        d8 d8Var2 = newMsg.W1;
        return (d8Var != null || d8Var2 != null) ? (d8Var == null || d8Var2 == null) ? false : d8Var.U(d8Var2) : true;
    }
}
