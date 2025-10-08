package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeIntro f163147d;

    public k3(SettingsTeenModeIntro settingsTeenModeIntro) {
        this.f163147d = settingsTeenModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeIntro$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.plugin.teenmode.ui.k3$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                k3 k3Var = this.f163148d;
                k3Var.getClass();
                if (((Boolean) obj).booleanValue()) {
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    l3 l3Var = new l3(k3Var);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.t(l3Var, 200L, null);
                }
                return oh5.f0.f319900a;
            }
        };
        SettingsTeenModeIntro context = this.f163147d;
        kotlin.jvm.internal.o.g(context, "context");
        kotlinx.coroutines.l.d(us4.m.b(context), null, null, new o44.u(context, lVar, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeIntro$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
