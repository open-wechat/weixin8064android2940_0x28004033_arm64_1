package os;

import com.tencent.mm.storage.i8;
import ct4.a0;
import ct4.f;
import ct4.r;
import ct4.v;
import ct4.z;
import hs.f0;
import hs.g0;
import kotlin.jvm.internal.o;
import wq4.cm5;
import ym4.j;

/* loaded from: classes7.dex */
public final class a extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @dt4.a
    public final ft4.b end(z state, g0 action) {
        o.g(state, "state");
        o.g(action, "action");
        cm5 cm5Var = action.f264643b;
        if (cm5Var == null) {
            return new v(null, 1, null);
        }
        z zVar = new z();
        zVar.l("AppMsgResponse", cm5Var);
        return new a0(zVar);
    }

    @Override // ct4.f
    public ft4.b l(z state) {
        o.g(state, "state");
        return new f0((i8) state.i("MsgInfo"), (j) state.i("AppMsgObj"));
    }
}
