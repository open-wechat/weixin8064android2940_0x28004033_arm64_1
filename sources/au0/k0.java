package au0;

/* loaded from: classes10.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f9216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var) {
        super(0);
        this.f9216d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.network.v0 reqResp = this.f9216d.f9219a.getReqResp();
        if (reqResp != null) {
            return reqResp.getUri();
        }
        return null;
    }
}
