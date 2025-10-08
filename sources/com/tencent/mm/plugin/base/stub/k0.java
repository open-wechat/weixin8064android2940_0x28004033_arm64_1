package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import nt0.z9;
import rg0.j1;

/* loaded from: classes9.dex */
public class k0 extends f8 {
    public k0(WXCommProvider wXCommProvider, long j16, Boolean bool, boolean z16) {
        super(j16, bool, z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Boolean] */
    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        String strValueOf = "MicroMsg.WXCommProvider";
        try {
            m2.j("MicroMsg.WXCommProvider", "checkIsLogin run", null);
            if (j1.a()) {
                m2.j("MicroMsg.WXCommProvider", "checkIsLogin doScene", null);
                strValueOf = Boolean.valueOf(n8.e().h(new z9(new j0(this), null), 0));
            } else {
                strValueOf = Boolean.FALSE;
            }
            return strValueOf;
        } catch (Exception unused) {
            m2.e(strValueOf, "exception in NetSceneLocalProxy.", null);
            Boolean bool = Boolean.FALSE;
            c(bool);
            return bool;
        }
    }
}
