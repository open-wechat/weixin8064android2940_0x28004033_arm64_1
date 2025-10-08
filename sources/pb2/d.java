package pb2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class d implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f326355d;

    public d(o oVar) {
        this.f326355d = oVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ws1 ws1Var = (ws1) obj;
        o oVar = this.f326355d;
        m2.j(oVar.f326379m, "curLotteryInfo collect value " + ws1Var, null);
        if (ws1Var != null) {
            oVar.f326385s.a(ws1Var);
        }
        return f0.f319900a;
    }
}
