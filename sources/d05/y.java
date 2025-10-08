package d05;

import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class y extends h1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f207383b;

    public y(Object obj) {
        this.f207383b = obj;
    }

    @Override // androidx.lifecycle.h1, androidx.lifecycle.f1
    public c1 a(Class modelClass) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        c1 c1Var = null;
        if ((o0.class.isAssignableFrom(modelClass) ? modelClass : null) != null) {
            Object obj = this.f207383b;
            try {
                Result.Companion companion = Result.INSTANCE;
                Object objNewInstance = modelClass.getConstructor(new Class[0]).newInstance(new Object[0]);
                c1 c1Var2 = (c1) objNewInstance;
                kotlin.jvm.internal.o.e(c1Var2, "null cannot be cast to non-null type com.tencent.mm.ui.component.UIComponentPlugin<P of com.tencent.mm.ui.component.UICProviderImpl.of.<no name provided>.create$lambda$4$lambda$2$lambda$1>");
                kotlin.jvm.internal.o.g(obj, "<set-?>");
                ((o0) c1Var2).f207363d = obj;
                objM311constructorimpl = Result.m311constructorimpl((c1) objNewInstance);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, thM314exceptionOrNullimpl);
            }
            ResultKt.throwOnFailure(objM311constructorimpl);
            c1Var = (c1) objM311constructorimpl;
        }
        if (c1Var != null) {
            return c1Var;
        }
        c1 c1VarA = super.a(modelClass);
        kotlin.jvm.internal.o.f(c1VarA, "create(...)");
        return c1VarA;
    }
}
