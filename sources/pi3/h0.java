package pi3;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f327591e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ArrayList arrayList, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f327590d = arrayList;
        this.f327591e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f327590d, this.f327591e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        for (qe0.j jVar : this.f327590d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoCropPlugin", "collect event >> " + jVar.f335891a, null);
            if (jVar.f335891a == 3) {
                this.f327591e.z(jVar.f335892b.getBoolean("BUNDLE_KEY_BOOLEAN_1", false));
            }
        }
        return oh5.f0.f319900a;
    }
}
