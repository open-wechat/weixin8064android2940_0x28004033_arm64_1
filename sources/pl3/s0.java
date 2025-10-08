package pl3;

import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f328303d;

    /* renamed from: e */
    public final /* synthetic */ v0 f328304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f328304e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s0 s0Var = new s0(this.f328304e, continuation);
        s0Var.f328303d = obj;
        return s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0e0a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r53) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 3818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl3.s0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
