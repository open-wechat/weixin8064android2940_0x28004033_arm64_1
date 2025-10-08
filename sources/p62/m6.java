package p62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class m6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324969e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324969e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m6(this.f324969e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324968d;
        l8 l8Var = this.f324969e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324968d = 1;
            obj = l8.B3(l8Var, true, this);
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
            tw4.u7.h(l8Var.getContext(), l8Var.getActivity().getResources().getString(R.string.e08));
            l8Var.f324940u1 = true;
            l8Var.a4(6, 2);
        } else {
            l8Var.a4(6, 3);
        }
        l8.l4(l8Var, false, null, 2, null);
        l8.L3(l8Var, false, 1, null);
        return oh5.f0.f319900a;
    }
}
