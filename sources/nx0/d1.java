package nx0;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes7.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mx0.h0 f315017d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(mx0.h0 h0Var) {
        super(0);
        this.f315017d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("getContactFromRemote url: ");
        mx0.h0 h0Var = this.f315017d;
        sb6.append(h0Var.f307442b);
        sb6.append(", username: ");
        sb6.append(h0Var.f307443c);
        m2.j("MicroMsg.OpenIMKefuGetContactService", sb6.toString(), null);
        g1 g1Var = g1.f315038d;
        j1.d().g(new ox0.y(h0Var));
        return oh5.f0.f319900a;
    }
}
