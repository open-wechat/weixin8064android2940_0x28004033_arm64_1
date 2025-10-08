package x32;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.WeWatermarkDet;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f419806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f419807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f419807e = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f419807e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419806d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("FinderPostWatermarkDetHelper", "[release] before cancel", null);
            q2 q2Var = this.f419807e.f419834c;
            if (q2Var != null) {
                this.f419806d = 1;
                if (u2.d(q2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j("FinderPostWatermarkDetHelper", "[release] after cancel", null);
        long j16 = n.f419845b;
        if (j16 != 0) {
            WeWatermarkDet.nRelease(j16);
            n.f419845b = 0L;
        }
        return f0.f319900a;
    }
}
