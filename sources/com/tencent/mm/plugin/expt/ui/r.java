package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptHitDebugUI f94310d;

    public r(ExptHitDebugUI exptHitDebugUI) {
        this.f94310d = exptHitDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptHitDebugUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExptHitDebugUI exptHitDebugUI = this.f94310d;
        exptHitDebugUI.L6(x8.O(exptHitDebugUI.e.getText().toString().trim(), 0));
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptHitDebugUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
