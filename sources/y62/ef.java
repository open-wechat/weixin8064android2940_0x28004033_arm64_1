package y62;

import kotlin.coroutines.Continuation;
import wq4.ny2;

/* loaded from: classes3.dex */
public final class ef implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f430535d;

    public ef(jf jfVar) {
        this.f430535d = jfVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ny2 ny2Var = (ny2) obj;
        if (ny2Var != null) {
            jf jfVar = this.f430535d;
            jfVar.Q3(jfVar.P3(ny2Var));
        }
        return oh5.f0.f319900a;
    }
}
