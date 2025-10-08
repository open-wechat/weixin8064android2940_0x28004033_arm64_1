package u70;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import wq4.l95;

/* loaded from: classes.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i8 f370675d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(i8 i8Var) {
        super(0);
        this.f370675d = i8Var;
    }

    @Override // di5.a
    public Object invoke() {
        i8 i8Var = this.f370675d;
        String strV0 = i8Var.V0();
        l95 l95VarA = (l95) e1.f370458b.get(strV0);
        if (l95VarA == null) {
            f0 f0Var = f0.f370466a;
            kotlin.jvm.internal.o.d(strV0);
            l95VarA = f0Var.a(strV0);
        }
        HashMap map = new HashMap();
        map.put("view_id", "sys_msg_note");
        String strV02 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV02, "getTalker(...)");
        map.put("add_username", strV02);
        map.putAll(m0.e(l95VarA));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 33926);
        return oh5.f0.f319900a;
    }
}
