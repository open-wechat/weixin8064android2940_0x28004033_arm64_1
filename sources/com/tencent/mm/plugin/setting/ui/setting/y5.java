package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class y5 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutMicroMsgUI f152216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI, int i16, xp4.l3 l3Var) {
        super(i16, l3Var);
        this.f152216d = settingsAboutMicroMsgUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$13", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsAboutMicroMsgUI.f150870x;
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f152216d;
        settingsAboutMicroMsgUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsAboutMicroMsgUI.getContext(), false, 1);
        i1Var.f198461i = new z5(settingsAboutMicroMsgUI);
        i1Var.f198469q = new a6(settingsAboutMicroMsgUI);
        i1Var.u();
        ql3.f.INSTANCE.idkeyStat(250L, 30L, 1L, false);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$13", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
