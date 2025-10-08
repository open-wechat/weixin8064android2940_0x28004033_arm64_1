package tk1;

import gl.u0;
import ht4.e0;
import wq4.u8;

/* loaded from: classes4.dex */
public class a extends u0 {

    /* renamed from: t */
    public static final e0 f365168t = u0.initAutoDBInfo(a.class);

    public a() {
    }

    @Override // gl.u0, ht4.f0
    public e0 getDBInfo() {
        return f365168t;
    }

    public String toString() {
        return "BizAppMsgReportContext{field_appMsgReportContextId=" + this.field_appMsgReportContextId + ", field_url='" + this.field_url + "', field_reportTime=" + this.field_reportTime + ", field_aScene=" + this.field_aScene + '}';
    }

    public a(u8 u8Var) {
        this.field_url = u8Var.f411390d;
        this.field_reportTime = u8Var.f411391e;
    }
}
