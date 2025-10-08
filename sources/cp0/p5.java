package cp0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f204979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(q6 q6Var) {
        super(2);
        this.f204979d = q6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        dp0.h data = (dp0.h) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        q6 q6Var = this.f204979d;
        dp0.f fVar = q6Var.A;
        fVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = fVar.f347609d;
        int i16 = 0;
        for (Object obj3 : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            dp0.h hVar = (dp0.h) obj3;
            if (hVar.f215266d) {
                linkedHashMap.put(Integer.valueOf(i16), dp0.h.a(hVar, null, 0L, false, false, 7, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            dp0.h hVar2 = (dp0.h) linkedHashMap.get(Integer.valueOf(iIntValue2));
            if (hVar2 != null) {
                arrayList.set(iIntValue2, hVar2);
                fVar.notifyItemChanged(iIntValue2);
            }
        }
        arrayList.set(iIntValue, dp0.h.a(data, null, 0L, false, true, 7, null));
        fVar.notifyItemChanged(iIntValue);
        q6Var.p4(data.f215263a);
        return oh5.f0.f319900a;
    }
}
