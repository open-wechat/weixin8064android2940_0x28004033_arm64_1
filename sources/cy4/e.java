package cy4;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class e extends androidx.customview.widget.k {

    /* renamed from: a */
    public final /* synthetic */ m f206858a;

    public e(m mVar) {
        this.f206858a = mVar;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f206858a.f206879i;
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        m mVar = this.f206858a;
        View view = mVar.f206885r;
        if (view == null) {
            kotlin.jvm.internal.o.o("mUIRootView");
            throw null;
        }
        if (!kotlin.jvm.internal.o.b(changedView, view) || mVar.f206887t || i17 < mVar.f206879i) {
            return;
        }
        mVar.f206887t = true;
        View view2 = mVar.f206885r;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mUIRootView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/half/ExpandableHalfScreenChattingUIC$InteractAuxLayout$ViewDragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/half/ExpandableHalfScreenChattingUIC$InteractAuxLayout$ViewDragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View decorView = mVar.f206876f.getActivity().getWindow().getDecorView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(decorView, arrayList2.toArray(), "com/tencent/mm/ui/chatting/half/ExpandableHalfScreenChattingUIC$InteractAuxLayout$ViewDragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        decorView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(decorView, "com/tencent/mm/ui/chatting/half/ExpandableHalfScreenChattingUIC$InteractAuxLayout$ViewDragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n nVar = mVar.f206883p;
        if (nVar != null) {
            ((q) nVar).f206894a.getActivity().finish();
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        int top = releasedChild.getTop();
        m mVar = this.f206858a;
        if (top <= mVar.f206880m) {
            mVar.f206884q.s(0, 0);
        } else {
            mVar.f206884q.s(0, mVar.f206879i);
        }
        mVar.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        this.f206858a.f206876f.getActivity().getWindow().getDecorView().setBackgroundColor(0);
        return true;
    }
}
