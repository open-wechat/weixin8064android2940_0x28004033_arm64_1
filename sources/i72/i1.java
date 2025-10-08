package i72;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;
import wq4.hg1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f267777f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267778g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m82.h hVar, Continuation continuation, u1 u1Var, di5.l lVar, qb2.m mVar) {
        super(2, continuation);
        this.f267775d = hVar;
        this.f267776e = u1Var;
        this.f267777f = lVar;
        this.f267778g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f267775d, continuation, this.f267776e, this.f267777f, this.f267778g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i1 i1Var = (i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = true;
        String string = ((hg1) ((m82.i) this.f267775d).f303345b).getString(1);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorApplyVisitorBattle success battleId: " + string, null);
        h4 h4Var = ((d4) this.f267776e.business(d4.class)).Y;
        if (h4Var != null) {
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                h4Var.f334434a = string;
            }
            qb2.m mVar = this.f267778g;
            h4Var.f334440g = mVar.f334611a;
            h4Var.f334441h = mVar.f334612b;
            h4Var.f334442i = mVar.f334613c;
            List list = mVar.f334616f;
            kotlin.jvm.internal.o.g(list, "<set-?>");
            h4Var.f334443j = list;
            h4Var.f334446m = mVar.f334615e;
            h4Var.f334447n = mVar.f334614d;
        }
        di5.l lVar = this.f267777f;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
