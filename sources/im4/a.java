package im4;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import cz.f0;
import cz.t;
import es2.n;
import es2.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ox.k2;
import ph5.b0;
import ph5.p0;

/* loaded from: classes9.dex */
public final class a extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f271067n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f271068o;

    public a(c cVar) {
        this.f271068o = cVar;
    }

    @Override // fs2.c
    public String getName() {
        return "ModifyWeShopIndexTask";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs2.c
    public boolean i() {
        ArrayList arrayList;
        long j16;
        long j17;
        t tVar;
        i iVar = this.f271068o.f271071f;
        if (iVar == null) {
            return false;
        }
        long jK = ((o) iVar.f223637f).k(-114L, 0L);
        f0 f0Var = (f0) ((k2) n0.c(k2.class));
        f0Var.requireAccountInitialized();
        cz.e eVar = f0Var.f206928d;
        long jC = eVar != null ? eVar.c() : 0L;
        Object obj = null;
        String str = "FTS.FTSSearchWeShopLogic";
        if (jK == jC) {
            m2.j("FTS.FTSSearchWeShopLogic", " toUpdateSeq: " + jC + " is equal to lastSyncUpdateSeq: " + jK, null);
            return true;
        }
        f0Var.requireAccountInitialized();
        cz.e eVar2 = f0Var.f206928d;
        List<op.d> list = p0.f327427d;
        if (eVar2 != null && (tVar = eVar2.f206924c) != null) {
            try {
                Table table = tVar.f206977a;
                Field[] fieldArrB = tVar.b();
                Field field = op.b.f321253m;
                List allObjects = table.getAllObjects(fieldArrB, field.gt(jK).and(field.le(jC)));
                kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
                list = allObjects;
            } catch (Exception e16) {
                m2.n("EcsWeShopItemStorage", e16, "updateShopJumpInfoByLocalId error: " + e16.getMessage(), new Object[0]);
            }
        }
        m2.j("FTS.FTSSearchWeShopLogic", "maxUpdateSeq: " + jC + ", lastSyncUpdateSeq: " + jK + ", toUpdateSeq: " + jC + ", weshopItems count: " + list.size(), null);
        if (list.isEmpty()) {
            m2.e("FTS.FTSSearchWeShopLogic", "weshopItems is empty, lastSyncUpdateSeq: " + jK + ", toUpdateSeq: " + jC, null);
            iVar.H(-114L, jC);
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (op.d dVar : list) {
            if (dVar.f321262g == 1 && dVar.f321263h != 0) {
                arrayList2.add(dVar);
            } else {
                arrayList3.add(dVar);
            }
        }
        iVar.h();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            op.d dVar2 = (op.d) it.next();
            String str2 = dVar2.f321257b;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            long j18 = dVar2.f321256a;
            long j19 = dVar2.f321264i;
            String strC = iVar.C(str2, 1);
            if (!(strC == null || strC.length() == 0)) {
                arrayList = arrayList2;
                j16 = j18;
                iVar.A(ph5.n0.P0(b0.c(655360)), j16);
                StringBuilder sb6 = new StringBuilder("delete existsIndex, localId: ");
                j17 = jC;
                sb6.append(dVar2.f321256a);
                sb6.append(", shopName: ");
                sb6.append(dVar2.f321258c);
                sb6.append(", shopAppId: ");
                sb6.append(dVar2.f321257b);
                obj = null;
                m2.j(str, sb6.toString(), null);
            } else {
                arrayList = arrayList2;
                j16 = j18;
                j17 = jC;
            }
            String str3 = str2;
            long j26 = j16;
            String str4 = str;
            iVar.s(655360, 1, j26, str3, j19, dVar2.f321258c);
            iVar.s(655360, 2, j26, str3, j19, n.i(dVar2.f321258c, false));
            iVar.s(655360, 3, j26, str3, j19, n.i(dVar2.f321258c, true));
            m2.j(str4, "insetIndex localId: " + dVar2.f321256a + ", shopName: " + dVar2.f321258c + ", shopAppId: " + dVar2.f321257b + ", shopTagModifyTime: " + dVar2.f321264i, null);
            obj = null;
            str = str4;
            arrayList2 = arrayList;
            jC = j17;
        }
        ArrayList arrayList4 = arrayList2;
        String str5 = str;
        long j27 = jC;
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            op.d dVar3 = (op.d) it5.next();
            iVar.A(ph5.n0.P0(b0.c(655360)), dVar3.f321256a);
            m2.j(str5, "deleteIndex localId: " + dVar3.f321256a + ", shopName: " + dVar3.f321258c + ", shopAppId: " + dVar3.f321257b, null);
            ((d0) ((z) n0.c(z.class))).Ka(1).A(ph5.n0.P0(b0.c(655360)), dVar3.f321256a);
        }
        iVar.H(-114L, j27);
        iVar.j();
        this.f271067n = arrayList4.size() + arrayList3.size();
        m2.j(str5, "ModifyWeShopIndex success", null);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "{updateSize: " + this.f271067n + '}';
    }
}
