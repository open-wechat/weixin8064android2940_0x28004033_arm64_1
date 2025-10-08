package com.tencent.mm.plugin.brandservice.webprefetcher.debug;

import com.tencent.mm.ipcinvoker.f;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.plugin.webview.core.s1;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class b {
    public static final boolean a() {
        return r1.f171936a.a() && s1.a().getInt("debugPatchEnable", -1) == 1;
    }

    public static final String b() {
        String str = t3.b() ? z9.f182649a : z9.f182651c;
        o.d(str);
        IPCString iPCString = (IPCString) f.b(str, new IPCString("https://mp.weixin.qq.com/index/SetContainer"), a.f89233a);
        String str2 = iPCString != null ? iPCString.f64406d : null;
        return str2 == null ? "" : str2;
    }

    public static final void c(HashMap headers, String infoPrefix) {
        o.g(headers, "headers");
        o.g(infoPrefix, "infoPrefix");
        String str = z.f182616a;
    }
}
