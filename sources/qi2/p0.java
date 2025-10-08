package qi2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f337412d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f337413e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(boolean z16, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f337412d = z16;
        this.f337413e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b it = (ge4.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("Finder.FinderPaidCollectionPayUIC", "#orderAndPay onSuccess", null);
        if (this.f337412d) {
            rg0.j1.u().d().x(y2.USERINFO_FINDER_COURSE_PAY_BOOLEAN_SYNC, Boolean.TRUE);
        } else {
            rg0.j1.u().d().x(y2.USERINFO_FINDER_DRAMA_PAY_BOOLEAN_SYNC, Boolean.TRUE);
        }
        kotlin.jvm.internal.h0 h0Var = this.f337413e;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new k0(true, "", "", 0)));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
