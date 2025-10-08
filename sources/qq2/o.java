package qq2;

import fn2.m0;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes12.dex */
public final class o extends m0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(al2 contextObj) {
        super(contextObj);
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
    }

    @Override // fn2.m0, b74.r
    public void c(b74.b data, String str) {
        kotlin.jvm.internal.o.g(data, "data");
        super.c(data, str);
        if (str != null) {
            n53.c0.f308945a.b().g(str, true, 0);
        }
    }

    @Override // fn2.m0, b74.r
    public void d(b74.h data, String str) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        super.d(data, str);
        if (str != null) {
            n53.c0.f308945a.b().g(str, false, 0);
        }
    }
}
