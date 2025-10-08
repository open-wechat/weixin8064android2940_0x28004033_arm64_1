package p62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class j6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324863e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324863e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j6(this.f324863e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324862d;
        l8 l8Var = this.f324863e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324862d = 1;
            obj = l8Var.F3(2, this);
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
                rv1Var.set(15, Boolean.FALSE);
            }
            tw4.u7.h(l8Var.getContext(), l8Var.getActivity().getResources().getString(R.string.e0z));
            l8Var.f324940u1 = true;
        }
        l8.l4(l8Var, false, null, 2, null);
        return oh5.f0.f319900a;
    }
}
