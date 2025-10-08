package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69671d;

    public l0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69671d = baseLoginVoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69671d;
        sb6.append(baseLoginVoiceUI.getString(R.string.f48239gi2));
        sb6.append(com.tencent.mm.sdk.platformtools.k2.d());
        BaseLoginVoiceUI.U6(baseLoginVoiceUI, sb6.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
