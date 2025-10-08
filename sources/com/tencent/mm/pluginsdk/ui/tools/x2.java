package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f181504d = new x2();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
