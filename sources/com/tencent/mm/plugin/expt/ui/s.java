package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptHitDebugUI f94311d;

    public s(ExptHitDebugUI exptHitDebugUI) {
        this.f94311d = exptHitDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptHitDebugUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oy1.e.Hb().Jc(1);
        oy1.e.Hb().Mc(3);
        ExptHitDebugUI exptHitDebugUI = this.f94311d;
        co.a.makeText(exptHitDebugUI.getContext(), "start req expt", 0).show();
        int i16 = ExptHitDebugUI.r;
        exptHitDebugUI.M6(0);
        oy1.e eVarHb = oy1.e.Hb();
        eVarHb.getClass();
        r4.G().putInt("expt_debug_hit_exptid", 0);
        eVarHb.f323091i = 0;
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptHitDebugUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
