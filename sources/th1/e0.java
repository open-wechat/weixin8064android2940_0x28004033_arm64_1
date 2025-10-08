package th1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f364450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var) {
        super(1);
        this.f364450d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        HashSet hashSet = state.f364427n;
        if (dVar != null && (dVar instanceof g2)) {
            g2 g2Var = (g2) dVar;
            if (state.f364425i && this.f364450d.f364475f != null) {
                boolean z16 = g2Var.f364467a;
                z zVar = g2Var.f364468b;
                if (z16) {
                    state.f364428o += zVar.f364567c;
                    hashSet.add(zVar.f364565a);
                } else if (hashSet.remove(zVar.f364565a)) {
                    state.f364428o -= zVar.f364567c;
                }
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof a)) {
            a aVar = (a) dVar2;
            List value = aVar.f364401a;
            kotlin.jvm.internal.o.g(value, "value");
            state.f364425i = true;
            state.f364426m = value;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : aVar.f364401a) {
                if (state.d(((z) obj2).f364565a)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            long j16 = 0;
            while (it.hasNext()) {
                j16 += ((z) it.next()).f364567c;
            }
            hashSet.clear();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                hashSet.add(((z) it5.next()).f364565a);
            }
            state.f364428o = j16;
        }
        return oh5.f0.f319900a;
    }
}
