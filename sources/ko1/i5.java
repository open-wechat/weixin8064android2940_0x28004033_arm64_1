package ko1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292064d;

    public i5(CleanFilterDialog cleanFilterDialog) {
        this.f292064d = cleanFilterDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanFilterDialog cleanFilterDialog = this.f292064d;
        RecyclerView recyclerView = cleanFilterDialog.f90369i;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("filterList");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        a5 a5Var = adapter instanceof a5 ? (a5) adapter : null;
        if (a5Var != null && cleanFilterDialog.f90372o.length > 1) {
            int i16 = 0;
            for (Object obj : a5Var.f291832d) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                b5 b5Var = (b5) obj;
                if (b5Var.f291852c > 0 && b5Var.f291853d == 0) {
                    a5Var.v(i16);
                }
                i16 = i17;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
