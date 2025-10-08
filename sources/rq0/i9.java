package rq0;

import com.tencent.maas.model.time.MJTime;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kq0.d f348035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k9 f348036f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f348037g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(kq0.d dVar, k9 k9Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348035e = dVar;
        this.f348036f = k9Var;
        this.f348037g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i9(this.f348035e, this.f348036f, this.f348037g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348034d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k9 k9Var = this.f348036f;
            kq0.d dVar = this.f348035e;
            if (dVar != null) {
                k9Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("HandleBoxUIC", "onPanelClosed: level " + dVar, null);
                if (e9.f347907a[dVar.ordinal()] == 1) {
                    k9Var.C3().R3(false);
                }
            }
            pq0.a0 a0Var = k9Var.L3().f348262w;
            if (a0Var != null && (list = a0Var.f329777g.f329858f) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k9Var.U3(((pq0.r) it.next()).f329847a);
                }
                y8 y8VarG3 = k9Var.G3();
                kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                MJTime mJTime = this.f348037g;
                this.f348034d = 1;
                if (y8.T3(y8VarG3, null, mJTime, false, this, 5, null) == aVar) {
                    return aVar;
                }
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
