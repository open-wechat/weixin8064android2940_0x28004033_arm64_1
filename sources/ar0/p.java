package ar0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8774d;

    public p(MaterialImportPreviewFragment materialImportPreviewFragment) {
        this.f8774d = materialImportPreviewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8774d;
        if (materialImportPreviewFragment.f65567q.length() == 0) {
            m2.j("MaterialImportPreviewFragment", "onRemindClick return for " + materialImportPreviewFragment.f65567q, null);
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        materialImportPreviewFragment.getClass();
        i1 i1Var = new i1(materialImportPreviewFragment.requireContext(), 1, true);
        i1Var.q(is4.a.r(materialImportPreviewFragment.requireContext(), R.string.o7z), 17, 0);
        i1Var.f198461i = e.f8743d;
        i1Var.f198469q = new f(i1Var, materialImportPreviewFragment);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
