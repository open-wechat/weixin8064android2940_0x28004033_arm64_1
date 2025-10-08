package com.tencent.mm.udr;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.BatchCheckParameterModel;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/udr/j0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/udr/api/BatchCheckParameterModel;", "Landroid/os/Bundle;", "<init>", "()V", "udr-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class j0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        BatchCheckParameterModel data = (BatchCheckParameterModel) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("UDRFeatureService", "BatchCheckTask invoke", null);
        zv4.t.g().c(data.f184869d, data.f184870e, data.f184871f, data.f184872g, new i0(callback));
    }
}
