package j52;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.n72;

/* loaded from: classes.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277137d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f277138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f277139f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f277140g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(v1 v1Var, TextView textView, Continuation continuation) {
        super(2, continuation);
        this.f277139f = v1Var;
        this.f277140g = textView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o1 o1Var = new o1(this.f277139f, this.f277140g, continuation);
        o1Var.f277138e = obj;
        return o1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277137d;
        v1 v1Var = this.f277139f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f277138e;
            this.f277138e = x0Var3;
            this.f277137d = 1;
            Object objC3 = v1.C3(v1Var, this);
            if (objC3 == aVar) {
                return aVar;
            }
            x0Var = x0Var3;
            obj = objC3;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlinx.coroutines.x0 x0Var4 = (kotlinx.coroutines.x0) this.f277138e;
                ResultKt.throwOnFailure(obj);
                x0Var2 = x0Var4;
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a, null, new n1((oh5.l) obj, this.f277140g, v1Var, null), 2, null);
                return oh5.f0.f319900a;
            }
            x0Var = (kotlinx.coroutines.x0) this.f277138e;
            ResultKt.throwOnFailure(obj);
        }
        n72 n72Var = (n72) obj;
        if (n72Var != null) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            AppCompatActivity activity = v1Var.getActivity();
            com.tencent.mm.protobuf.g byteString = n72Var.getByteString(2);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                bArrG = new byte[0];
            }
            String str = v1Var.G;
            this.f277138e = x0Var;
            this.f277137d = 2;
            obj = ((w6) f5Var).mf(activity, bArrG, str, this);
            if (obj == aVar) {
                return aVar;
            }
            x0Var2 = x0Var;
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a, null, new n1((oh5.l) obj, this.f277140g, v1Var, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
