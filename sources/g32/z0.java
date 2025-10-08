package g32;

import com.tencent.mm.plugin.finder.feed.ol;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.dc2;
import wq4.hm2;
import wq4.p31;
import wq4.q31;

/* loaded from: classes2.dex */
public final class z0 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final y0 f235827t;

    /* renamed from: u, reason: collision with root package name */
    public final int f235828u;

    /* renamed from: v, reason: collision with root package name */
    public final l3 f235829v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(com.tencent.mm.protobuf.g gVar, y0 callback, int i16, l3 l3Var, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f235827t = callback;
        this.f235828u = i16;
        this.f235829v = l3Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 375;
        p31 p31Var = new p31();
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        p31Var.set(3, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        p31Var.set(4, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        p31Var.set(2, gVar);
        i4 i4Var = i4.f235504a;
        p31Var.set(1, i4Var.a(375));
        p31Var.set(5, i4Var.m());
        lVar.f66574a = p31Var;
        lVar.f66575b = new q31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetnearbylist";
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetNearbyList", "CgiFinderGetNearbyList lat.lng:" + p31Var.getFloat(4) + ", " + p31Var.getFloat(3) + ' ' + i16 + ' ' + gVar, null);
        fk2.p1.t(fk2.p1.f230543a, 2, i16, al2Var, 10L, false, 16, null);
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public ma5.g j() {
        fk2.p1.o(fk2.p1.f230543a, 2, true, null, false, 0L, false, 60, null);
        return super.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ph5.p0] */
    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        ?? arrayList;
        q31 resp = (q31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        fk2.p1 p1Var = fk2.p1.f230543a;
        int i19 = 2;
        p1Var.h(2, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("[onCgiBack] pullType=");
        int i26 = this.f235828u;
        sb6.append(i26);
        sb6.append(" errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetNearbyList", sb6.toString(), null);
        l3 l3Var = this.f235829v;
        if (l3Var != null && l3Var.a(i16, i17, str, resp)) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.CgiFinderGetNearbyList", "has consume.", null);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            LinkedList<dc2> list = resp.getList(1);
            if (list != null) {
                for (dc2 dc2Var : list) {
                    StringBuilder sb7 = new StringBuilder("[onCgiBack] pullType=");
                    sb7.append(i26);
                    sb7.append(" type:");
                    hm2 hm2Var = (hm2) dc2Var.getCustom(0);
                    sb7.append(hm2Var != null ? Integer.valueOf(hm2Var.getInteger(8)) : null);
                    sb7.append(" t:");
                    hm2 hm2Var2 = (hm2) dc2Var.getCustom(0);
                    sb7.append(hm2Var2 != null ? hm2Var2.getString(0) : null);
                    sb7.append(" desc:");
                    hm2 hm2Var3 = (hm2) dc2Var.getCustom(0);
                    sb7.append(hm2Var3 != null ? hm2Var3.getString(2) : null);
                    sb7.append(' ');
                    sb7.append(j42.i0.j(dc2Var.getList(1)));
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetNearbyList", sb7.toString(), null);
                    i19 = 2;
                }
            }
            i18 = i19;
        } else {
            i18 = 2;
            p1Var.w(2, this.f338750n);
        }
        h32.x xVar = (h32.x) this.f235827t;
        xVar.getClass();
        com.tencent.mm.plugin.finder.feed.model.z2 z2Var = new com.tencent.mm.plugin.finder.feed.model.z2(i16, i17, str);
        if (i16 == 0 && i17 == 0) {
            h32.b0 b0Var = xVar.f258834a;
            b0Var.f258700i.f258831b = resp.getByteString(i18);
            LinkedList<dc2> list2 = resp.getList(1);
            if (list2 != null) {
                arrayList = new ArrayList(ph5.d0.q(list2, 10));
                for (dc2 dc2Var2 : list2) {
                    ol olVar = ol.f102801a;
                    kotlin.jvm.internal.o.d(dc2Var2);
                    arrayList.add(olVar.a(dc2Var2));
                }
            } else {
                arrayList = ph5.p0.f327427d;
            }
            fk2.p1.f230543a.a(b0Var.f258698g, arrayList.size());
            StringBuilder sb8 = new StringBuilder("incrementList size: ");
            List incrementList = z2Var.getIncrementList();
            sb8.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLbsFeedFetcher", sb8.toString(), null);
            z2Var.setIncrementList(arrayList);
            z2Var.setPullType(i26);
            z2Var.setLastBuffer(resp.getByteString(2));
            z2Var.setHasMore(resp.getInteger(3) == 1);
            ((com.tencent.mm.plugin.finder.feed.model.b3) xVar.f258835b).a(z2Var);
        } else {
            z2Var.setHasMore(true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetNearbyList", "[onCgiBack] Cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
    }
}
