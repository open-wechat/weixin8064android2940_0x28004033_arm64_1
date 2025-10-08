package pc2;

import android.widget.TextView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class g extends l implements p {

    /* renamed from: d */
    public int f326526d;

    /* renamed from: e */
    public final /* synthetic */ j f326527e;

    /* renamed from: f */
    public final /* synthetic */ TextView f326528f;

    /* renamed from: g */
    public final /* synthetic */ TextView f326529g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, TextView textView, TextView textView2, Continuation continuation) {
        super(2, continuation);
        this.f326527e = jVar;
        this.f326528f = textView;
        this.f326529g = textView2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f326527e, this.f326528f, this.f326529g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326526d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f326526d = 1;
            if (j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TextView textView = this.f326528f;
        j jVar = this.f326527e;
        jVar.n(textView, true);
        jVar.n(this.f326529g, true);
        return f0.f319900a;
    }
}
