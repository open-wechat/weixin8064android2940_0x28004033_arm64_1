package com.tencent.mm.view.manager;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f200312d;

    public i(d dVar) {
        this.f200312d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/manager/SmileyPanelManager$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i8 i8Var = this.f200312d.B;
        if (i8Var != null) {
            i8Var.c();
        }
        ie0.a.h(this, "com/tencent/mm/view/manager/SmileyPanelManager$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
