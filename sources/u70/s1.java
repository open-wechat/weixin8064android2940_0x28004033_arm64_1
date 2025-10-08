package u70;

import com.tencent.mm.ui.base.FlowLayout;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import wq4.i95;

/* loaded from: classes.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370623e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370624f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370625g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f370626h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f370627i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f370628m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.a f370629n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370630o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f370631p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f370632q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(String str, k2 k2Var, FlowLayout flowLayout, di5.a aVar, di5.a aVar2, di5.a aVar3, di5.a aVar4, FlowLayout flowLayout2, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f370623e = str;
        this.f370624f = k2Var;
        this.f370625g = flowLayout;
        this.f370626h = aVar;
        this.f370627i = aVar2;
        this.f370628m = aVar3;
        this.f370629n = aVar4;
        this.f370630o = flowLayout2;
        this.f370631p = lVar;
        this.f370632q = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f370623e, this.f370624f, this.f370625g, this.f370626h, this.f370627i, this.f370628m, this.f370629n, this.f370630o, this.f370631p, this.f370632q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370622d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1Var = e1.f370457a;
            int i17 = this.f370624f.f370520i ? 1 : 2;
            this.f370622d = 1;
            objA = e1Var.a(this.f370623e, i17, this);
            if (objA == aVar) {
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
            objA = obj;
        }
        i80.u uVar = (i80.u) objA;
        StringBuilder sb6 = new StringBuilder("initRecommendRemark() called getRecommendList result remark:");
        sb6.append(uVar.f268228a.size());
        sb6.append(" phone:");
        sb6.append(uVar.f268229b.size());
        sb6.append(" img:");
        i95 i95Var = uVar.f268230c;
        sb6.append(i95Var != null ? new Long(i95Var.getLong(4)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", sb6.toString(), null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        r1 r1Var = new r1(this.f370624f, this.f370623e, this.f370625g, this.f370626h, this.f370627i, this.f370628m, this.f370629n, this.f370630o, this.f370631p, uVar, this.f370632q, null);
        this.f370622d = 2;
        if (kotlinx.coroutines.l.g(f3Var, r1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
