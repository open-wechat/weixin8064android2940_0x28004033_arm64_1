package vi3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e3 f382743d;

    public v2(e3 e3Var) {
        this.f382743d = e3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initBeautyBar$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e3 e3Var = this.f382743d;
        if (e3Var.f382530y != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuBeautyPlugin", "select none beauty", null);
            li3.a.J3(e3Var.f382512d, 6, false, null, false, false, 28, null);
            e3Var.f382530y = 1;
            e3.a(e3Var, e3Var.f382524s);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initBeautyBar$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
