package q12;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import gl.r3;
import ht4.e0;
import kotlin.jvm.internal.o;
import wq4.ls0;
import wq4.r14;

/* loaded from: classes9.dex */
public class b extends r3 implements Cloneable {
    public static final e0 M1 = r3.initAutoDBInfo(b.class);

    public b() {
    }

    public final r14 D0() {
        r14 r14Var = this.field_prepareFinder;
        return r14Var == null ? new r14() : r14Var;
    }

    public final boolean E0() {
        return (D0().getLong(21) & 1) != 0;
    }

    public final boolean F0() {
        return ((ls0) D0().getCustom(29)) != null;
    }

    public final FinderJumpInfo G0() {
        return (FinderJumpInfo) D0().getCustom(35);
    }

    @Override // gl.r3, ht4.f0
    public e0 getDBInfo() {
        return M1;
    }

    public String toString() {
        String string = convertTo().toString();
        o.f(string, "toString(...)");
        return string;
    }

    /* renamed from: y0 */
    public b clone() {
        b bVar = new b();
        bVar.convertFrom(new k(convertTo(), M1, null, 4, null));
        return bVar;
    }

    public b(String finderUsername) {
        o.g(finderUsername, "finderUsername");
        this.field_username = finderUsername;
    }
}
