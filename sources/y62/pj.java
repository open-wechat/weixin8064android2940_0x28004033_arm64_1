package y62;

import kotlin.coroutines.Continuation;
import wq4.jb1;

/* loaded from: classes.dex */
public final class pj implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wj f431485d;

    public pj(wj wjVar) {
        this.f431485d = wjVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        jb1 jb1Var = (jb1) obj;
        boolean z16 = false;
        if (jb1Var != null && jb1Var.getInteger(0) == 2) {
            z16 = true;
        }
        if (z16) {
            wj wjVar = this.f431485d;
            wjVar.f432075o = true;
            wjVar.P3(1);
        }
        return oh5.f0.f319900a;
    }
}
