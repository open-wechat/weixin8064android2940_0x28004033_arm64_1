package j15;

import android.view.View;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHalfScreenDialogFragment f276091d;

    public m(MMHalfScreenDialogFragment mMHalfScreenDialogFragment) {
        this.f276091d = mMHalfScreenDialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r45.a aVarX = this.f276091d.X();
        VASCommonFragment vASCommonFragmentB = aVarX.b();
        VASActivity vASActivity = vASCommonFragmentB != null ? vASCommonFragmentB.f197740p : null;
        if (vASActivity != null && !vASActivity.onClickDialogSpaceOnHalfScreenMode()) {
            aVarX.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
