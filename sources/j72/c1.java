package j72;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f278128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hb4 f278129f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0 f278130g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(o1 o1Var, hb4 hb4Var, w0 w0Var, Continuation continuation) {
        super(2, continuation);
        this.f278128e = o1Var;
        this.f278129f = hb4Var;
        this.f278130g = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f278128e, this.f278129f, this.f278130g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278127d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f278127d = 1;
            obj = this.f278128e.c(this.f278129f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            w0 w0Var = this.f278130g;
            TextView textView = w0Var.f278387m;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = w0Var.f278386i;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
