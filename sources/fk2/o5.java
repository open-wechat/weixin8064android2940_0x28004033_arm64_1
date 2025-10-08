package fk2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderChatListStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nt0.kc;
import wq4.al2;

/* loaded from: classes9.dex */
public final class o5 {

    /* renamed from: a */
    public boolean f230527a;

    /* renamed from: b */
    public final j f230528b = new j();

    /* renamed from: c */
    public final Set f230529c = new HashSet();

    /* renamed from: d */
    public final HashMap f230530d = new HashMap();

    /* renamed from: e */
    public final Set f230531e = new HashSet();

    /* renamed from: f */
    public final HashMap f230532f = new HashMap();

    /* renamed from: g */
    public long f230533g;

    public final long a(int i16) {
        Collection collectionValues = (i16 == 1 ? this.f230530d : this.f230532f).values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        long jIntValue = 0;
        while (it.hasNext()) {
            kotlin.jvm.internal.o.d((Integer) it.next());
            jIntValue += r2.intValue();
        }
        return jIntValue;
    }

    public final void b(String str, int i16) {
        if (x8.K0(str)) {
            return;
        }
        HashMap map = i16 == 1 ? this.f230530d : this.f230532f;
        if (!map.containsKey(str)) {
            map.put(str, 1);
            return;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
        }
    }

    public final void c(long j16, long j17, String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        j jVar = this.f230528b;
        jVar.f230366a = 0L;
        jVar.f230367b = "";
        jVar.f230368c = 0L;
        jVar.f230369d = 0L;
        this.f230527a = false;
        this.f230533g = 0L;
        ((HashSet) this.f230529c).clear();
        ((HashSet) this.f230531e).clear();
        this.f230530d.clear();
        this.f230532f.clear();
        jVar.f230366a = j16;
        jVar.f230369d = j17;
        long jC = kc.c();
        jVar.f230368c = jC;
        String strValueOf = String.valueOf(jC);
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        jVar.f230367b = strValueOf;
        jVar.f230370e = finderUsername;
        this.f230527a = true;
    }

    public final void d(al2 al2Var) {
        FinderChatListStruct finderChatListStruct = new FinderChatListStruct();
        j jVar = this.f230528b;
        finderChatListStruct.f53758d = jVar.f230366a;
        finderChatListStruct.f53759e = jVar.f230369d;
        finderChatListStruct.f53761g = finderChatListStruct.b("chatlistSessionid", jVar.f230367b, true);
        finderChatListStruct.f53762h = this.f230530d.size();
        finderChatListStruct.f53763i = a(1);
        finderChatListStruct.f53764j = a(2);
        finderChatListStruct.f53765k = this.f230532f.size();
        finderChatListStruct.f53766l = this.f230533g;
        finderChatListStruct.f53768n = 0L;
        finderChatListStruct.f53767m = System.currentTimeMillis() - jVar.f230368c;
        if (al2Var != null) {
            finderChatListStruct.f53760f = al2Var.getInteger(7);
        }
        if (jVar.f230370e.length() > 0) {
            finderChatListStruct.f53769o = finderChatListStruct.b("finderusername", jVar.f230370e, true);
        }
        finderChatListStruct.k();
        p pVar = p.f230534a;
        String strN = finderChatListStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("FinderChatReporter", "report20688 ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        this.f230527a = false;
    }

    public final void e(Set curRecordSet) {
        kotlin.jvm.internal.o.g(curRecordSet, "curRecordSet");
        Set set = this.f230529c;
        if (this.f230527a) {
            Set setE = ph5.q1.e(curRecordSet, set);
            com.tencent.mm.sdk.platformtools.m2.j("RecordFinderChatList", "latestExposeRecords" + setE + "\uff0csize:" + setE.size(), null);
            if (!setE.isEmpty()) {
                Iterator it = setE.iterator();
                while (it.hasNext()) {
                    b((String) it.next(), 1);
                }
            }
            set.clear();
            Iterator it5 = curRecordSet.iterator();
            while (it5.hasNext()) {
                set.add((String) it5.next());
            }
            StringBuilder sb6 = new StringBuilder("pvCount:");
            sb6.append(a(1));
            sb6.append(": uvCount:");
            sb6.append(this.f230530d.size());
            com.tencent.mm.sdk.platformtools.m2.j("RecordFinderChatList", sb6.toString(), null);
        }
    }
}
