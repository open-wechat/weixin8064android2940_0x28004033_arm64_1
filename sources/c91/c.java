package c91;

import com.tencent.mm.sdk.platformtools.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wq4.df5;
import wq4.u20;
import wq4.yf5;

/* loaded from: classes8.dex */
public abstract class c extends com.tencent.mm.ipcinvoker.wx_extension.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(df5 request, yf5 response) {
        super(request, response);
        o.g(request, "request");
        o.g(response, "response");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object h(c91.c r48, kotlin.coroutines.Continuation r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c91.c.h(c91.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public Object d(Continuation continuation) {
        return h(this, continuation);
    }

    public final void e(u20 u20Var) {
        String str = z.f182616a;
        if (vs4.c.a()) {
            o.d(u20Var);
        }
    }

    public abstract String f();

    public abstract String g();
}
