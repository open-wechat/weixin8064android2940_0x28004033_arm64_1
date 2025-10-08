package g32;

import com.tencent.mm.plugin.finder.viewmodel.component.g60;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.al2;
import wq4.is0;
import wq4.kd;
import wq4.oh5;
import wq4.so2;
import wq4.wm0;
import wq4.wo2;

/* loaded from: classes2.dex */
public final class m3 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final k3 f235552t;

    /* renamed from: u, reason: collision with root package name */
    public final int f235553u;

    /* renamed from: v, reason: collision with root package name */
    public final int f235554v;

    /* renamed from: w, reason: collision with root package name */
    public final l3 f235555w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f235556x;

    /* renamed from: y, reason: collision with root package name */
    public final so2 f235557y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object, java.util.LinkedList, wq4.hy1] */
    /* JADX WARN: Type inference failed for: r6v18 */
    public m3(k3 callback, int i16, int i17, l3 l3Var, com.tencent.mm.protobuf.g gVar, boolean z16, al2 al2Var) {
        ?? r66;
        Object objB;
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f235552t = callback;
        this.f235553u = i16;
        this.f235554v = i17;
        this.f235555w = l3Var;
        this.f235556x = z16;
        so2 so2Var = new so2();
        this.f235557y = so2Var;
        if (i16 == 0 && z16) {
            rg0.j1.u().d().x(j42.y.c(i17), null);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        if (z16) {
            Object objM = rg0.j1.u().d().m(j42.y.c(i17), "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            so2Var.set(1, com.tencent.mm.protobuf.g.b(x8.h((String) objM)));
        } else {
            so2Var.set(1, gVar);
        }
        so2Var.set(3, Integer.valueOf(i16));
        so2Var.set(11, Integer.valueOf(i17));
        if (i16 == 1 && (i17 == 1 || i17 == 3 || i17 == 4)) {
            HashMap map = g60.f126426g;
            Long l16 = (Long) g60.f126426g.remove(Integer.valueOf(i17));
            so2Var.set(15, Long.valueOf(l16 == null ? 0L : l16.longValue()));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderTimelineStream", "[request] tabType=" + i17 + " partialExposedObjectId=" + so2Var.getLong(15) + " h:" + hashCode(), null);
        }
        d05.u uVar = d05.u.f207372a;
        oh5.l lVarC3 = ((to2.c0) uVar.e(dz0.w6.class).a(to2.c0.class)).C3();
        so2Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        so2Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        int iD3 = (int) (((to2.c0) uVar.e(dz0.w6.class).a(to2.c0.class)).D3() / 1000);
        com.tencent.mm.plugin.finder.assist.n3 n3Var = com.tencent.mm.plugin.finder.assist.n3.f96932a;
        wm0 wm0Var = new wm0();
        wm0Var.set(0, Float.valueOf(so2Var.getFloat(5)));
        wm0Var.set(1, Float.valueOf(so2Var.getFloat(6)));
        so2Var.set(38, Integer.valueOf(n3Var.b(wm0Var, 0.0f, null, iD3)));
        i4 i4Var = i4.f235504a;
        so2Var.set(4, i4Var.b(3901, al2Var));
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        so2Var.set(7, strYa != null ? strYa : "");
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoP0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().p0(i17);
        if (finderTipsShowEntranceExtInfoP0.getLong(0) != 0) {
            so2Var.set(12, Long.valueOf(finderTipsShowEntranceExtInfoP0.getLong(0)));
            so2Var.set(13, finderTipsShowEntranceExtInfoP0.getString(1));
            r66 = 0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderTimelineStream", "[request] tabType=" + i17 + " request with showInfo. objectId=" + ah0.v.t(so2Var.getLong(12)) + " h:" + hashCode(), null);
        } else {
            r66 = 0;
        }
        is0 is0VarM = i4Var.m();
        so2Var.set(9, sf2.c3.f355288d.g(i17));
        so2Var.set(8, is0VarM);
        so2Var.set(21, md2.j4.d(md2.j4.f304079a, r66, r66, 3, r66));
        LinkedList linkedListA = fk2.f1.H.a(i17);
        if (linkedListA != null) {
            so2Var.set(14, linkedListA);
        }
        lVar.f66574a = so2Var;
        wo2 wo2Var = new wo2();
        wo2Var.set(0, new kd());
        kd kdVar = (kd) wo2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = wo2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderstream";
        lVar.f66577d = 3901;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("lxl CgiFetchFinderTimeline  tabType=");
        sb6.append(i17);
        sb6.append(" init ");
        sb6.append(i16);
        sb6.append(" lastBuffer ");
        sb6.append(so2Var.getByteString(1) == null);
        sb6.append(", ");
        if (so2Var.getByteString(1) == null) {
            objB = '1';
        } else {
            com.tencent.mm.protobuf.g byteString = so2Var.getByteString(1);
            objB = com.tencent.mm.sdk.platformtools.z2.b(byteString != null ? byteString.f181696a : null);
        }
        sb6.append(objB);
        sb6.append(" longitude=");
        sb6.append(so2Var.getFloat(5));
        sb6.append(" latitude=");
        sb6.append(so2Var.getFloat(6));
        sb6.append(",locTime=");
        sb6.append(so2Var.getInteger(38));
        sb6.append(", h:");
        sb6.append(hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderTimelineStream", sb6.toString(), null);
    }

    @Override // qp2.j
    public boolean w() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x02d8  */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r21, int r22, java.lang.String r23, com.tencent.mm.protobuf.f r24, com.tencent.mm.modelbase.n1 r25) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.m3.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
