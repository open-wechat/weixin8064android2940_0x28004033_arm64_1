package ko2;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f292681d;

    public o0(u0 u0Var) {
        this.f292681d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/PayConcertLiveSecondCheckWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v1 v1Var = this.f292681d.f292705e;
        if (v1Var != null) {
            v1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/PayConcertLiveSecondCheckWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
