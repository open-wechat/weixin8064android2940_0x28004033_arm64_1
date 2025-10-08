package tk1;

import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f365169e = {l0.getCreateSQLs(a.f365168t, "BizAppMsgReportContext")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f365170f = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public final i0 f365171d;

    public b(i0 i0Var) {
        super(i0Var, a.f365168t, "BizAppMsgReportContext", f365170f);
        this.f365171d = i0Var;
    }

    public void G0(List list) {
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            delete((a) it.next(), new String[0]);
        }
        j1.u().f345459f.h(jB);
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean insert(a aVar) {
        aVar.field_appMsgReportContextId = aVar.field_reportTime;
        return super.insert(aVar);
    }
}
