package ko1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class n5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f292320d;

    /* renamed from: e */
    public final /* synthetic */ CleanFilterDialog f292321e;

    /* renamed from: f */
    public final /* synthetic */ boolean f292322f;

    /* renamed from: g */
    public final /* synthetic */ long[] f292323g;

    /* renamed from: h */
    public final /* synthetic */ int f292324h;

    public n5(com.tencent.mm.ui.widget.dialog.v1 v1Var, CleanFilterDialog cleanFilterDialog, boolean z16, long[] jArr, int i16) {
        this.f292320d = v1Var;
        this.f292321e = cleanFilterDialog;
        this.f292322f = z16;
        this.f292323g = jArr;
        this.f292324h = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$showTimePickerDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f292320d.o();
        boolean z16 = this.f292322f;
        long[] jArr = this.f292323g;
        CleanFilterDialog cleanFilterDialog = this.f292321e;
        cleanFilterDialog.f90371n = (z16 && Arrays.equals(jArr, cleanFilterDialog.f90373p)) ? false : true;
        cleanFilterDialog.f90372o[cleanFilterDialog.f90374q] = cleanFilterDialog.f90375r;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 2);
        kotlin.jvm.internal.o.f(jArrCopyOf, "copyOf(...)");
        cleanFilterDialog.f90373p = jArrCopyOf;
        RecyclerView recyclerView = cleanFilterDialog.f90369i;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("filterList");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        a5 a5Var = adapter instanceof a5 ? (a5) adapter : null;
        if (a5Var != null) {
            a5Var.v(this.f292324h);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$showTimePickerDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
