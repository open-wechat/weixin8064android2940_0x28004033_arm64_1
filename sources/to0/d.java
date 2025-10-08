package to0;

import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;
import pq0.a0;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ u f366119d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(u uVar) {
        super(2);
        this.f366119d = uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xo0.b bVar;
        int iIntValue = ((Number) obj).intValue();
        xo0.a data = (xo0.a) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        u uVar = this.f366119d;
        c cVar = (c) uVar.f65158w;
        if (cVar != null) {
            b bVar2 = uVar.B;
            bVar2.getClass();
            ArrayList arrayList = bVar2.f347609d;
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((xo0.a) it.next()).f425690c) {
                    break;
                }
                i16++;
            }
            Integer numValueOf = Integer.valueOf(i16);
            if (!(numValueOf.intValue() != -1)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue2 = numValueOf.intValue();
                Object objRemove = arrayList.remove(iIntValue2);
                kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                arrayList.add(iIntValue2, xo0.a.a((xo0.a) objRemove, null, 0, false, 3, null));
                bVar2.notifyItemChanged(iIntValue2);
            }
            arrayList.remove(iIntValue);
            arrayList.add(iIntValue, xo0.a.a(data, null, 0, true, 3, null));
            bVar2.notifyItemChanged(iIntValue);
            com.tencent.maas.moviecomposing.c cVar2 = data.f425688a.f425691a;
            a0 a0Var = uVar.L3().f348262w;
            if (cVar2 != ((a0Var == null || (bVar = a0Var.f329783m) == null) ? null : bVar.f425691a)) {
                d05.e.launchUI$default(uVar, null, null, new q(uVar, data, cVar, null), 3, null);
            }
        }
        return f0.f319900a;
    }
}
