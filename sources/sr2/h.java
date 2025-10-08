package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f358322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16) {
        super(1);
        this.f358322d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(((Result) obj).getValue());
        int i16 = this.f358322d;
        if (zM318isSuccessimpl) {
            m2.j("MicroMsg.FlutterVoipService", "callback onConnected(" + i16 + ')', null);
        } else {
            m2.e("MicroMsg.FlutterVoipService", "callback onConnected(" + i16 + ") error", null);
        }
        return f0.f319900a;
    }
}
