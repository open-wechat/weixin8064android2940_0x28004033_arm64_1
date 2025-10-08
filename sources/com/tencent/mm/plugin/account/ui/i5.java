package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69598d;

    public i5(LoginIndepPass loginIndepPass) {
        this.f69598d = loginIndepPass;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginIndepPass$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        LoginIndepPass loginIndepPass = this.f69598d;
        sb6.append(loginIndepPass.getString(R.string.hxd));
        sb6.append(loginIndepPass.f69095m);
        tw4.e1.t(loginIndepPass, sb6.toString(), loginIndepPass.getString(R.string.hxe), new g5(this), new h5(this));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginIndepPass$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
