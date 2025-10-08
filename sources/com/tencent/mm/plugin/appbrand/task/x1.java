package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.processes.LuggageServiceType;

/* loaded from: classes8.dex */
public final class x1 extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(LuggageServiceType type) {
        super("unexpected service type:" + type.name());
        kotlin.jvm.internal.o.g(type, "type");
    }
}
