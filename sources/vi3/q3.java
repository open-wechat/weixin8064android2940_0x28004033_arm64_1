package vi3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y3 f382678d;

    public q3(y3 y3Var) {
        this.f382678d = y3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initSecondBar$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y3 y3Var = this.f382678d;
        if (y3Var.B != 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuCountDownPlugin", "select three count down", null);
            li3.a aVar = y3Var.f382777d;
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_1_INT", 3);
            li3.a.J3(aVar, 9, true, bundle, false, false, 24, null);
            y3Var.B = 3;
            y3.a(y3Var, y3Var.f382787q);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initSecondBar$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
