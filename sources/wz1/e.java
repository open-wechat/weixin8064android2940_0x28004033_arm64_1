package wz1;

import ah0.v;
import com.tencent.mm.autogen.mmdata.rpt.FavSpecificActionStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.h3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.g0;
import lt4.i0;
import nt0.kc;
import oh5.n;
import ph5.c0;
import vz1.d2;
import vz1.k3;

/* loaded from: classes10.dex */
public final class e implements k3 {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f418253a = h3.f249816p;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f418254b = oh5.h.a(b.f418242d);

    @Override // vz1.k3
    public void a(d2 d2Var, String callMsg, int i16, int i17) {
        o.g(callMsg, "callMsg");
        if (d2Var == null) {
            return;
        }
        v.N("THREAD.FavDelManager", new d(d2Var, i16, i17, callMsg, this));
    }

    @Override // vz1.k3
    public void b() {
        d0 d0VarI = this.f418253a.i();
        d0VarI.e(h3.f249818r.u());
        ArrayList arrayList = (ArrayList) d0VarI.a().k((ht4.i0) ((n) this.f418254b).getValue(), a.class);
        m2.j("MicroMsg.FavDelMgr", "------ printAllDelInfo ----- size:%s", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            m2.j("MicroMsg.FavDelMgr", " ---- index:%s ----", Integer.valueOf(i16));
            m2.j("MicroMsg.FavDelMgr", ((a) next).toString(), null);
            i16 = i17;
        }
    }

    @Override // vz1.k3
    public void c(List list, String callMsg, int i16, int i17) {
        o.g(callMsg, "callMsg");
        if (list == null) {
            return;
        }
        v.N("THREAD.FavDelManager", new c(list, i16, i17, callMsg, this));
    }

    public final void d(d2 d2Var, String str, int i16, int i17) {
        try {
            int i18 = d2Var.field_id;
            d0 d0VarI = h3.f249816p.i();
            d0VarI.f300465d = h3.f249817q.i(Integer.valueOf(i18));
            d0VarI.f300464c = "MicroMsg.SDK.BaseFavDelInfo";
            g0 g0VarA = d0VarI.a();
            oh5.g gVar = this.f418254b;
            a aVar = (a) g0VarA.o((ht4.i0) ((n) gVar).getValue(), a.class);
            a aVar2 = aVar == null ? new a() : aVar;
            aVar2.K0(d2Var.field_id);
            aVar2.I0(kc.c());
            aVar2.F0(z.f182616a + '_' + z.f182620e);
            aVar2.J0(i16);
            aVar2.L0(d2Var.field_type);
            aVar2.O0(d2Var.field_updateTime);
            aVar2.G0(aVar2.y0() | i17);
            long jA = new it4.d(aVar2, null, null, "MicroMsg.SDK.BaseFavDelInfo").a((ht4.i0) ((n) gVar).getValue());
            StringBuilder sb6 = new StringBuilder("updateDelInfoInner: %s, curInfoNull=");
            sb6.append(aVar == null);
            sb6.append("\uff0c replaceInfo:");
            sb6.append(aVar2);
            sb6.append(" replaceRet:%s");
            m2.j("MicroMsg.FavDelMgr", sb6.toString(), Integer.valueOf(d2Var.field_id), Long.valueOf(jA));
            FavSpecificActionStruct favSpecificActionStruct = new FavSpecificActionStruct();
            favSpecificActionStruct.f53473d = 1L;
            favSpecificActionStruct.f53476g = d2Var.field_id;
            favSpecificActionStruct.f53474e = i16;
            favSpecificActionStruct.f53475f = i17;
            favSpecificActionStruct.k();
        } catch (Throwable th6) {
            m2.n("MicroMsg.FavDelMgr", th6, "updateDelInfoInner err", new Object[0]);
        }
    }
}
