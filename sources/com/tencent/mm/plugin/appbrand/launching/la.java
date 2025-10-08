package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class la extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ na f79891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(na naVar) {
        super(1);
        this.f79891d = naVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        WxaPkgLoadProgress wholeProgressInfo = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(wholeProgressInfo, "wholeProgressInfo");
        this.f79891d.a(new ModularizingPkgRetrieverContract$IPCCallResult(1, wholeProgressInfo, null, false, 0, null, 60, null));
        return oh5.f0.f319900a;
    }
}
