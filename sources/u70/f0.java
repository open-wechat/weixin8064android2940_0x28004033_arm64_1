package u70;

import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkChattingTimeLimit;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkEnable;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkShownEnable;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.k95;
import wq4.l95;
import wq4.s50;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a */
    public static final f0 f370466a = new f0();

    /* renamed from: b */
    public static final com.tencent.mm.sdk.platformtools.u2 f370467b = new com.tencent.mm.sdk.platformtools.u2(20);

    /* renamed from: c */
    public static final oh5.g f370468c = oh5.h.a(d0.f370451d);

    /* renamed from: d */
    public static final oh5.g f370469d = oh5.h.a(e0.f370456d);

    public final l95 a(String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        Object value = ((oh5.n) f370468c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        byte[] bArrJ = ((r4) value).j(talker);
        l95 l95Var = new l95();
        try {
            l95Var.parseFrom(bArrJ);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RecommendRemarkCache", th6, "getChattingRecommendRemarkSysTipsData err", new Object[0]);
        }
        return l95Var;
    }

    public final s50 b(LinkedList linkedList, String str) {
        Object next;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((s50) next).getString(0), str)) {
                break;
            }
        }
        s50 s50Var = (s50) next;
        if (s50Var != null) {
            return s50Var;
        }
        s50 s50Var2 = new s50();
        s50Var2.set(0, str);
        linkedList.add(s50Var2);
        return s50Var2;
    }

    public final b0 c(k95 k95Var, String content) {
        kotlin.jvm.internal.o.g(k95Var, "<this>");
        kotlin.jvm.internal.o.g(content, "content");
        LinkedList list = k95Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getPhone(...)");
        LinkedList list2 = k95Var.getList(5);
        kotlin.jvm.internal.o.f(list2, "getPhoneInfo(...)");
        return g(content, list, list2);
    }

    public final b0 d(k95 k95Var, String content) {
        kotlin.jvm.internal.o.g(k95Var, "<this>");
        kotlin.jvm.internal.o.g(content, "content");
        LinkedList list = k95Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getRemark(...)");
        LinkedList list2 = k95Var.getList(4);
        kotlin.jvm.internal.o.f(list2, "getRemarkInfo(...)");
        return g(content, list, list2);
    }

    public final k95 e(String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        int iG = v55.c1.f378898a.g(new RepairerConfigRecommendRemarkShownEnable());
        if (iG == 1) {
            k95 k95Var = new k95();
            k95Var.set(3, Long.valueOf((kc.c() - ((qy1.d.g().c(new RepairerConfigRecommendRemarkChattingTimeLimit()) * 60) * 1000)) + 10000));
            k95Var.set(1, new LinkedList());
            k95Var.set(0, new LinkedList());
            k95Var.set(2, null);
            return k95Var;
        }
        byte[] bArrJ = f().j(talker);
        k95 k95Var2 = new k95();
        try {
            k95Var2.fromProtobuf(bArrJ);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RecommendRemarkCache", th6, "getShownData err", new Object[0]);
        }
        if (iG == 2) {
            k95Var2.set(3, Long.valueOf((kc.c() - ((qy1.d.g().c(new RepairerConfigRecommendRemarkChattingTimeLimit()) * 60) * 1000)) + 10000));
        }
        return k95Var2;
    }

    public final r4 f() {
        return (r4) ((oh5.n) f370469d).getValue();
    }

    public final b0 g(String str, List list, LinkedList linkedList) {
        if (list.contains(str)) {
            return new b0(true, null);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            s50 s50Var = (s50) it.next();
            if (kotlin.jvm.internal.o.b(s50Var.getString(0), str)) {
                return new b0(false, s50Var);
            }
        }
        s50 s50Var2 = new s50();
        s50Var2.set(0, str);
        linkedList.add(s50Var2);
        return new b0(false, s50Var2);
    }

    public final void h(String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        Object value = ((oh5.n) f370468c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((r4) value).remove(talker);
    }

    public final void i(String talker, long j16, List list) {
        kotlin.jvm.internal.o.g(talker, "talker");
        if (qy1.d.g().c(new RepairerConfigRecommendRemarkEnable()) == 1) {
            k95 k95VarE = e(talker);
            k95VarE.set(3, Long.valueOf(j16));
            k95VarE.getList(1).clear();
            k95VarE.getList(5).clear();
            k95VarE.getList(0).clear();
            k95VarE.getList(4).clear();
            k95VarE.set(2, "");
            if (list != null) {
                k95VarE.getList(6).addAll(list);
            }
            f().D(talker, k95VarE.toByteArray());
        }
    }
}
