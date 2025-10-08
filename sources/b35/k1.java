package b35;

import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k1 f11766d = new k1();

    public k1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e2 e2VarG0;
        List listJ0;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.h hVar = (x25.h) state.a(x25.h.class);
        if (hVar != null) {
            f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
            String str = hVar.f419592b;
            int size = (f2VarA == null || (e2VarG0 = f2VarA.G0(str)) == null || (listJ0 = e2VarG0.J0()) == null) ? 0 : listJ0.size();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(state.D);
            int i16 = hVar.f419593c;
            linkedHashMap.put("group_index", String.valueOf(i16));
            linkedHashMap.put("chat_username", str);
            if (kotlin.jvm.internal.o.b(linkedHashMap.get("appear_type"), "4")) {
                linkedHashMap.put("group_index", Integer.valueOf(i16 + 1));
            } else {
                linkedHashMap.put("group_index", Integer.valueOf(i16));
            }
            linkedHashMap.put("group_member_num", Integer.valueOf(size));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, linkedHashMap, 35568);
        }
        return oh5.f0.f319900a;
    }
}
