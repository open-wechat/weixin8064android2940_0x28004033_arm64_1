package b64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import ht4.e0;
import p64.f1;

/* loaded from: classes10.dex */
public final class g extends g64.e {
    public static final e0 W = g64.e.initAutoDBInfo(g64.e.class);
    public String V = "";

    @Override // g64.e, ht4.f0
    public e0 getDBInfo() {
        e0 _dbInfo = W;
        kotlin.jvm.internal.o.f(_dbInfo, "_dbInfo");
        return _dbInfo;
    }

    public final String getUserName() {
        if (this.V.length() > 0) {
            return this.V;
        }
        if (kotlin.jvm.internal.o.b(this.field_HashUserName, f1.a())) {
            String field_HashUserName = this.field_HashUserName;
            kotlin.jvm.internal.o.f(field_HashUserName, "field_HashUserName");
            return field_HashUserName;
        }
        String str = this.field_HashUserName;
        if (str == null || str.length() == 0) {
            m2.o("MicroMsg.TextStatusUtils", "getUserNameByHash: failed", new Object[0]);
            return "";
        }
        d3 d3VarAa = ((vx2.q) ((wx2.e) n0.c(wx2.e.class))).aa(str, 1);
        String strH1 = d3VarAa != null ? d3VarAa.h1() : "";
        return strH1 == null ? "" : strH1;
    }
}
