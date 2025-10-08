package y62;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.o21;

/* loaded from: classes2.dex */
public final class sp implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2.h f431726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f431727e;

    public sp(qb2.h hVar, ArrayList arrayList) {
        this.f431726d = hVar;
        this.f431727e = arrayList;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        g32.n5 n5Var;
        qb2.h hVar = this.f431726d;
        if (i16 == 0 && i17 == 0 && (n1Var instanceof g32.n5)) {
            g32.n5 n5Var2 = (g32.n5) n1Var;
            if (n5Var2.Q().size() > 0) {
                LinkedList<FinderObject> linkedListQ = n5Var2.Q();
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListQ, 10));
                for (FinderObject finderObject : linkedListQ) {
                    b32.g.m(b32.h.f11556a, finderObject.getContact(), false, 2, null);
                    cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 16384), cl2.j.f24700l);
                    arrayList.add(new xd2.m(finderObject));
                }
                String str2 = er.V;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "appenddata before ".concat(ph5.n0.e0(arrayList, null, null, null, 0, null, qp.f431565d, 31, null)), null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    xd2.m mVar = (xd2.m) it.next();
                    Iterator it5 = hVar.f334416e.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            n5Var = n5Var2;
                            i18 = -1;
                            break;
                        } else {
                            n5Var = n5Var2;
                            if (((xd2.m) it5.next()).f422690d.f64540e == mVar.f422690d.f64540e) {
                                break;
                            }
                            i18++;
                            n5Var2 = n5Var;
                        }
                    }
                    if (i18 == -1) {
                        hVar.f334416e.add(mVar);
                    }
                    n5Var2 = n5Var;
                }
                g32.n5 n5Var3 = n5Var2;
                String str3 = er.V;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "appenddata after ".concat(ph5.n0.e0(arrayList, null, null, null, 0, null, rp.f431642d, 31, null)), null);
                com.tencent.mm.modelbase.o oVar = n5Var3.f235586g;
                if (oVar == null) {
                    kotlin.jvm.internal.o.o("rr");
                    throw null;
                }
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
                hVar.f334417f = ((o21) fVar).getByteString(2);
                n5Var3.S();
                return;
            }
        }
        String str4 = er.V;
        StringBuilder sb6 = new StringBuilder("invalid because cgi failed. ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(i17);
        sb6.append(", ");
        boolean z16 = n1Var instanceof g32.n5;
        sb6.append(z16);
        sb6.append(", ");
        g32.n5 n5Var4 = z16 ? (g32.n5) n1Var : null;
        sb6.append(n5Var4 != null ? Integer.valueOf(n5Var4.Q().size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", sb6.toString(), null);
        this.f431727e.add(hVar);
    }
}
