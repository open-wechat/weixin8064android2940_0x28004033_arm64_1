package dz0;

import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.c31;

/* loaded from: classes2.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f217204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(Continuation continuation) {
        super(3);
        this.f217204d = continuation;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        kotlin.jvm.internal.o.g((c31) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g((LinkedList) obj2, "<anonymous parameter 1>");
        Result.Companion companion = Result.INSTANCE;
        oh5.f0 f0Var = oh5.f0.f319900a;
        this.f217204d.resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
