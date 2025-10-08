package com.tencent.mm.plugin.appbrand.luggage.customize;

import java.io.InputStream;

/* loaded from: classes8.dex */
public class f0 implements o0.a {

    /* renamed from: a */
    public final /* synthetic */ l21.c f80623a;

    public f0(g0 g0Var, l21.c cVar) {
        this.f80623a = cVar;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        InputStream inputStream = (InputStream) obj;
        l21.c cVar = this.f80623a;
        if (cVar == null) {
            return null;
        }
        cVar.a(inputStream);
        return null;
    }
}
