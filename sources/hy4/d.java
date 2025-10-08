package hy4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.p0;
import com.tencent.mm.ui.chatting.viewitems.a0;
import ix4.c0;
import ix4.k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;
import rd5.t0;
import tz4.w0;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f265710d;

    /* renamed from: e */
    public final /* synthetic */ p f265711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, p pVar) {
        super(0);
        this.f265710d = iVar;
        this.f265711e = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        tz4.a aVarK;
        hx4.k kVar = (hx4.k) this.f265710d.f265727c.f315255c.a(hx4.k.class);
        nx4.c cVar = this.f265710d.f265727c;
        py4.b bVar = py4.b.f331871a;
        List addList = this.f265711e.f265746c;
        kotlin.jvm.internal.o.f(addList, "addList");
        List listA = bVar.a(cVar, addList);
        p0 p0Var = (p0) kVar;
        p0Var.getClass();
        ArrayList arrayList = (ArrayList) listA;
        m2.j("MicroMsg.ChatItemAsyncLoadComponent", "handleItemAsyncLoadStart[ size:(%s) ]", Integer.valueOf(arrayList.size()));
        long jNanoTime = System.nanoTime();
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            py4.c cVar2 = (py4.c) it.next();
            if (!cVar2.f331875g && (aVarK = cVar2.k()) != 0 && aVarK.b()) {
                long jNanoTime2 = System.nanoTime();
                w0 w0Var = new w0(null);
                aVarK.d(cVar, cVar2.f331873e, cVar.v(), w0Var);
                cVar2.f331875g = true;
                cVar2.f331876h = w0Var;
                cVar2.f331877i = (a0) aVarK;
                if (kotlin.jvm.internal.o.b(cVar2.f331873e.V0(), p0Var.f186947d.v())) {
                    Map map = p0Var.f187915e;
                    String strV = p0Var.f186947d.v();
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                    Object concurrentHashMap = linkedHashMap.get(strV);
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                        linkedHashMap.put(strV, concurrentHashMap);
                    }
                    ((ConcurrentHashMap) concurrentHashMap).put(Long.valueOf(cVar2.f331873e.getMsgId()), cVar2);
                }
                float fNanoTime = (System.nanoTime() - jNanoTime2) / 1000000.0f;
                String str = String.format("%.2fms", Arrays.copyOf(new Object[]{Float.valueOf(fNanoTime)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                m2.j("MicroMsg.ChatItemAsyncLoadComponent", "handleItemAsyncLoad[%s] cost: %s", aVarK, str);
                i16++;
                if (fNanoTime > 100.0f) {
                    k0 k0Var = (k0) p0Var.f186947d.f315255c.a(k0.class);
                    i8 i8Var = cVar2.f331873e;
                    int i17 = (int) fNanoTime;
                    ((c0) k0Var).getClass();
                    if (i8Var != null) {
                        ((t0) t0.f344539d).g(new ix4.a0(i8Var, i17));
                    }
                }
            }
        }
        long jNanoTime3 = System.nanoTime();
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(arrayList.size());
        String str2 = String.format("%.2fms", Arrays.copyOf(new Object[]{Float.valueOf((jNanoTime3 - jNanoTime) / 1000000.0f)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        m2.j("MicroMsg.ChatItemAsyncLoadComponent", "handleItemAsyncLoad[ size:(%s/%s) ] cost: %s", numValueOf, numValueOf2, str2);
        return f0.f319900a;
    }
}
