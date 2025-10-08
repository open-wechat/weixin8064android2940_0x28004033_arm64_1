package com.tencent.mm.advertise.impl.jsapi;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cw3.y;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/advertise/impl/jsapi/f;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/advertise/impl/jsapi/MBJsApiAdDataReport$ADDataReportEvent;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
public final class f implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        MBJsApiAdDataReport$ADDataReportEvent data = (MBJsApiAdDataReport$ADDataReportEvent) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MBJsApiAdDataReport", "invoke: " + data, null);
        ((pq3.c) ((y) n0.c(y.class))).aa(data.f50513e, data.f50512d, (int) x8.i1());
        callback.a(new IPCVoid());
    }
}
