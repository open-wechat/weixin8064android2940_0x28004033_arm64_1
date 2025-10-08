package p62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f325052e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p6(this.f325052e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325051d;
        l8 l8Var = this.f325052e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325051d = 1;
            obj = l8.B3(l8Var, false, this);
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
            tw4.u7.h(l8Var.getContext(), l8Var.getActivity().getResources().getString(R.string.e09));
            l8Var.f324940u1 = true;
        }
        l8.l4(l8Var, false, null, 2, null);
        l8.L3(l8Var, false, 1, null);
        return oh5.f0.f319900a;
    }
}
