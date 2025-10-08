package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140619d;

    public s1(a2 a2Var) {
        this.f140619d = a2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/MMSightVideoEditor$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a2 a2Var = this.f140619d;
        if (a2Var.C) {
            a2Var.c();
            if (a2Var.f140471d >= 0 && a2Var.f140472e > 0) {
                a2Var.f140485r = true;
            }
        } else {
            x3.h(new m1(a2Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/MMSightVideoEditor$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
