package vi3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y3 f382669d;

    public p3(y3 y3Var) {
        this.f382669d = y3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initSecondBar$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y3 y3Var = this.f382669d;
        if (y3Var.B != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuCountDownPlugin", "select none count down", null);
            li3.a.J3(y3Var.f382777d, 9, false, null, false, false, 28, null);
            y3Var.B = 0;
            y3.a(y3Var, y3Var.f382786p);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initSecondBar$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
