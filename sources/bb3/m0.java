package bb3;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f14039d;

    public m0(c3 c3Var) {
        this.f14039d = c3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$fixTV$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c3 c3Var = this.f14039d;
        Integer num = (Integer) c3Var.B3().getValue();
        if (num == null || num.intValue() != 0) {
            c3Var.B3().postValue(0);
            xa3.g0 g0Var = xa3.g0.f421913a;
            xa3.g0.f421914b.D = 2L;
            MvCreateActionStruct mvCreateActionStructC = g0Var.c();
            mvCreateActionStructC.f56575k = 12L;
            mvCreateActionStructC.k();
            mvCreateActionStructC.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$fixTV$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
