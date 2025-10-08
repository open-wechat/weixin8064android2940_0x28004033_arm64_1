package ny;

import gf5.g6;
import gf5.x5;
import jy.b;
import jy.c;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class a extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public boolean a(np.a context, x5 jumpInfo) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        return true;
    }

    @Override // jy.b
    public void c(np.a context, x5 jumpInfo, g6 g6Var, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        callback.c();
    }
}
