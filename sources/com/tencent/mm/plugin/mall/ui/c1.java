package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139570d;

    public c1(MallIndexUI mallIndexUI) {
        this.f139570d = mallIndexUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/MallIndexUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "click settings btn", null);
        oq4.l.h(this.f139570d.getContext(), "mall", ".ui.MallFunctionSettingsUI");
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/MallIndexUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
