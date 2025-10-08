package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class t implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceCreateUI f166219a;

    public t(VoiceCreateUI voiceCreateUI) {
        this.f166219a = voiceCreateUI;
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.f1
    public void a() {
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.f1
    public void b() {
        VoiceCreateUI voiceCreateUI = this.f166219a;
        voiceCreateUI.f166110i.setTitleText(R.string.k_2);
        voiceCreateUI.f166110i.f166169f.setVisibility(0);
        voiceCreateUI.f166110i.b();
        voiceCreateUI.K6();
        voiceCreateUI.f166107f.setEnabled(true);
        View view = voiceCreateUI.f166107f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI$5", "onNewViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI$5", "onNewViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        voiceCreateUI.P6();
    }
}
