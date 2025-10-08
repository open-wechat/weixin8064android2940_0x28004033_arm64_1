package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i f358323d = new i();

    public i() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (Result.m318isSuccessimpl(value)) {
            m2.j("MicroMsg.FlutterVoipService", "callback onError", null);
        } else {
            m2.e("MicroMsg.FlutterVoipService", "callback onError " + Result.m314exceptionOrNullimpl(value), null);
        }
        return f0.f319900a;
    }
}
