package com.tencent.mm.plugin.multitalk.ui;

import android.app.KeyguardManager;
import android.os.PowerManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.sdk.platformtools.a3;
import k83.i1;

/* loaded from: classes7.dex */
public class MultiTalkAddMembersUI extends MultiTalkSelectContactUI {
    @Override // com.tencent.mm.plugin.multitalk.ui.MultiTalkSelectContactUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        this.E = false;
        super.g7();
    }

    @Override // com.tencent.mm.plugin.multitalk.ui.MultiTalkSelectContactUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        this.f193526i.setBackgroundResource(R.color.jg);
        MultiSelectContactView multiSelectContactView = this.f193526i;
        int i16 = i1.f287431c;
        multiSelectContactView.setPadding(i16, i16, i16, 0);
    }

    @Override // com.tencent.mm.plugin.multitalk.ui.MultiTalkSelectContactUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        KeyguardManager keyguardManager = (KeyguardManager) a3.f181960a.getSystemService("keyguard");
        PowerManager powerManager = (PowerManager) a3.f181960a.getSystemService("power");
        keyguardManager.inKeyguardRestrictedInputMode();
        hasWindowFocus();
        powerManager.isScreenOn();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.E) {
            this.E = false;
            g7();
            e3.sa().C(false);
        }
    }
}
