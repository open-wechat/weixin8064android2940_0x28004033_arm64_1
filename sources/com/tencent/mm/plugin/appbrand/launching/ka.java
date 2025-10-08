package com.tencent.mm.plugin.appbrand.launching;

import java.io.IOException;
import java.util.List;

/* loaded from: classes8.dex */
public final class ka extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ na f79855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(na naVar) {
        super(1);
        this.f79855d = naVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        List resultPkgList = (List) obj;
        kotlin.jvm.internal.o.g(resultPkgList, "resultPkgList");
        this.f79855d.a(new ModularizingPkgRetrieverContract$IPCCallResult(2, null, resultPkgList, true, 0, null, 50, null));
        return oh5.f0.f319900a;
    }
}
