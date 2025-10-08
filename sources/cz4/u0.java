package cz4;

import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import wq4.ll2;
import wq4.um2;

/* loaded from: classes7.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207245d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f207246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207247f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f207248g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ArrayList arrayList, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f207247f = arrayList;
        this.f207248g = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u0 u0Var = new u0(this.f207247f, this.f207248g, continuation);
        u0Var.f207246e = obj;
        return u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rn0.q qVarU;
        pp2.i iVar;
        um2 um2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207245d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f207246e;
            ArrayList arrayList = new ArrayList();
            for (i8 i8Var : this.f207247f) {
                if (!kotlinx.coroutines.y0.h(x0Var)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFinderFeedUIC", "is no active", null);
                    return f0Var;
                }
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null && (iVar = (pp2.i) qVarU.x(pp2.i.class)) != null && (um2Var = iVar.f329481b) != null) {
                    ll2 ll2Var = new ll2();
                    ll2Var.set(0, Long.valueOf(i8Var.getMsgId()));
                    ll2Var.set(3, i8Var.V0());
                    ll2Var.set(1, Long.valueOf(i8Var.getCreateTime()));
                    ll2Var.set(2, um2Var);
                    arrayList.add(ll2Var);
                }
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            t0 t0Var = new t0(this.f207248g, arrayList, null);
            this.f207245d = 1;
            if (kotlinx.coroutines.l.g(f3Var, t0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
