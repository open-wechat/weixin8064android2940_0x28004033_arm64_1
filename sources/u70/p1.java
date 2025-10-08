package u70;

import com.tencent.mm.ui.base.FlowLayout;
import java.io.IOException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f370564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370565f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f370566g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370567h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f370568i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f370569m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(k2 k2Var, String str, di5.a aVar, FlowLayout flowLayout, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f370564e = k2Var;
        this.f370565f = str;
        this.f370566g = aVar;
        this.f370567h = flowLayout;
        this.f370568i = z16;
        this.f370569m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f370564e, this.f370565f, this.f370566g, this.f370567h, this.f370568i, this.f370569m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370563d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.f370566g.invoke();
            this.f370563d = 1;
            obj = this.f370564e.E3(this.f370565f, list, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        List list2 = (List) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "initRecommendPhone called getRecommendList result phone:" + list2.size(), null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        o1 o1Var = new o1(this.f370567h, list2, this.f370564e, this.f370568i, this.f370565f, this.f370569m, null);
        this.f370563d = 2;
        if (kotlinx.coroutines.l.g(f3Var, o1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
