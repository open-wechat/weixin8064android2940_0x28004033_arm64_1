package qq2;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f339042d;

    /* renamed from: e */
    public final /* synthetic */ Context f339043e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f339044f;

    /* renamed from: g */
    public final /* synthetic */ h0 f339045g;

    /* renamed from: h */
    public final /* synthetic */ androidx.lifecycle.o f339046h;

    /* renamed from: i */
    public final /* synthetic */ String f339047i;

    /* renamed from: m */
    public final /* synthetic */ di5.a f339048m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, ViewGroup viewGroup, h0 h0Var, androidx.lifecycle.o oVar, String str, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f339043e = context;
        this.f339044f = viewGroup;
        this.f339045g = h0Var;
        this.f339046h = oVar;
        this.f339047i = str;
        this.f339048m = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f339043e, this.f339044f, this.f339045g, this.f339046h, this.f339047i, this.f339048m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339042d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p00.a aVar2 = new p00.a(this.f339043e, this.f339044f);
            h0 h0Var = this.f339045g;
            androidx.lifecycle.o oVar = this.f339046h;
            String str = this.f339047i;
            di5.a aVar3 = this.f339048m;
            this.f339042d = 1;
            if (h0.Fa(h0Var, aVar2, oVar, str, aVar3, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
