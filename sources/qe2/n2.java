package qe2;

import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.aj1;
import wq4.tr1;
import wq4.zh1;

/* loaded from: classes3.dex */
public final class n2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f336222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f336223b;

    public n2(z2 z2Var, Continuation continuation) {
        this.f336222a = z2Var;
        this.f336223b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Continuation continuation = this.f336223b;
        if (i16 == 0 && fVar.f66521b == 0) {
            z2 z2Var = this.f336222a;
            z2Var.getClass();
            ah0.v.V(new m2(z2Var));
            tr1 tr1Var = (tr1) ((zh1) fVar.f66523d).getCustom(1);
            if (tr1Var != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(tr1Var);
                z2Var.P3(linkedList, false);
                z2Var.f336342p.postValue(Boolean.TRUE);
            }
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, null)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, (aj1) ((zh1) fVar.f66523d).getCustom(2))));
        }
        return oh5.f0.f319900a;
    }
}
