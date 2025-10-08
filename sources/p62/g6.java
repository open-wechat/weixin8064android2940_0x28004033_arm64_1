package p62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class g6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324768e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g6(this.f324768e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324767d;
        l8 l8Var = this.f324768e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324767d = 1;
            obj = l8Var.F3(1, this);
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
            rv1 rv1Var = l8Var.f324936s1.f325028b;
            if (rv1Var != null) {
                rv1Var.set(15, Boolean.TRUE);
            }
            tw4.u7.h(l8Var.getContext(), l8Var.getActivity().getResources().getString(R.string.f47616e21));
            l8Var.f324940u1 = true;
        }
        l8.l4(l8Var, false, null, 2, null);
        return oh5.f0.f319900a;
    }
}
