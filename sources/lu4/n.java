package lu4;

import a1.f1;
import a2.e0;
import a2.x0;
import androidx.lifecycle.j0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f300790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f300791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, f1 f1Var) {
        super(1);
        this.f300790d = sVar;
        this.f300791e = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e0 graphicsLayer = (e0) obj;
        kotlin.jvm.internal.o.g(graphicsLayer, "$this$graphicsLayer");
        s sVar = this.f300790d;
        sVar.getClass();
        f1 lazyListState = this.f300791e;
        kotlin.jvm.internal.o.g(lazyListState, "lazyListState");
        int iD = lazyListState.d();
        j0 j0Var = sVar.f300803c;
        if (iD == 0) {
            int iE = lazyListState.e() - sVar.f300801a;
            if (iE >= 0) {
                float f16 = iE / sVar.f300802b;
                if (f16 > 1.0d) {
                    j0Var.setValue(Float.valueOf(1.0f));
                } else {
                    j0Var.setValue(Float.valueOf(f16));
                }
            } else {
                j0Var.setValue(Float.valueOf(0.0f));
            }
        }
        Float f17 = (Float) j0Var.getValue();
        kotlin.jvm.internal.o.d(f17);
        ((x0) graphicsLayer).f755f = f17.floatValue();
        return f0.f319900a;
    }
}
