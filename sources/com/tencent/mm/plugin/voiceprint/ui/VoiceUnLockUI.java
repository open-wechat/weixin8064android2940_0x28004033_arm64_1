package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

@p55.d(0)
/* loaded from: classes13.dex */
public class VoiceUnLockUI extends BaseVoicePrintUI implements xc4.e0 {

    /* renamed from: x */
    public xc4.f0 f166172x;

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI
    public void M6() {
        View viewFindViewById = findViewById(R.id.m3m);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceUnLockUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/voiceprint/ui/VoiceUnLockUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K6();
        this.f166110i.setTitleText(R.string.k9m);
        this.f166110i.f166169f.setVisibility(8);
        this.f166107f.setEnabled(false);
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI
    public void N6() {
        if (x8.K0(this.f166113o) || x8.K0(this.f166172x.f422405f)) {
            return;
        }
        xc4.q qVar = new xc4.q(this.f166113o, this.f166172x.f422404e, 0);
        qVar.f422448h = true;
        n8.e().g(qVar);
        this.f166107f.setEnabled(false);
        O6();
    }

    public void Q6(boolean z16) {
        K6();
        this.f166107f.setEnabled(true);
        if (z16) {
            R6();
        } else {
            this.f166110i.setErr(R.string.k9l);
            this.f166110i.c();
        }
    }

    public void R6() {
        Intent intent = new Intent();
        intent.putExtra("kscene_type", 73);
        intent.setClass(this, VoicePrintCreateFinishUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceUnLockUI", "onUnlockSuccess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/voiceprint/ui/VoiceUnLockUI", "onUnlockSuccess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f166172x = new xc4.f0(this);
        n8.e().g(new xc4.e(73, ""));
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.BaseVoicePrintUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        xc4.f0 f0Var = this.f166172x;
        f0Var.getClass();
        n8.e().s(611, f0Var);
        n8.e().s(613, f0Var);
        f0Var.f422403d = null;
    }
}
