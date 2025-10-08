package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class z9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164487d;

    public z9(TextStatusEditActivity textStatusEditActivity) {
        this.f164487d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$showEducationLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusEditActivity textStatusEditActivity = this.f164487d;
        View viewFindViewById = textStatusEditActivity.findViewById(R.id.d9q);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$showEducationLayout$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$showEducationLayout$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = textStatusEditActivity.editLayout;
        if (view2 != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$showEducationLayout$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$showEducationLayout$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        textStatusEditActivity.n7();
        e64.h2 h2Var = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(textStatusEditActivity, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.R = 1;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$showEducationLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
