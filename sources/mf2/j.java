package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.rn0;

/* loaded from: classes2.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f304793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f304794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMemberFanListUI f304795f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.tencent.mm.modelbase.f fVar, FinderMemberFanListUI finderMemberFanListUI, Continuation continuation) {
        super(2, continuation);
        this.f304794e = fVar;
        this.f304795f = finderMemberFanListUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f304794e, this.f304795f, continuation);
        jVar.f304793d = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.modelbase.f fVar = this.f304794e;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.modelbase.i iVar = fVar.f66525f;
            kotlin.jvm.internal.o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.member.cgi.FinderFetchMyMembershipSubscriberCgi");
            FinderMemberFanListUI finderMemberFanListUI = this.f304795f;
            if (!kotlin.jvm.internal.o.b(finderMemberFanListUI.f114474x, ((if2.d) iVar).f269760t)) {
                m2.j("Finder.FinderMemberFanListUI", "not my buf, ignore!", null);
                return f0Var;
            }
            finderMemberFanListUI.f114473w = ((rn0) fVar.f66523d).f409178e != 0;
            if (finderMemberFanListUI.f114474x == null) {
                finderMemberFanListUI.f114472v.clear();
                Pattern pattern = ah0.v.f3296a;
                ah0.v.I(e65.u.d(), new h(fVar, finderMemberFanListUI));
            }
            finderMemberFanListUI.f114474x = ((rn0) fVar.f66523d).f409179f;
            ah0.v.V(new i(finderMemberFanListUI, fVar));
        }
        return f0Var;
    }
}
