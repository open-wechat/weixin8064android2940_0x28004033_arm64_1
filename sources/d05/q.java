package d05;

import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public class q implements m1 {

    /* renamed from: d */
    public final x0 f207364d = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));

    /* renamed from: e */
    public final x0 f207365e = y0.a(((b3) r3.a(null, 1, null)).plus(kotlinx.coroutines.internal.b0.f293133a));

    /* renamed from: f */
    public final v0 f207366f = new v0(true);

    public final e05.a a(String str) throws IllegalAccessException, InstantiationException {
        String str2 = "com.tencent.mm.ui.component.UicApiExporterFor" + str;
        m2.j("SupportUIC", "[attachUicApiRegister] name=" + str2, null);
        Object objNewInstance = Class.forName(str2).newInstance();
        kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.ui.component.annotation.UicApiRegister");
        return (e05.a) objNewInstance;
    }

    public void b(String javaClassName) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(javaClassName, "javaClassName");
        try {
            Result.Companion companion = Result.INSTANCE;
            a(javaClassName).a();
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("SupportUIC", thM314exceptionOrNullimpl, "", new Object[0]);
        }
    }

    public void c() {
        this.f207366f.a();
        y0.d(this.f207364d, this + " onCleared.", null, 2, null);
        y0.d(this.f207365e, this + " onCleared.", null, 2, null);
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f207366f;
    }
}
