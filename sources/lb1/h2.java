package lb1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f297143d;

    public h2(i2 i2Var) {
        this.f297143d = i2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h0 h0Var = this.f297143d.f297148b;
        if (h0Var != null) {
            b2 b2Var = (b2) h0Var;
            l2 l2Var = l2.f297218a;
            String str = b2Var.f297094b;
            j2 j2VarA = l2Var.a(str);
            if (j2VarA != null) {
                j2 j2VarA2 = l2Var.a(str);
                Long lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297188t) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA.f297188t = lValueOf.longValue() + 1;
            }
            l1.f297216a.a().g5(b2Var.f297093a, str, z1.f297331d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
