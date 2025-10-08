package com.tencent.cso;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/cso/CsoInitializeError;", "Ljava/lang/Error;", "Lkotlin/Error;", StateEvent.Name.MESSAGE, "", "(Ljava/lang/String;)V", "cso-loader_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CsoInitializeError extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CsoInitializeError(String message) {
        super(message);
        o.g(message, "message");
    }
}
