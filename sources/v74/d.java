package v74;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.h00;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.kd;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f380043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Continuation continuation) {
        super(1);
        this.f380043d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h00 response = (h00) obj;
        kotlin.jvm.internal.o.g(response, "response");
        StringBuilder sb6 = new StringBuilder("doJoinMembership result response.ret: ");
        kd baseResponse = response.getBaseResponse();
        sb6.append(baseResponse != null ? Integer.valueOf(baseResponse.f403044d) : null);
        m2.j("MicroMsg.TingMembershipHelper", sb6.toString(), null);
        this.f380043d.resumeWith(Result.m311constructorimpl(response));
        return f0.f319900a;
    }
}
