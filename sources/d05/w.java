package d05;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class w extends h1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f207381b;

    public w(Fragment fragment) {
        this.f207381b = fragment;
    }

    @Override // androidx.lifecycle.h1, androidx.lifecycle.f1
    public c1 a(Class modelClass) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        c1 c1Var = null;
        if ((o.class.isAssignableFrom(modelClass) ? modelClass : null) != null) {
            Fragment fragment = this.f207381b;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl((c1) modelClass.getConstructor(Fragment.class).newInstance(fragment));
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
