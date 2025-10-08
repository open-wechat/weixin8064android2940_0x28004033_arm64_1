package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class h2 implements a65.a {
    public h2(k2 k2Var) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.TranslateHelper", "TranslateMsgBadcase cgiBack, errType:%s, errCode:%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        return fVar;
    }
}
