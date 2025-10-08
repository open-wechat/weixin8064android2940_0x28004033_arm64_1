package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class b implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final String f358300d;

    public b(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f358300d = msg;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(value);
        String str = this.f358300d;
        if (zM318isSuccessimpl) {
            m2.j("MicroMsg.FlutterVoipService", str, null);
        } else {
            m2.e("MicroMsg.FlutterVoipService", str + " error " + Result.m314exceptionOrNullimpl(value), null);
        }
        return f0.f319900a;
    }
}
