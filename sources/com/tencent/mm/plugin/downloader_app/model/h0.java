package com.tencent.mm.plugin.downloader_app.model;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f91913d;

    public h0(k0 k0Var) {
        this.f91913d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/model/GameDownloadFloatBallHelper$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f91913d;
        k0.g2(k0Var);
        r1 r1Var = k0Var.f91923q;
        if (r1Var != null) {
            com.tencent.mm.ui.widget.dialog.g0 g0Var = r1Var.f198589c;
            if (g0Var != null) {
                g0Var.dismiss();
            }
            k0Var.f91923q = null;
            k0Var.f91925s.dead();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/model/GameDownloadFloatBallHelper$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
