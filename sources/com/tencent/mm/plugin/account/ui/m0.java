package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69687d;

    public m0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69687d = baseLoginVoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = {com.tencent.mm.sdk.platformtools.k2.d()};
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69687d;
        BaseLoginVoiceUI.U6(baseLoginVoiceUI, baseLoginVoiceUI.getString(R.string.ff_, objArr));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
