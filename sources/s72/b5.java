package s72;

import android.view.View;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.o36;

/* loaded from: classes2.dex */
public final class b5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f352827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f352828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f352829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f352830g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(c5 c5Var, View view, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f352828e = c5Var;
        this.f352829f = view;
        this.f352830g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b5(this.f352828e, this.f352829f, this.f352830g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352827d;
        c5 c5Var = this.f352828e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o36 o36Var = c5Var.f352857m;
            boolean z16 = false;
            if (o36Var != null && !o36Var.getBoolean(1)) {
                z16 = true;
            }
            if (z16) {
                if (this.f352829f.getVisibility() != 0 || this.f352830g) {
                    this.f352827d = 1;
                    if (kotlinx.coroutines.j1.b(200L, this) == aVar) {
                        return aVar;
                    }
                } else {
                    ViewGroup viewGroup = c5Var.f352855h;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Integer num = c5Var.f352859o;
        if (num != null) {
            int iIntValue = num.intValue();
            ViewGroup viewGroup2 = c5Var.f352855h;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(iIntValue);
            }
        }
        return oh5.f0.f319900a;
    }
}
