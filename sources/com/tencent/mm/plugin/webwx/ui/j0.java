package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes7.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q53.k f177825d;

    /* renamed from: e */
    public final /* synthetic */ k0 f177826e;

    public j0(q53.k kVar, k0 k0Var) {
        this.f177825d = kVar;
        this.f177826e = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q53.k kVar = this.f177825d;
        int i16 = kVar.f400920n;
        r rVar = this.f177826e.f177830e;
        if (rVar != null) {
            int i17 = kVar.f400913d;
            int i18 = kVar.f400919m;
            String exitConfirm = kVar.f333349u;
            kotlin.jvm.internal.o.f(exitConfirm, "exitConfirm");
            String str = kVar.f400922p;
            if (str == null) {
                str = "";
            }
            LoginDeviceListUI loginDeviceListUI = (LoginDeviceListUI) rVar;
            if (loginDeviceListUI.f177791f == q53.i.f333331m) {
                e1.z(loginDeviceListUI.getContext(), exitConfirm, loginDeviceListUI.getString(R.string.yv), loginDeviceListUI.getString(R.string.l7x), loginDeviceListUI.getString(R.string.sg), new q(i17, i18, str, loginDeviceListUI), null);
            } else {
                loginDeviceListUI.finish();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
