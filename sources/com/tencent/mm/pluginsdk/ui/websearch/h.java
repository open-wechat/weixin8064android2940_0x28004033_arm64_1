package com.tencent.mm.pluginsdk.ui.websearch;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f181599d;

    public h(m mVar) {
        this.f181599d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/websearch/WebSearchVoiceInputPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f181599d;
        if (mVar.f181607h != null) {
            mVar.f181616t = true;
            m2.j("MicroMsg.VoiceInputPanel", "closePanel onClearBtnDown", null);
            VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
            MMEditText mMEditText = mVar.f181608i;
            if (mMEditText == null || mMEditText.getText() == null || mVar.f181608i.getText().length() <= 0) {
                if (mVar.f181616t) {
                    voiceInputBehavior.cancel = 2;
                } else {
                    voiceInputBehavior.cancel = 15;
                }
            } else if (mVar.f181616t) {
                voiceInputBehavior.cancel = 14;
            } else {
                voiceInputBehavior.cancel = 16;
            }
            long j16 = mVar.f181611o;
            if (j16 != 0) {
                boolean z16 = x8.f182599a;
                voiceInputBehavior.voiceInputTime = SystemClock.elapsedRealtime() - j16;
                mVar.f181611o = 0L;
            }
            ((x45.c) mVar.f181607h).a();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/websearch/WebSearchVoiceInputPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
