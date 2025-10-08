package tw4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.base.MMRadioGroupView;
import com.tencent.mm.ui.base.MMRadioImageButton;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class s5 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMRadioGroupView f367790d;

    public s5(MMRadioGroupView mMRadioGroupView, p5 p5Var) {
        this.f367790d = mMRadioGroupView;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMRadioGroupView$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        MMRadioGroupView mMRadioGroupView = this.f367790d;
        if (view == mMRadioGroupView && (view2 instanceof MMRadioImageButton)) {
            if (view2.getId() == -1) {
                int iHashCode = view2.hashCode();
                if (iHashCode <= -1) {
                    iHashCode &= Integer.MAX_VALUE;
                }
                view2.setId(iHashCode);
            }
            ((MMRadioImageButton) view2).setOnOtherMMRadioButtonCheckedChangeListener(mMRadioGroupView.f185950f);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMRadioGroupView$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMRadioGroupView$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        if (view == this.f367790d && (view2 instanceof MMRadioImageButton)) {
            ((MMRadioImageButton) view2).setOnOtherMMRadioButtonCheckedChangeListener(null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMRadioGroupView$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V");
    }
}
