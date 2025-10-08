package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140614d;

    public r1(a2 a2Var) {
        this.f140614d = a2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/MMSightVideoEditor$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a2 a2Var = this.f140614d;
        if (!a2Var.f140485r && a2Var.f140470c <= a2Var.f140486s.f66757h) {
            a2Var.f140472e = -1;
            a2Var.f140471d = -1;
            a2Var.f140484q.b();
            a2Var.f140468a = a2Var.f140484q.f140462d;
            a2Var.f140469b = false;
        }
        if (a2Var.C) {
            a2Var.c();
            if (!a2Var.f140485r && a2Var.B && a2Var.f140483p != null) {
                x3.h(new q1(this));
            }
        } else if (a2Var.f140483p != null) {
            x3.h(new p1(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/MMSightVideoEditor$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
