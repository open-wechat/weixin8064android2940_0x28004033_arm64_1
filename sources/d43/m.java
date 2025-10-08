package d43;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.p1;
import wq4.v55;

/* loaded from: classes4.dex */
public class m implements p1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f208123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v55 f208124b;

    public m(int i16, v55 v55Var) {
        this.f208123a = i16;
        this.f208124b = v55Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.p1
    public void a(Object obj) {
        m2.j("MicroMsg.QueryWeChatWalletManager", "get from push done: %s", obj);
        long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        new c(jLongValue, this.f208124b).j().i(new o()).s(new n(this.f208123a, jLongValue));
    }
}
