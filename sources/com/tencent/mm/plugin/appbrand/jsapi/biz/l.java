package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import cv.a3;
import cv.w0;
import cv.z2;
import kotlin.Metadata;
import yt.y2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/l;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class l implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        com.tencent.wechat.mm.biz.c0 c0VarC;
        IPCInteger iPCInteger = (IPCInteger) obj;
        if (iPCInteger == null && rVar != null) {
            rVar.a(new IPCVoid());
        }
        y2 y2Var = (y2) bv4.n0.c(y2.class);
        kotlin.jvm.internal.o.d(iPCInteger);
        int i16 = iPCInteger.f64404d;
        ((av.m) y2Var).getClass();
        if (w0.f206343a.j() && (c0VarC = a3.f206169a.c()) != null) {
            c0VarC.E(i16, z2.f206377a);
        }
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
