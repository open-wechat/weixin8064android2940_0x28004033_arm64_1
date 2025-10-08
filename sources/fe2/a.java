package fe2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.plugin.finder.live.plugin.pc0;
import com.tencent.mm.plugin.finder.live.plugin.uc0;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f228016e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(2, continuation);
        this.f228016e = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f228016e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        FinderAuthInfo finderAuthInfo;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228015d;
        b bVar = this.f228016e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uc0 uc0Var = bVar.f228027f;
            if (uc0Var != null) {
                this.f228015d = 1;
                b32.s1 s1VarB = uc0Var.X().f355576a != null ? b32.h.f11556a.b(uc0Var.X().f355576a) : null;
                if (x8.K0(s1VarB != null ? s1VarB.I0() : null)) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "update bg fail,contact is null!", null);
                    uc0Var.f108527x.setVisibility(8);
                    uc0Var.N.setVisibility(0);
                } else {
                    uc0Var.u1((s1VarB == null || (finderAuthInfo = s1VarB.field_authInfo) == null) ? null : finderAuthInfo.getAuthProfession(), uc0Var.X().f355577b, s1VarB != null ? s1VarB.field_authInfo : null);
                    uc0Var.w1(s1VarB != null ? s1VarB.I0() : "", uc0Var.X().f355576a, this);
                }
                if (f0Var == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        uc0 uc0Var2 = bVar.f228027f;
        if (uc0Var2 != null) {
            this.f228015d = 2;
            el0.D(uc0Var2, null, null, new pc0(uc0Var2, null), 3, null);
            if (f0Var == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
