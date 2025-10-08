package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r f331774d = new r();

    public r() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("HandOffService", "do all list", null);
        if (!l0.aa(l0.f331752d)) {
            Collection collectionValues = l0.f331755g.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                HandOff handOff = (HandOff) obj;
                l0 l0Var = l0.f331752d;
                kotlin.jvm.internal.o.d(handOff);
                if (l0.da(l0Var, handOff)) {
                    arrayList.add(obj);
                }
            }
            List listD0 = ph5.n0.D0(arrayList, new q());
            j2 j2Var = l0.f331761p;
            j2Var.getClass();
            j2Var.c();
            j2Var.f331743s = listD0;
            j2Var.a();
        } else if (l0.f331759n) {
            Collection collectionValues2 = l0.f331755g.values();
            kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
            List listD02 = ph5.n0.D0(collectionValues2, new o());
            j2 j2Var2 = l0.f331761p;
            j2Var2.getClass();
            j2Var2.c();
            j2Var2.f331743s = listD02;
            j2Var2.a();
        } else {
            Collection collectionValues3 = l0.f331755g.values();
            kotlin.jvm.internal.o.f(collectionValues3, "<get-values>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collectionValues3) {
                HandOff handOff2 = (HandOff) obj2;
                boolean z16 = true;
                if (handOff2.getHandOffType() != 2 && (!l0.f331760o || handOff2.getDataType() != 1)) {
                    z16 = false;
                }
                if (z16) {
                    arrayList2.add(obj2);
                }
            }
            List listD03 = ph5.n0.D0(arrayList2, new p());
            l0.f331752d.getClass();
            j2 j2Var3 = l0.f331761p;
            j2Var3.getClass();
            j2Var3.c();
            j2Var3.f331743s = listD03;
            j2Var3.a();
        }
        return oh5.f0.f319900a;
    }
}
