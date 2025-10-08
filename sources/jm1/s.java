package jm1;

import wq4.df5;
import wq4.yf5;

/* loaded from: classes2.dex */
public abstract class s extends com.tencent.mm.modelbase.i {
    public final void p(df5 request, yf5 response, int i16, String uri) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(uri, "uri");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = request;
        lVar.f66575b = response;
        lVar.f66577d = i16;
        lVar.f66576c = uri;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}
