package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f358328d = new l();

    public l() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (Result.m318isSuccessimpl(((Result) obj).getValue())) {
            m2.j("MicroMsg.FlutterVoipService", "callback onMinimized", null);
        } else {
            m2.e("MicroMsg.FlutterVoipService", "callback onMinimized error", null);
        }
        return f0.f319900a;
    }
}
