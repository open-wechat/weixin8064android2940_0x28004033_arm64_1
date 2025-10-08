package com.tencent.mm.plugin.normsg;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes.dex */
class t implements k0 {
    private t() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String strFa;
        Throwable th6;
        try {
            m2.j("MicroMsg.NormsgSourceImpl", "run wkrpt", null);
            strFa = ((qw.a) ((rw.r) n0.c(rw.r.class))).fa(145, 1);
        } catch (Throwable th7) {
            strFa = "";
            th6 = th7;
        }
        try {
        } catch (Throwable th8) {
            th6 = th8;
            m2.j("MicroMsg.NormsgSourceImpl", "run wkrpt failed:%s", th6.toString());
            return new IPCString(str);
        }
        String str = TextUtils.isEmpty(strFa) ? "" : strFa;
        return new IPCString(str);
    }
}
