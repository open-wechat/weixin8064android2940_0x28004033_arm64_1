package fd0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.storage.m2;
import com.tencent.mm.storage.d3;
import cw3.q0;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class a {
    public static final boolean a(String str) {
        o.g(str, "<this>");
        d3 d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(str);
        if (d3VarQ == null || d3VarQ.r2() || d3VarQ.B2()) {
            return true;
        }
        return q0.f() != null ? ((m2) q0.f()).d1(str, 5L) : false;
    }
}
