package g02;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import vz1.t3;
import wq4.l85;
import wq4.m85;

@cv4.b
/* loaded from: classes4.dex */
public final class u0 extends bv4.w implements t3 {

    /* renamed from: d */
    public final String f234684d = "MicroMsg.Fav.FavRecentlyUsedService";

    /* renamed from: e */
    public final int f234685e = 20;

    /* renamed from: f */
    public final oh5.g f234686f = oh5.h.a(new t0(this));

    /* renamed from: g */
    public final String f234687g = "recentIds";

    /* renamed from: h */
    public m85 f234688h;

    public void aa(Long l16) {
        LinkedList<l85> list = fa().f404766d;
        kotlin.jvm.internal.o.f(list, "list");
        for (l85 l85Var : list) {
            long j16 = l85Var.f403848d;
            if (l16 != null && j16 == l16.longValue()) {
                list.remove(l85Var);
                m85 m85Var = this.f234688h;
                if (m85Var != null) {
                    Object value = ((oh5.n) this.f234686f).getValue();
                    kotlin.jvm.internal.o.f(value, "getValue(...)");
                    ((r4) value).D(this.f234687g + tf1.a.a(), m85Var.toByteArray());
                    return;
                }
                return;
            }
        }
    }

    public ArrayList da() {
        m85 m85VarFa = fa();
        ArrayList arrayList = new ArrayList();
        LinkedList list = m85VarFa.f404766d;
        kotlin.jvm.internal.o.f(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(0, Long.valueOf(((l85) it.next()).f403848d));
        }
        arrayList.toString();
        return arrayList;
    }

    public final m85 fa() {
        m85 m85Var = this.f234688h;
        if (m85Var != null) {
            return m85Var;
        }
        m85 m85Var2 = new m85();
        Object value = ((oh5.n) this.f234686f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        byte[] bArrJ = ((r4) value).j(this.f234687g + tf1.a.a());
        if (bArrJ != null) {
            m85Var2.parseFrom(bArrJ);
        }
        this.f234688h = m85Var2;
        return m85Var2;
    }

    public void ga(Long l16) {
        long jLongValue = l16.longValue();
        aa(Long.valueOf(jLongValue));
        LinkedList linkedList = fa().f404766d;
        l85 l85Var = new l85();
        l85Var.f403848d = jLongValue;
        linkedList.offer(l85Var);
        if (linkedList.size() > this.f234685e) {
            linkedList.poll();
        }
        m85 m85Var = this.f234688h;
        if (m85Var != null) {
            Object value = ((oh5.n) this.f234686f).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((r4) value).D(this.f234687g + tf1.a.a(), m85Var.toByteArray());
        }
    }
}
