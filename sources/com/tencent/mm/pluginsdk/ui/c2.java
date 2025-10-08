package com.tencent.mm.pluginsdk.ui;

import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class c2 implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ f2 f179623d;

    public c2(f2 f2Var, MultiSelectContactView multiSelectContactView) {
        this.f179623d = f2Var;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactHolder$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 == 67 && keyEvent.getAction() == 0) {
            f2 f2Var = this.f179623d;
            if (f2Var.f180405e.getInputText().getSelectionStart() == 0 && f2Var.f180405e.getInputText().getSelectionEnd() == 0) {
                MultiSelectContactView multiSelectContactView = f2Var.f180405e;
                RecyclerView recyclerView = multiSelectContactView.f179492d;
                if (recyclerView.getChildCount() != 1) {
                    View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 2);
                    if (!multiSelectContactView.f179501p.contains((String) childAt.getTag()) && childAt.findViewById(R.id.jbx) != null) {
                        if (multiSelectContactView.f179504s) {
                            multiSelectContactView.g((String) childAt.getTag(), true, false);
                            multiSelectContactView.f179504s = false;
                        } else {
                            multiSelectContactView.f179504s = true;
                            int itemCount = recyclerView.getAdapter().getItemCount();
                            int i17 = multiSelectContactView.f179500o.booleanValue() ? itemCount - 2 : itemCount - 1;
                            RecyclerView recyclerView2 = multiSelectContactView.f179492d;
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList2.add(Integer.valueOf(i17));
                            Collections.reverse(arrayList2);
                            ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "scrollToLast", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            recyclerView2.b1(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(recyclerView2, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "scrollToLast", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            View viewFindViewById = childAt.findViewById(R.id.jbx);
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(0);
                            Collections.reverse(arrayList3);
                            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "tryDelLastContact", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView", "tryDelLastContact", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        multiSelectContactView.getInputText().requestFocus();
                    }
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactHolder$3", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
