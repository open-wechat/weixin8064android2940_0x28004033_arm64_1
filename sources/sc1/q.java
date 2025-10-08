package sc1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f354726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n1 n1Var) {
        super(1);
        this.f354726d = n1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.CgiWxaAppGetUserAuthorizeScopeList", "invokeOnCancellation", null);
        c3.b(this.f354726d);
        return oh5.f0.f319900a;
    }
}
