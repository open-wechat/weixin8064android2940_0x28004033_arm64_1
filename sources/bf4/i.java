package bf4;

import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes2.dex */
public abstract class i extends com.tencent.mm.modelbase.i {
    public final void p(df5 request, yf5 response, int i16, String uri) {
        o.g(request, "request");
        o.g(response, "response");
        o.g(uri, "uri");
        l lVar = new l();
        lVar.f66574a = request;
        lVar.f66575b = response;
        lVar.f66577d = i16;
        lVar.f66576c = uri;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
