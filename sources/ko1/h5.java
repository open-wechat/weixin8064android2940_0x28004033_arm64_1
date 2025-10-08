package ko1;

import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292035d;

    public h5(CleanFilterDialog cleanFilterDialog) {
        this.f292035d = cleanFilterDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f292035d.f90366f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("background");
            throw null;
        }
        view2.callOnClick();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
