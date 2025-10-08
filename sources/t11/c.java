package t11;

import gl.pc;
import ht4.e0;
import ht4.l0;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class c extends pc {

    /* renamed from: p */
    public static final e0 f360230p;

    /* renamed from: q */
    public static final String[] f360231q;

    static {
        e0 e0VarInitAutoDBInfo = pc.initAutoDBInfo(c.class);
        f360230p = e0VarInitAutoDBInfo;
        String createSQLs = l0.getCreateSQLs(e0VarInitAutoDBInfo, "WxaSecurityStorageInfo");
        o.f(createSQLs, "getCreateSQLs(...)");
        f360231q = new String[]{createSQLs};
    }

    @Override // gl.pc, ht4.f0
    public e0 getDBInfo() {
        return f360230p;
    }
}
