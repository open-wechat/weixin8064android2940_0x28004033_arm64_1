package pb2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.xs1;

/* loaded from: classes3.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f326358d;

    public f(o oVar) {
        this.f326358d = oVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        xs1 xs1Var = (xs1) obj;
        o oVar = this.f326358d;
        m2.j(oVar.f326379m, "lotteryMetaInfo collect value " + xs1Var, null);
        oVar.U3(xs1Var);
        return f0.f319900a;
    }
}
