package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import com.tencent.mm.storage.t6;

@cv4.b
/* loaded from: classes.dex */
public final class v2 extends bv4.w implements z40.i {
    public z40.m aa(Context context, t6 msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        dq4.r rVarB = dq4.r.b(com.tencent.mm.sdk.platformtools.a3.f181960a, msg);
        boolean z16 = rVarB.f215598f;
        String digest = rVarB.f215594b;
        kotlin.jvm.internal.o.f(digest, "digest");
        return new z40.m(z16, digest, rVarB.j(), null);
    }
}
