package u70;

import java.util.HashMap;
import wq4.l95;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f370659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(String str) {
        super(0);
        this.f370659d = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = e1.f370458b;
        String str = this.f370659d;
        l95 l95VarA = (l95) map.get(str);
        if (l95VarA == null) {
            l95VarA = f0.f370466a.a(str);
        }
        HashMap map2 = new HashMap();
        map2.put("view_id", "sys_msg_note_add");
        map2.put("add_username", str);
        map2.putAll(m0.e(l95VarA));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map2, 33926);
        return oh5.f0.f319900a;
    }
}
