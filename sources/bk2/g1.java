package bk2;

import android.widget.TextView;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f16699d;

    /* renamed from: e */
    public final /* synthetic */ n1 f16700e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f16701f;

    /* renamed from: g */
    public final /* synthetic */ TextView f16702g;

    /* renamed from: h */
    public final /* synthetic */ String f16703h;

    /* renamed from: i */
    public final /* synthetic */ List f16704i;

    /* renamed from: m */
    public final /* synthetic */ int f16705m;

    /* renamed from: n */
    public final /* synthetic */ long f16706n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(n1 n1Var, kotlin.jvm.internal.f0 f0Var, TextView textView, String str, List list, int i16, long j16, Continuation continuation) {
        super(2, continuation);
        this.f16700e = n1Var;
        this.f16701f = f0Var;
        this.f16702g = textView;
        this.f16703h = str;
        this.f16704i = list;
        this.f16705m = i16;
        this.f16706n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f16700e, this.f16701f, this.f16702g, this.f16703h, this.f16704i, this.f16705m, this.f16706n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f16699d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f16700e.f16756y = true;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        while (this.f16700e.f16756y) {
            kotlin.jvm.internal.f0 f0Var = this.f16701f;
            int i17 = f0Var.f292775d + 1;
            f0Var.f292775d = i17;
            if (i17 > Integer.MAX_VALUE) {
                f0Var.f292775d = 0;
            }
            this.f16702g.setText(this.f16703h + ((String) this.f16704i.get(f0Var.f292775d % this.f16705m)));
            this.f16699d = 1;
            if (kotlinx.coroutines.j1.b(this.f16706n, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
