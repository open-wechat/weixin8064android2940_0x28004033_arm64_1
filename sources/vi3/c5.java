package vi3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f382490d;

    public c5(i5 i5Var) {
        this.f382490d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initRatioBar$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i5 i5Var = this.f382490d;
        if (i5Var.f382586w != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuRatioPlugin", "select middle RATIO_4_3", null);
            li3.a aVar = i5Var.f382570d;
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_1_INT", 2);
            bundle.putInt("PARAM_2_INT", i5Var.f382586w);
            li3.a.J3(aVar, 7, false, bundle, false, false, 24, null);
            i5Var.f382586w = 2;
            i5.a(i5Var, i5Var.f382582s);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initRatioBar$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
