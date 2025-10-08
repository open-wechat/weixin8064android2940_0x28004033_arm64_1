package wu4;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.n;

/* loaded from: classes8.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public static final r4 a(d dVar) {
        dVar.getClass();
        Object value = ((n) j.f417544d).getValue();
        o.f(value, "getValue(...)");
        return (r4) value;
    }

    public final int b(String username) {
        o.g(username, "username");
        if (d3.E4(username)) {
            return 2;
        }
        if (d3.K3(username)) {
            return 3;
        }
        return w1.K(username) ? 4 : 1;
    }
}
