package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f134499d;

    /* renamed from: e */
    public final /* synthetic */ IPCallUserProfileUI f134500e;

    public o5(IPCallUserProfileUI iPCallUserProfileUI, String str) {
        this.f134500e = iPCallUserProfileUI;
        this.f134499d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallUserProfileUI.K6(this.f134500e, this.f134499d);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
