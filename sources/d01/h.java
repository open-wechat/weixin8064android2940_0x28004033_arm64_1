package d01;

import gl.q9;
import ht4.e0;
import wq4.q24;

/* loaded from: classes4.dex */
public class h extends q9 {

    /* renamed from: v */
    public static final e0 f207328v = q9.initAutoDBInfo(h.class);

    public h() {
        this.field_uid = "0";
        this.field_name = "";
        this.field_devicetype = "";
        this.field_createtime = 0L;
        this.field_online = false;
    }

    @Override // gl.q9, ht4.f0
    public e0 getDBInfo() {
        return f207328v;
    }

    public h(String str, String str2, String str3, long j16, boolean z16) {
        this.field_uid = str;
        this.field_name = str2;
        this.field_devicetype = str3;
        this.field_createtime = j16;
        this.field_online = z16;
    }

    public h(q24 q24Var) {
        this.field_uid = q24Var.f407961d;
        this.field_devicetype = q24Var.f407963f;
        this.field_name = q24Var.f407962e;
        this.field_createtime = q24Var.f407964g;
        this.field_online = q24Var.f407965h;
    }
}
