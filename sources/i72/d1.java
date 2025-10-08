package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;
import zd2.d4;

/* loaded from: classes.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267704f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267705g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f267706h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(u1 u1Var, qb2.m mVar, qb2.m mVar2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267703e = u1Var;
        this.f267704f = mVar;
        this.f267705g = mVar2;
        this.f267706h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f267703e, this.f267704f, this.f267705g, this.f267706h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267702d;
        u1 u1Var = this.f267703e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((qp2.f) ((oh5.n) u1Var.f267959o).getValue()).a();
            u1 u1Var2 = this.f267703e;
            qb2.m mVar = this.f267704f;
            b1 b1Var = b1.f267681d;
            this.f267702d = 1;
            if (u1.P3(u1Var2, mVar, 1, false, b1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorReplayCrossRoomBattleAgain end", null);
                ((qp2.f) ((oh5.n) u1Var.f267959o).getValue()).b();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        h4 h4Var = ((d4) u1Var.business(d4.class)).Y;
        if (h4Var != null && h4Var.f334434a != null) {
            u1 u1Var3 = this.f267703e;
            qb2.m mVar2 = this.f267705g;
            c1 c1Var = new c1(this.f267706h);
            this.f267702d = 2;
            if (u1.P3(u1Var3, mVar2, 3, false, c1Var, this) == aVar) {
                return aVar;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorReplayCrossRoomBattleAgain end", null);
        ((qp2.f) ((oh5.n) u1Var.f267959o).getValue()).b();
        return oh5.f0.f319900a;
    }
}
