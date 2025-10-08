package wz1;

import ah0.v;
import com.tencent.mm.autogen.mmdata.rpt.FavSpecificActionStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Order;
import com.tencent.wcdb.winq.OrderingTerm;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.n;
import vz1.d2;
import vz1.k3;

/* loaded from: classes10.dex */
public final class k implements k3 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f418267a = oh5.h.a(g.f418255d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f418268b = oh5.h.a(new h(this));

    @Override // vz1.k3
    public void a(d2 d2Var, String callMsg, int i16, int i17) {
        o.g(callMsg, "callMsg");
        if (d2Var == null) {
            return;
        }
        v.N("THREAD.FavDelManager", new j(d2Var, i16, i17, callMsg, this));
    }

    @Override // vz1.k3
    public void b() {
        Object value = ((n) this.f418268b).getValue();
        o.f(value, "getValue(...)");
        List<R> allObjects = ((Table) value).getAllObjects(new OrderingTerm(da5.d.f209602d).order(Order.Desc), f.class);
        o.f(allObjects, "getAllObjects(...)");
        m2.j("MicroMsg.FavDelMgr", "------ printAllDelInfo ----- size:%s", Integer.valueOf(allObjects.size()));
        Iterator it = allObjects.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            m2.j("MicroMsg.FavDelMgr", " ---- index:%s ----", 0);
            throw null;
        }
    }

    @Override // vz1.k3
    public void c(List list, String callMsg, int i16, int i17) {
        o.g(callMsg, "callMsg");
        if (list == null) {
            return;
        }
        v.N("THREAD.FavDelManager", new i(list, i16, i17, callMsg, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(d2 d2Var, String str, int i16, int i17) {
        oh5.g gVar = this.f418268b;
        try {
            Object value = ((n) gVar).getValue();
            o.f(value, "getValue(...)");
            Field field = da5.d.f209601c;
            da5.o oVar = (da5.o) ((Table) value).getFirstObject(field.eq(d2Var.field_id));
            da5.o oVar2 = oVar == null ? new da5.o() : oVar;
            oVar2.f209692a = d2Var.field_id;
            oVar2.f209693b = kc.c();
            oVar2.f209696e = z.f182616a + '_' + z.f182620e;
            oVar2.f209697f = i16;
            oVar2.f209698g = d2Var.field_type;
            oVar2.f209699h = d2Var.field_updateTime;
            oVar2.f209700i = oVar2.f209700i | i17;
            Object value2 = ((n) gVar).getValue();
            o.f(value2, "getValue(...)");
            ((Table) value2).updateObject((Table) oVar2, field.eq(oVar2.f209692a));
            StringBuilder sb6 = new StringBuilder("updateDelInfoInner: %s, curInfoNull=");
            sb6.append(oVar == null);
            sb6.append("\uff0c replaceInfo:");
            sb6.append(oVar2);
            m2.j("MicroMsg.FavDelMgr", sb6.toString(), Integer.valueOf(d2Var.field_id));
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
