package j43;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f276792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f276793e;

    public y(k0 k0Var, j0 j0Var) {
        this.f276793e = k0Var;
        this.f276792d = j0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        j0 j0Var = this.f276792d;
        j0Var.f276696c.setBackgroundColor(view.getResources().getColor(R.color.BW_0_Alpha_0_1));
        k0 k0Var = this.f276793e;
        k0Var.getClass();
        if (j0Var.f276703j == null) {
            j0Var.f276703j = new o55.r(k0Var.f276712t, j0Var.f276696c);
        }
        o55.r rVar = j0Var.f276703j;
        rVar.C = true;
        rVar.f316751y = new v(k0Var);
        rVar.f316750x = new w(k0Var, j0Var);
        rVar.L = new x(k0Var, j0Var);
        int[] iArr = new int[2];
        j0Var.f276696c.getLocationInWindow(iArr);
        int i16 = iArr[0];
        j0Var.f276703j.n((i16 + j0Var.f276696c.getWidth()) / 2, iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
