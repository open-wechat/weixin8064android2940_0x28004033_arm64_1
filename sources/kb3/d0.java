package kb3;

import com.tencent.mm.plugin.mv.ui.widget.RangeSliderView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288186d;

    /* renamed from: e */
    public final /* synthetic */ RangeSliderView f288187e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f288188f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(RangeSliderView rangeSliderView, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f288187e = rangeSliderView;
        this.f288188f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f288187e, this.f288188f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int iB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288186d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            RangeSliderView rangeSliderView = this.f288187e;
            float f16 = rangeSliderView.G;
            Object upper = rangeSliderView.A.getUpper();
            kotlin.jvm.internal.o.f(upper, "getUpper(...)");
            if (f16 > ((Number) upper).floatValue()) {
                float f17 = rangeSliderView.G;
                Object upper2 = rangeSliderView.A.getUpper();
                kotlin.jvm.internal.o.f(upper2, "getUpper(...)");
                iB = fi5.d.b(f17 - ((Number) upper2).floatValue());
            } else {
                float f18 = rangeSliderView.G;
                Object lower = rangeSliderView.A.getLower();
                kotlin.jvm.internal.o.f(lower, "getLower(...)");
                iB = fi5.d.b(f18 - ((Number) lower).floatValue());
            }
            kotlin.jvm.internal.f0 f0Var = this.f288188f;
            rangeSliderView.b(f0Var.f292775d + iB, true);
            f0Var.f292775d += iB;
            this.f288186d = 1;
        } while (j1.b(100L, this) != aVar);
        return aVar;
    }
}
