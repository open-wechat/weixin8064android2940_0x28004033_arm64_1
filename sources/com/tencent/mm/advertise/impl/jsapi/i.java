package com.tencent.mm.advertise.impl.jsapi;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import dj.k0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/advertise/impl/jsapi/i;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/advertise/impl/jsapi/MBJsApiClearAdPushMsg$RequestType;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        MBJsApiClearAdPushMsg$RequestType requestType = (MBJsApiClearAdPushMsg$RequestType) obj;
        kotlin.jvm.internal.o.g(requestType, "requestType");
        boolean zDa = ((k0) ((dj.m) n0.c(dj.m.class))).da(requestType.f50515e, requestType.f50514d);
        if (!zDa) {
            m2.e("MicroMsg.MBJsApiClearAdPushMsg", "db operation failed", null);
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(zDa));
        }
    }
}
