package bt0;

import com.tencent.mm.mj_template.test.TemplateTestUI;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public int f17752d;

    /* renamed from: e */
    public final /* synthetic */ xr0.h f17753e;

    /* renamed from: f */
    public final /* synthetic */ TemplateTestUI f17754f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(xr0.h hVar, TemplateTestUI templateTestUI, Continuation continuation) {
        super(2, continuation);
        this.f17753e = hVar;
        this.f17754f = templateTestUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f17753e, this.f17754f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f17752d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f17752d = 1;
            obj = this.f17753e.c(null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        b bVar = new b(this.f17754f, (xr0.g) obj, null);
        this.f17752d = 2;
        if (kotlinx.coroutines.l.g(f3Var, bVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
