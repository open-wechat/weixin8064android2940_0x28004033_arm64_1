package com.tencent.mm.console;

import com.tencent.mm.vfs.r6;

/* loaded from: classes.dex */
public class e implements di5.l {
    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        r6 r6Var = (r6) obj;
        if (r6Var == null) {
            str = "check udr null";
        } else {
            str = "check udr: " + r6Var.o();
        }
        com.tencent.mm.sdk.platformtools.m2.j("shortlink", str, null);
        return null;
    }
}
