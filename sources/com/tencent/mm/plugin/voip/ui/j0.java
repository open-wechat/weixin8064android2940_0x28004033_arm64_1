package com.tencent.mm.plugin.voip.ui;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipQoSUI f166923d;

    public j0(RepairerVoipQoSUI repairerVoipQoSUI) {
        this.f166923d = repairerVoipQoSUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/ui/RepairerVoipQoSUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((h2) ((oh5.n) this.f166923d.f).getValue()).show();
        ie0.a.h(this, "com/tencent/mm/plugin/voip/ui/RepairerVoipQoSUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
