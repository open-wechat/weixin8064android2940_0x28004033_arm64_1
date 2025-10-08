package g32;

import android.util.LongSparseArray;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.h11;
import wq4.i11;
import wq4.kd;
import wq4.mi2;
import wq4.ni2;
import wq4.oh5;
import wq4.rq0;
import wq4.wo2;

/* loaded from: classes2.dex */
public final class q2 extends qp2.o {

    /* renamed from: t, reason: collision with root package name */
    public final wo2 f235653t;

    /* renamed from: u, reason: collision with root package name */
    public final JSONObject f235654u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ d3 f235655v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(d3 d3Var, wo2 wo2Var, com.tencent.mm.protobuf.g gVar) {
        super(d3Var.f235405g, null, 2, null);
        this.f235655v = d3Var;
        this.f235653t = wo2Var;
        this.f235654u = new JSONObject();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h11 h11Var = new h11();
        d3Var.A.getClass();
        h11Var.set(1, np2.c.f(this.f338750n));
        h11Var.set(4, Integer.valueOf(d3Var.f235402d));
        h11Var.set(2, gVar);
        i4 i4Var = i4.f235504a;
        h11Var.set(5, i4Var.m());
        StringBuilder sb6 = new StringBuilder("[request#historyCgi] isPreload=");
        sb6.append(d3Var.f235407i);
        sb6.append(" tabType=");
        sb6.append(d3Var.f235402d);
        sb6.append(" pullType=");
        sb6.append(d3Var.f235403e);
        sb6.append(" lastBuffer=");
        sb6.append(gVar == null ? "null" : com.tencent.mm.sdk.platformtools.z2.b(gVar.f181696a));
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCgi", sb6.toString(), null);
        h11Var.set(3, i4Var.b(3814, this.f338750n));
        lVar.f66574a = h11Var;
        i11 i11Var = new i11();
        i11Var.set(0, new kd());
        kd kdVar = (kd) i11Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i11Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergethistory";
        lVar.f66577d = 3814;
        k(lVar.a());
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        i11 resp = (i11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var = (rq0) this.f235655v.A.getCustom(4);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f235654u;
    }

    @Override // qp2.j
    public boolean w() {
        return true;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357892f;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        d3 d3Var = this.f235655v;
        jSONObject.put("tabType", d3Var.f235402d);
        jSONObject.put("pullType", d3Var.f235403e);
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r29v0, types: [g32.q2, qp2.j, qp2.o] */
    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        s2 s2Var;
        LinkedList list;
        FinderObject finderObject;
        LinkedList list2;
        ni2 ni2Var;
        LinkedList list3;
        int i18;
        mi2 mi2Var;
        int i19;
        long j16;
        Iterator it;
        i11 resp = (i11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        boolean z16 = false;
        fk2.p1.f230543a.h(this.f235655v.f235402d, false);
        this.f235654u.put("size", resp.getList(1).size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList list4 = resp.getList(1);
        kotlin.jvm.internal.o.f(list4, "getObject(...)");
        d3 d3Var = this.f235655v;
        Iterator it5 = list4.iterator();
        while (it5.hasNext()) {
            FinderObject finderObject2 = (FinderObject) it5.next();
            kotlin.jvm.internal.o.d(finderObject2);
            if (j42.i0.y(finderObject2, z16)) {
                com.tencent.mm.plugin.finder.viewmodel.component.u1 u1VarA = com.tencent.mm.plugin.finder.viewmodel.component.u1.f127963d.a();
                al2 al2Var = this.f338750n;
                ?? integer = al2Var != null ? al2Var.getInteger(5) : z16;
                int i26 = d3Var.f235402d;
                boolean z17 = d3Var.f235407i;
                it = it5;
                String string = d3Var.A.getString(7);
                if (string == null) {
                    string = "";
                }
                u1VarA.b(new com.tencent.mm.plugin.finder.viewmodel.component.r1(finderObject2, integer, i26, z17, string, 1, jCurrentTimeMillis, 0L, 0L, 0L, y61.h.CTRL_INDEX, null));
            } else {
                it = it5;
            }
            it5 = it;
            z16 = false;
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        p1Var.n(this.f235655v.f235402d, false);
        t2 t2Var = this.f235655v.f235415t;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        boolean zA = t2Var.a(i16, i17, resp);
        if (zA) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderFeedCgi", "[onCgiBack#historyCgi] return! isPreload=" + this.f235655v.f235407i + " tabType=" + this.f235655v.f235402d + " pullType=" + this.f235655v.f235403e + " errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " isConsume=" + zA, null);
            u2 u2Var = this.f235655v.f235416u;
            if (u2Var != null) {
                ((a3) u2Var).a(i16, i17, str, resp);
                return;
            }
            return;
        }
        d3 d3Var2 = this.f235655v;
        wo2 wo2Var = this.f235653t;
        if (wo2Var != null) {
            s2Var = d3Var2.f(wo2Var);
        } else {
            d3Var2.getClass();
            s2Var = new s2();
        }
        r2 r2Var = d3Var2.A;
        kotlin.jvm.internal.o.g(r2Var, "<set-?>");
        s2Var.f235703i = r2Var;
        s2Var.getList(1).addAll(resp.getList(1));
        s2Var.f235698d = resp.getInteger(3);
        s2Var.set(2, resp.getByteString(2));
        ni2 ni2Var2 = (ni2) s2Var.getCustom(9);
        if (ni2Var2 == null) {
            ni2Var2 = new ni2();
        }
        s2Var.set(9, ni2Var2);
        ni2 ni2Var3 = (ni2) s2Var.getCustom(9);
        if (ni2Var3 != null) {
            ni2 ni2Var4 = (ni2) resp.getCustom(4);
            if (ni2Var4 != null) {
                i19 = 0;
                j16 = ni2Var4.getLong(0);
            } else {
                i19 = 0;
                j16 = 0;
            }
            ni2Var3.set(i19, Long.valueOf(j16));
        }
        ni2 ni2Var5 = (ni2) s2Var.getCustom(9);
        if (ni2Var5 != null) {
            ni2 ni2Var6 = (ni2) resp.getCustom(4);
            if (ni2Var6 != null) {
                i18 = 1;
                mi2Var = (mi2) ni2Var6.getCustom(1);
            } else {
                i18 = 1;
                mi2Var = null;
            }
            ni2Var5.set(i18, mi2Var);
        }
        ni2 ni2Var7 = (ni2) resp.getCustom(4);
        if (ni2Var7 != null && (list2 = ni2Var7.getList(2)) != null && (ni2Var = (ni2) s2Var.getCustom(9)) != null && (list3 = ni2Var.getList(2)) != null) {
            list3.addAll(list2);
        }
        if (!this.f235655v.A.f235665d) {
            wo2 wo2Var2 = this.f235653t;
            s2Var.f235700f = (wo2Var2 == null || (list = wo2Var2.getList(1)) == null || (finderObject = (FinderObject) ph5.n0.i0(list)) == null) ? -1L : finderObject.getId();
        }
        int size = resp.getList(1).size();
        s2Var.f235701g = size;
        p1Var.a(this.f235655v.f235402d, size);
        s2Var.f235702h = true;
        if (i16 == 0 && i17 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 153L, 1L, false);
            sf2.c3.f355288d.j(this.f235655v.A.getList(9));
        } else if (i16 == 4) {
            ql3.f.INSTANCE.idkeyStat(1279L, 154L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 155L, 1L, false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCgi", "[onCgiBack#historyCgi] errCode=" + i17 + " errMsg=" + str + " isConsume=" + zA + ", isPreload=" + this.f235655v.f235407i + " tabType=" + this.f235655v.f235402d + " pullType=" + this.f235655v.f235403e + ", historySize=" + s2Var.f235701g + " continue_flag=" + resp.getInteger(3) + ' ' + j42.i0.j(resp.getList(1)), null);
        cl2.k kVar = cl2.k.f24702a;
        int i27 = this.f235655v.f235402d;
        LinkedList<FinderObject> list5 = resp.getList(1);
        kotlin.jvm.internal.o.f(list5, "getObject(...)");
        HashMap map = cl2.k.f24705d;
        synchronized (map) {
            Integer numValueOf = Integer.valueOf(i27);
            Object longSparseArray = map.get(numValueOf);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray();
                map.put(numValueOf, longSparseArray);
            }
            LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray;
            for (FinderObject finderObject3 : list5) {
                longSparseArray2.append(finderObject3.getId(), Long.valueOf(finderObject3.getId()));
            }
        }
        this.f235655v.g(i16, i17, str, s2Var);
    }
}
