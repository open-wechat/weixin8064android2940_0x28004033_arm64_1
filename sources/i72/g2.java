package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;
import qb2.yc;
import zd2.d4;

/* loaded from: classes.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267751d;

    /* renamed from: e */
    public final /* synthetic */ y2 f267752e;

    /* renamed from: f */
    public final /* synthetic */ yc f267753f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f267754g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(y2 y2Var, yc ycVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267752e = y2Var;
        this.f267753f = ycVar;
        this.f267754g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f267752e, this.f267753f, this.f267754g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267751d;
        y2 y2Var = this.f267752e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((qp2.f) ((oh5.n) y2Var.f268013r).getValue()).a();
            y2 y2Var2 = this.f267752e;
            yc ycVar = this.f267753f;
            e2 e2Var = e2.f267720d;
            this.f267751d = 1;
            if (y2.N3(y2Var2, ycVar, 1, false, e2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "anchorReplayVisitorBattleAgain end", null);
                ((qp2.f) ((oh5.n) y2Var.f268013r).getValue()).b();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        h4 h4Var = ((d4) y2Var.business(d4.class)).Y;
        if (h4Var != null && (str = h4Var.f334434a) != null) {
            y2 y2Var3 = this.f267752e;
            f2 f2Var = new f2(this.f267754g);
            this.f267751d = 2;
            if (y2Var3.U3(3, str, false, f2Var, this) == aVar) {
                return aVar;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "anchorReplayVisitorBattleAgain end", null);
        ((qp2.f) ((oh5.n) y2Var.f268013r).getValue()).b();
        return oh5.f0.f319900a;
    }
}
