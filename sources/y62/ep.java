package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class ep extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430548d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep(er erVar, Continuation continuation) {
        super(2, continuation);
        this.f430548d = erVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ep(this.f430548d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ep epVar = (ep) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        epVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        er erVar = this.f430548d;
        synchronized (erVar.f430565u) {
            FinderJumpInfo finderJumpInfo = ((zd2.v0) erVar.business(zd2.v0.class)).W2;
            if (finderJumpInfo != null) {
                int size = erVar.f430569y.size() == 0 ? 0 : (erVar.f430564t % erVar.f430569y.size()) + 1;
                d72.c0 c0Var = erVar.K;
                if (c0Var != null) {
                    c0Var.c(0);
                }
                kotlinx.coroutines.q2 q2Var = erVar.B;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                erVar.f430569y.add(size, new qb2.h(finderJumpInfo));
                WxRecyclerAdapter wxRecyclerAdapter = erVar.f430559o;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                erVar.h4();
                String str = er.V;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "[checkInsertNotifyBanner] index = " + size, null);
                if (size == 0) {
                    ah0.v.T(erVar.f430567w ? 2000L : 5000L, new dp(erVar));
                }
                erVar.k4();
            }
            ((zd2.v0) erVar.business(zd2.v0.class)).W2 = null;
        }
        return oh5.f0.f319900a;
    }
}
