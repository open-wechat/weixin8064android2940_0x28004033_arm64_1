package com.tencent.mm.plugin.expt.pageflow;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    public static e f94263b;

    /* renamed from: a, reason: collision with root package name */
    public String f94264a = null;

    public static e a() {
        if (f94263b == null) {
            f94263b = new e();
        }
        return f94263b;
    }

    public final r4 b() {
        int i16 = rg0.m.i();
        if (i16 == 0) {
            return null;
        }
        String str = i16 + "_WxPageFlow";
        if (!x8.D0(this.f94264a, str)) {
            m2.j("MicroMsg.MMPageFlowMMKV", "get mmkv change uin old[%s] new[%s]", this.f94264a, str);
            this.f94264a = str;
        }
        return r4.H(this.f94264a);
    }
}
