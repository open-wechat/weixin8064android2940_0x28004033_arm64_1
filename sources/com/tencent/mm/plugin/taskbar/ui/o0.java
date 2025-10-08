package com.tencent.mm.plugin.taskbar.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarContainer f162749d;

    public o0(TaskBarContainer taskBarContainer) {
        this.f162749d = taskBarContainer;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarContainer$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskBarContainer taskBarContainer = this.f162749d;
        z zVar = taskBarContainer.f162596d;
        if (zVar != null) {
            if (zVar.g() && zVar.N) {
                taskBarContainer.f162596d.a(14);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
