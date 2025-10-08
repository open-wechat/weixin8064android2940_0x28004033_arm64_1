package com.tencent.mm.wexnet;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/wexnet/c;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class c implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        m2.j("MicroMsg.XNET.XNetLibLoaderHelper.DoCheckResUpdateTask", "doCheck", null);
        rw.r rVar2 = (rw.r) n0.c(rw.r.class);
        x xVar = y.f201002a;
        ((qw.a) rVar2).aa(com.tencent.mm.sdk.platformtools.z.f182626k ? 109 : 108);
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
