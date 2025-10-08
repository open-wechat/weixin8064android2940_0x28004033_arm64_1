package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f358329d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z16) {
        super(1);
        this.f358329d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(value);
        boolean z16 = this.f358329d;
        if (zM318isSuccessimpl) {
            m2.j("MicroMsg.FlutterVoipService", "callback onModeChanged: " + z16, null);
        } else {
            m2.e("MicroMsg.FlutterVoipService", "callback onModeChanged: " + z16 + " error " + Result.m314exceptionOrNullimpl(value), null);
        }
        return f0.f319900a;
    }
}
