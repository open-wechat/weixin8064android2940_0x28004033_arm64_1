package com.tencent.luggage.sdk.processes;

import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/luggage/sdk/processes/z;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lge/n;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class z implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        LuggageClientProcessMessage luggageClientProcessMessage = (LuggageClientProcessMessage) obj;
        ee.g gVar = ee.g.f220579a;
        kotlin.jvm.internal.o.e(luggageClientProcessMessage, "null cannot be cast to non-null type com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage<in com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU>");
        gVar.a(luggageClientProcessMessage);
        return IPCVoid.f64407d;
    }
}
