package wd2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f390833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t5 f390834e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f390834e = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d5(this.f390834e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        FinderAuthInfo finderAuthInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390833d;
        t5 t5Var = this.f390834e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f390833d = 1;
            b32.s1 s1VarB = t5Var.X().f355576a != null ? b32.h.f11556a.b(t5Var.X().f355576a) : null;
            if (x8.K0(s1VarB != null ? s1VarB.I0() : null)) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "update bg fail,contact is null!", null);
                t5Var.f391102p.setVisibility(8);
                t5Var.D.setVisibility(0);
            } else {
                t5Var.h((s1VarB == null || (finderAuthInfo = s1VarB.field_authInfo) == null) ? null : finderAuthInfo.getAuthProfession(), t5Var.X().f355577b, s1VarB != null ? s1VarB.field_authInfo : null);
                t5Var.k(s1VarB != null ? s1VarB.I0() : "", t5Var.X().f355576a, this);
            }
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f390833d = 2;
        t5Var.getClass();
        el0.D(t5Var, null, null, new o5(t5Var, null), 3, null);
        return f0Var == aVar ? aVar : f0Var;
    }
}
