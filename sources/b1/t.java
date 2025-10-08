package b1;

import org.chromium.net.NetError;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f10816d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(r1 r1Var) {
        super(0);
        this.f10816d = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        int iD = (this.f10816d.d() / 90) * 90;
        return ji5.p.l(Math.max(iD + NetError.ERR_CERT_COMMON_NAME_INVALID, 0), iD + 90 + 200);
    }
}
