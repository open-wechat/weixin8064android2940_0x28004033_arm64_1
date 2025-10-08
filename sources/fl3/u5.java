package fl3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.LongSparseArray;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v5 f231494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(v5 v5Var, Continuation continuation) {
        super(2, continuation);
        this.f231494d = v5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u5(this.f231494d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        u5 u5Var = (u5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        LongSparseArray longSparseArray = fv4.k.f233882c;
        kotlin.jvm.internal.o.f(longSparseArray, "getSVGResArray(...)");
        int size = longSparseArray.size();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            longSparseArray.keyAt(i17);
            Drawable.ConstantState constantState = (Drawable.ConstantState) longSparseArray.valueAt(i17);
            if (constantState instanceof fv4.i) {
                i16++;
                int i18 = ((fv4.i) constantState).f233875a;
                String resourceName = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getResourceName(i18);
                kotlin.jvm.internal.o.f(resourceName, "getResourceName(...)");
                String strSubstring = resourceName.substring(19);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                arrayList.add(new x5(String.valueOf(i16), i16, i18, strSubstring));
            }
        }
        ph5.g0.t(arrayList, t5.f231486d);
        ft4.f fVarD3 = this.f231494d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new w5(arrayList));
        }
        return oh5.f0.f319900a;
    }
}
