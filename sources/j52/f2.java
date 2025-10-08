package j52;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f276994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f276995e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(m82.h hVar, Continuation continuation, s3 s3Var) {
        super(2, continuation);
        this.f276994d = hVar;
        this.f276995e = s3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f276994d, continuation, this.f276995e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f2 f2Var = (f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f276994d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMoreLiveNoticeOption", "createNotice: getLivePrepare error: " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        s3 s3Var = this.f276995e;
        if (jVar == null || (string = jVar.f23799g) == null) {
            string = s3Var.getContext().getString(R.string.msg_net_error);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        u7.g(s3Var.getContext(), string);
        return oh5.f0.f319900a;
    }
}
