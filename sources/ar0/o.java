package ar0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8773d;

    public o(MaterialImportPreviewFragment materialImportPreviewFragment) {
        this.f8773d = materialImportPreviewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MaterialImportPreviewFragment.f65556s;
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8773d;
        materialImportPreviewFragment.getClass();
        ah0.v.V(new u(materialImportPreviewFragment));
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
