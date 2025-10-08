package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class c7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163826d;

    public c7(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f163826d = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163826d;
        View viewFindViewById = textStatusDoWhatActivityV2.findViewById(R.id.d9q);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        WxRecyclerView wxRecyclerView = textStatusDoWhatActivityV2.f163598f;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(0);
        }
        View viewR6 = textStatusDoWhatActivityV2.R6();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewR6, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR6.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewR6, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewV6 = textStatusDoWhatActivityV2.V6();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewV6, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewV6.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewV6, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s44.d1 d1Var = textStatusDoWhatActivityV2.f163605o;
        if (d1Var != null) {
            d1Var.f218988o = 1;
        }
        if (textStatusDoWhatActivityV2.T6().x() || textStatusDoWhatActivityV2.T6().y()) {
            textStatusDoWhatActivityV2.S6().setVisibility(0);
        } else if (textStatusDoWhatActivityV2.T6().w() || textStatusDoWhatActivityV2.T6().C()) {
            textStatusDoWhatActivityV2.S6().setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showEducationLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
