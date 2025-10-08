package xq1;

import gl.t1;
import ht4.e0;
import wq4.y14;

/* loaded from: classes12.dex */
public final class e extends t1 {

    /* renamed from: v */
    public static final e0 f426906v = t1.initAutoDBInfo(e.class);

    @Override // gl.t1, ht4.f0
    public e0 getDBInfo() {
        e0 info = f426906v;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public String toString() {
        y14 y14Var = new y14();
        y14Var.parseFrom(this.field_itemInfo);
        return this.field_localItemReportId + '_' + y14Var.f414829e.f400750d.f399009e + '_' + y14Var.f414829e.f400751e;
    }
}
