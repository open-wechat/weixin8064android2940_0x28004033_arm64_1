package q52;

import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333196d;

    public c0(u0 u0Var) {
        this.f333196d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o9.i iVar;
        View decorView;
        CheckBox checkBox;
        View decorView2;
        Button button;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initAnnounceView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f333196d;
        com.tencent.mm.plugin.finder.view.m mVar = u0Var.f333290i;
        if (kotlin.jvm.internal.o.b(mVar != null ? mVar.f124593b : null, u0.f333280t)) {
            u0Var.f333295n = true;
        } else {
            u0Var.f333296o = true;
        }
        u0Var.f333300s = true;
        if (u0Var.f333295n && u0Var.f333296o && (iVar = u0Var.f333288g) != null && iVar.isShowing()) {
            Window window = iVar.getWindow();
            if (window != null && (decorView2 = window.getDecorView()) != null && (button = (Button) decorView2.findViewById(R.id.l1c)) != null && button.getVisibility() == 0) {
                button.setEnabled(true);
            }
            Window window2 = iVar.getWindow();
            if (window2 != null && (decorView = window2.getDecorView()) != null && (checkBox = (CheckBox) decorView.findViewById(R.id.l14)) != null && checkBox.getVisibility() == 0) {
                checkBox.setChecked(true);
            }
        }
        com.tencent.mm.plugin.finder.view.m mVar2 = u0Var.f333290i;
        if (mVar2 != null) {
            ep2.g gVar = mVar2.f124592a;
            gVar.isShowing();
            if (gVar.isShowing()) {
                gVar.d();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initAnnounceView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
