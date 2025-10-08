package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class p implements f1 {

    /* renamed from: a */
    public final /* synthetic */ q f166211a;

    public p(q qVar) {
        this.f166211a = qVar;
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.f1
    public void a() {
    }

    @Override // com.tencent.mm.plugin.voiceprint.ui.f1
    public void b() {
        q qVar = this.f166211a;
        qVar.f166213d.B.setVisibility(8);
        VoiceCreateUI voiceCreateUI = qVar.f166213d;
        voiceCreateUI.f166110i.setTitleText(R.string.k_3);
        voiceCreateUI.f166110i.f166169f.setVisibility(0);
        voiceCreateUI.f166107f.setEnabled(true);
        View view = voiceCreateUI.f166107f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI$2$1", "onNewViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/VoiceCreateUI$2$1", "onNewViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
