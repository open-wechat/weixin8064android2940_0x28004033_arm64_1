package com.tencent.mm.plugin.appbrand.appcache;

import gl.sc;

/* loaded from: classes4.dex */
public final class mb extends sc {

    /* renamed from: r */
    public static final ht4.e0 f71283r;

    /* renamed from: s */
    public static final String[] f71284s;

    static {
        ht4.e0 e0VarInitAutoDBInfo = sc.initAutoDBInfo(mb.class);
        f71283r = e0VarInitAutoDBInfo;
        String createSQLs = ht4.l0.getCreateSQLs(e0VarInitAutoDBInfo, "WxaVersionTemplateIdMapping");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f71284s = new String[]{createSQLs};
    }

    @Override // gl.sc, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71283r;
    }
}
