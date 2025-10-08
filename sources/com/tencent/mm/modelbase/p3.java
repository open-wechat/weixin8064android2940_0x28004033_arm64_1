package com.tencent.mm.modelbase;

/* loaded from: classes11.dex */
public class p3 extends ol5.c {
    public p3(q3 q3Var) {
    }

    @Override // ol5.c
    public void a(int i16, String str, String str2) {
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WtloginMgr.Core", "[%s]%s", str, str2);
        } else if (i16 != 2 && i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WtloginMgr.Core", "[%s]%s", str, str2);
        }
    }
}
