package urgen.ur_0025;

import android.content.Context;
import b94.a5;
import b94.e0;
import b94.m1;
import b94.n1;
import b94.p1;
import b94.u1;
import b94.w1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.bc0;
import gf5.e30;
import gf5.ua0;
import gf5.w00;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m84.r;
import m84.t;
import np2.c;
import oh5.n;
import z74.b0;
import z74.j;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\f"}, d2 = {"Lurgen/ur_0025/UR_7861;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "chatroomInfo", "Loh5/f0;", "URB_F100", "URB_21F8", "URB_FB4F", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_7861 {
    public static final UR_7861 INSTANCE = new UR_7861();

    private UR_7861() {
    }

    public static final void URB_21F8(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((t) ((e0) obj)).g0();
    }

    public static final void URB_F100(BaseObjectDef obj, byte[] chatroomInfo) {
        o.g(obj, "obj");
        o.g(chatroomInfo, "chatroomInfo");
        w00 w00Var = (w00) a5.d(chatroomInfo, new w00());
        t tVar = (t) ((e0) obj);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        String strE = c.e(context);
        e30 e30Var = w00Var.A[9] ? w00Var.f245668o : new e30();
        tVar.f303584d = o.b(strE, e30Var != null ? e30Var.getUsername() : null);
        tVar.g0();
    }

    public static final void URB_FB4F(BaseObjectDef obj) {
        m1 m1VarJ0;
        o.g(obj, "obj");
        u1 u1VarA = w1.f13530d.a();
        n1 n1VarJ0 = u1VarA != null ? ((w1) u1VarA).j0(bc0.TingChatRoom) : null;
        if (n1VarJ0 == null || (m1VarJ0 = ((p1) n1VarJ0).j0()) == null || !(m1VarJ0 instanceof r)) {
            return;
        }
        b0 b0VarG0 = ((r) m1VarJ0).g0();
        j jVar = b0VarG0 != null ? (j) ((n) b0VarG0.f442422i).getValue() : null;
        if (jVar != null) {
            jVar.f442488m = false;
        }
        if (jVar != null) {
            b94.j jVar2 = b94.j.f13473f;
            byte[] byteArray = new ua0().toByteArray();
            o.f(byteArray, "toByteArray(...)");
            jVar.s0(jVar2, byteArray);
        }
    }
}
