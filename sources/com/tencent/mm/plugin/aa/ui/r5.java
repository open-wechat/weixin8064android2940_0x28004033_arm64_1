package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class r5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68575d;

    public r5(LaunchAAUI launchAAUI) {
        this.f68575d = launchAAUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f68575d.f68330q.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/LaunchAAUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
