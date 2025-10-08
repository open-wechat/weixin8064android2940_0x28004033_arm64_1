package vi3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e3 f382776d;

    public y2(e3 e3Var) {
        this.f382776d = e3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initBeautyBar$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e3 e3Var = this.f382776d;
        if (e3Var.f382530y != 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuBeautyPlugin", "select heavy beauty", null);
            li3.a aVar = e3Var.f382512d;
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_1_INT", 4);
            li3.a.J3(aVar, 6, true, bundle, false, false, 24, null);
            e3Var.f382530y = 4;
            e3.a(e3Var, e3Var.f382527v);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initBeautyBar$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
