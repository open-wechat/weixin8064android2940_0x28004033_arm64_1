package v74;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.d00;
import gf5.dz;
import gf5.h00;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.kd;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f380052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f380053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d00 f380054f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f380055g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Continuation f380056h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(z zVar, d00 d00Var, a aVar, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f380053e = zVar;
        this.f380054f = d00Var;
        this.f380055g = aVar;
        this.f380056h = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f380053e, this.f380054f, this.f380055g, this.f380056h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kd baseResponse;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380052d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f380052d = 1;
            obj = this.f380053e.b(this.f380054f, 1, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        h00 h00Var = (h00) obj;
        boolean z16 = (h00Var == null || (baseResponse = h00Var.getBaseResponse()) == null || baseResponse.f403044d != 0) ? false : true;
        Continuation continuation = this.f380056h;
        if (z16) {
            a aVar2 = this.f380055g;
            if (aVar2 != null) {
                aVar2.f380034b = h00Var.f240493h[3] ? h00Var.f240490e : new dz();
            }
            StringBuilder sb6 = new StringBuilder("joinMembershipByWeCoin success, respBuffer length: ");
            sb6.append((h00Var.f240493h[2] ? h00Var.f240489d : com.tencent.mm.protobuf.g.f181695b).f181696a.length);
            m2.j("MicroMsg.TingMembershipHelper", sb6.toString(), null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl((h00Var.f240493h[2] ? h00Var.f240489d : com.tencent.mm.protobuf.g.f181695b).g()));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
