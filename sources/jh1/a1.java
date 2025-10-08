package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.l1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f279917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f279918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f279919f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(kotlin.jvm.internal.f0 f0Var, c1 c1Var, l1 l1Var) {
        super(0);
        this.f279917d = f0Var;
        this.f279918e = c1Var;
        this.f279919f = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        long jLongValue;
        ArrayList<oh5.l> arrayList;
        int i16 = this.f279917d.f292775d;
        if (i16 != 0) {
            return Integer.valueOf(i16);
        }
        c1 c1Var = this.f279918e;
        Object obj = c1Var.f279959r;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.wechat.aff.affroam.AffRoamBackedUpConversationsInfo");
        com.tencent.wechat.aff.affroam.f fVar = (com.tencent.wechat.aff.affroam.f) obj;
        List<String> list = c1Var.f279924w;
        boolean zIsEmpty = list.isEmpty();
        LinkedList linkedList = fVar.f202433d;
        long j16 = 0;
        LinkedList linkedList2 = fVar.f202434e;
        if (zIsEmpty) {
            arrayList = new ArrayList();
            kotlin.jvm.internal.o.f(linkedList, "getConversationId(...)");
            jLongValue = 0;
            int i17 = 0;
            for (Object obj2 : linkedList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                Long l16 = (Long) linkedList2.get(i17);
                kotlin.jvm.internal.o.d(l16);
                jLongValue += l16.longValue();
                arrayList.add(new oh5.l((String) obj2, l16));
                i17 = i18;
            }
        } else {
            HashMap map = new HashMap();
            kotlin.jvm.internal.o.f(linkedList, "getConversationId(...)");
            int i19 = 0;
            for (Object obj3 : linkedList) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str = (String) obj3;
                kotlin.jvm.internal.o.d(str);
                Object obj4 = linkedList2.get(i19);
                kotlin.jvm.internal.o.f(obj4, "get(...)");
                map.put(str, obj4);
                i19 = i26;
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            jLongValue = 0;
            for (String str2 : list) {
                Long l17 = (Long) map.get(str2);
                if (l17 == null) {
                    l17 = 1024L;
                }
                kotlin.jvm.internal.o.d(l17);
                long jLongValue2 = l17.longValue();
                jLongValue += jLongValue2;
                arrayList2.add(new oh5.l(str2, Long.valueOf(jLongValue2)));
            }
            arrayList = arrayList2;
        }
        StringBuilder sb6 = new StringBuilder("restore list.size=");
        sb6.append(arrayList.size());
        sb6.append(", sumSize=");
        sb6.append(jLongValue);
        sb6.append(", pkgId=");
        long j17 = c1Var.f279950i;
        sb6.append(j17);
        m2.j("MicroMsg.RoamRestoreTask", sb6.toString(), null);
        if (arrayList.isEmpty()) {
            return 1;
        }
        com.tencent.wechat.aff.affroam.l0 l0Var = new com.tencent.wechat.aff.affroam.l0();
        l0Var.f202492e = jLongValue;
        for (oh5.l lVar : arrayList) {
            String str3 = (String) lVar.f319907d;
            long jLongValue3 = ((Number) lVar.f319908e).longValue();
            com.tencent.wechat.aff.affroam.s sVar = new com.tencent.wechat.aff.affroam.s();
            sVar.f202574d = str3;
            sVar.f202575e = j16;
            sVar.f202576f = System.currentTimeMillis();
            sVar.f202577g = jLongValue3;
            l0Var.f202491d.add(sVar);
            j16 = 0;
        }
        com.tencent.wechat.aff.affroam.p0 p0VarG = this.f279919f.g(l0Var);
        m2.j("MicroMsg.RoamRestoreTask", "[+] New Restore task, pkgId = " + j17 + ", taskInfo = " + p0VarG.f202534d, null);
        c1Var.f279959r = p0VarG;
        c1Var.f279958q = new z0(c1Var);
        return 0;
    }
}
