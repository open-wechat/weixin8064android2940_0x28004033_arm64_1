package bb3;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f14042d;

    public n0(c3 c3Var) {
        this.f14042d = c3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$flexTV$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c3 c3Var = this.f14042d;
        Integer num = (Integer) c3Var.B3().getValue();
        if (num == null || num.intValue() != 1) {
            c3Var.B3().postValue(1);
            xa3.g0 g0Var = xa3.g0.f421913a;
            xa3.g0.f421914b.D = 1L;
            MvCreateActionStruct mvCreateActionStructC = g0Var.c();
            mvCreateActionStructC.f56575k = 12L;
            mvCreateActionStructC.k();
            mvCreateActionStructC.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$flexTV$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
