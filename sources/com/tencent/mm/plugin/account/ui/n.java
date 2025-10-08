package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69708d;

    public n(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69708d = baseLoginVoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69708d;
        oq4.l.h(baseLoginVoiceUI, "login_exdevice", ".ui.LoginAsExDeviceUI");
        baseLoginVoiceUI.overridePendingTransition(R.anim.f34657c4, R.anim.f34573p);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.I(1570L, 4L);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
