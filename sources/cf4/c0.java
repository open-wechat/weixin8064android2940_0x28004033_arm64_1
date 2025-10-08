package cf4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class c0 implements af4.o {

    /* renamed from: a */
    public final /* synthetic */ e0 f23411a;

    public c0(e0 e0Var) {
        this.f23411a = e0Var;
    }

    @Override // af4.o
    public void a(int i16, int i17, String errorMsg) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        m2.e("WeCoinSubscribeLogic", "auth fail", null);
        this.f23411a.f23416a.f237871c.invoke(new ge4.n(ge4.p.f237874d));
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        m2.j("WeCoinSubscribeLogic", "auth success", null);
        this.f23411a.b();
    }
}
