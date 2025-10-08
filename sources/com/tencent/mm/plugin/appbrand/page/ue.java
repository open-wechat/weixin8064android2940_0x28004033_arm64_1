package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.appbrand.commonjni.buffer.BufferUtilsJNI;
import java.util.function.Function;

/* loaded from: classes8.dex */
public final class ue implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f82053a;

    public ue(di5.a aVar) {
        this.f82053a = aVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return (BufferUtilsJNI.BufferHolderJNI) this.f82053a.invoke();
    }
}
