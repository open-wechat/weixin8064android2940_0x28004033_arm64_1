package n54;

import android.widget.EditText;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import vh5.l;
import zk5.p0;
import zk5.r0;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f309031d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f309032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f309033f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(EditText editText, Continuation continuation) {
        super(2, continuation);
        this.f309033f = editText;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f309033f, continuation);
        dVar.f309032e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((r0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309031d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r0 r0Var = (r0) this.f309032e;
            c cVar = new c(r0Var);
            EditText editText = this.f309033f;
            editText.addTextChangedListener(cVar);
            b bVar = new b(editText, cVar);
            this.f309031d = 1;
            if (p0.a(r0Var, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
