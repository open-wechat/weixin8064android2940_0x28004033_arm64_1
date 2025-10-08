package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class n0 implements h3 {
    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.PbAppInfoManager", "errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0 && i17 == 0) {
            p0.f91939b = new m0((js1.b) oVar.f66621b.f66604a);
            o0 o0Var = p0.f91938a;
            if (o0Var != null) {
                o0Var.a(true);
            }
        } else {
            o0 o0Var2 = p0.f91938a;
            if (o0Var2 != null) {
                o0Var2.a(false);
            }
        }
        return 0;
    }
}
