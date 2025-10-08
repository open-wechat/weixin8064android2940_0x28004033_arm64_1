package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.Metadata;
import yt.y2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/r;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class r implements com.tencent.mm.ipcinvoker.i<IPCBoolean, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        if (iPCBoolean == null && rVar != null) {
            rVar.a(new IPCVoid());
        }
        y2 y2Var = (y2) bv4.n0.c(y2.class);
        kotlin.jvm.internal.o.d(iPCBoolean);
        boolean z16 = iPCBoolean.f64400d;
        ((av.m) y2Var).getClass();
        ((r4) ((oh5.n) av.k.f9441d).getValue()).C(av.k.f9440c, z16);
    }
}
