package j52;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.jp1;
import wq4.uz1;

/* loaded from: classes.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jp1 f277186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f277187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(jp1 jp1Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f277186e = jp1Var;
        this.f277187f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f277186e, this.f277187f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277185d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uz1 uz1Var = (uz1) this.f277186e.getCustom(44);
            long j16 = uz1Var != null ? uz1Var.getLong(12) : 0L;
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            this.f277185d = 1;
            obj = ((w6) f5Var).hh(j16, null, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderObject finderObject = (FinderObject) obj;
        if (finderObject != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "Attempting to jump to replay feed", null);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            s00.x0.vf((s00.x0) mVarC, this.f277187f, finderObject, false, null, 12, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLivePersonalCente", "Failed to obtain jumpReplayFinderObject", null);
        }
        return oh5.f0.f319900a;
    }
}
