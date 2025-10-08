package y62;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class k6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f431090d;

    public k6(j7 j7Var) {
        this.f431090d = j7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j7 j7Var = this.f431090d;
        View view2 = j7Var.K;
        if ((view2 == null || view2.isShown()) ? false : true) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        j7Var.X3(3);
        if (md2.k4.f304092a.C1(j7Var.getStore().getLiveRoomData())) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(j7Var.B3(), 1, true);
            i1Var.q(j7Var.B3().getResources().getString(R.string.dhy), 1, 0);
            i1Var.f198461i = new j6(i1Var, j7Var);
            i1Var.f198469q = (tw4.t4) ((oh5.n) j7Var.f430983t1).getValue();
            i1Var.u();
        } else {
            j7Var.a4(y5.f432236m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
