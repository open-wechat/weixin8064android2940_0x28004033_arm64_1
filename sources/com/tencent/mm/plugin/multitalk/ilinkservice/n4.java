package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class n4 {

    /* renamed from: a */
    public final Map f140932a = new ConcurrentHashMap(1);

    public final void a(int i16, int i17, String str, j4 j4Var, boolean z16, m4 m4Var) {
        i4.INSTANCE.H(new k4(this, m4Var, i16, i17, str, j4Var, z16));
    }

    public void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkSessionMgr", "hy: on exit", null);
        if (x8.K0(str)) {
            return;
        }
        ((ConcurrentHashMap) this.f140932a).remove(str);
    }
}
