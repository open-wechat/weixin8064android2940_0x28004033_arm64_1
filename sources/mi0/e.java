package mi0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.tencent.mm.live.core.core.trtc.widget.MultiLineRadioGroup;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: d */
    public ViewGroup.OnHierarchyChangeListener f305365d;

    /* renamed from: e */
    public final /* synthetic */ MultiLineRadioGroup f305366e;

    public e(MultiLineRadioGroup multiLineRadioGroup, a aVar) {
        this.f305366e = multiLineRadioGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        MultiLineRadioGroup multiLineRadioGroup = this.f305366e;
        if (view == multiLineRadioGroup && (view2 instanceof RadioButton)) {
            if (view2.getId() == -1) {
                view2.setId(view2.hashCode());
            }
            ((RadioButton) view2).setOnCheckedChangeListener(multiLineRadioGroup.f64570e);
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f305365d;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
        ie0.a.h(this, "com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V", this, array);
        if (view == this.f305366e && (view2 instanceof RadioButton)) {
            ((RadioButton) view2).setOnCheckedChangeListener(null);
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f305365d;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
        ie0.a.h(this, "com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$PassThroughHierarchyChangeListener", "android/view/ViewGroup$OnHierarchyChangeListener", "onChildViewRemoved", "(Landroid/view/View;Landroid/view/View;)V");
    }
}
