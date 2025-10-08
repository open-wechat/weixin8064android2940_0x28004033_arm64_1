package com.tencent.mm.plugin.voiceprint.ui;

import android.content.res.Resources;
import android.os.Message;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.z5;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class e implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseVoicePrintUI f166186d;

    public e(BaseVoicePrintUI baseVoicePrintUI) {
        this.f166186d = baseVoicePrintUI;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Resources.NotFoundException {
        if (message.what != 1) {
            return false;
        }
        z5.c(a3.f181960a, R.string.f49082jq2, new d(this));
        BaseVoicePrintUI baseVoicePrintUI = this.f166186d;
        baseVoicePrintUI.f166113o = "voice_pt_voice_print_record.rec";
        xc4.d0 d0Var = baseVoicePrintUI.f166111m;
        d0Var.f422392b = "voice_pt_voice_print_record.rec";
        wc4.b bVar = d0Var.f422396f;
        bVar.getClass();
        nf1.f.f310832h.h(bVar, "record");
        bVar.f390537l = new eo.e(baseVoicePrintUI);
        int iQ = bVar.q("record", 4);
        bVar.f390538m = false;
        if (iQ != 0) {
            bVar.n(100);
        } else {
            new wc4.a(bVar).sendEmptyMessageDelayed(0, 50L);
        }
        baseVoicePrintUI.f166118t.c(100L, 100L);
        baseVoicePrintUI.f166110i.a();
        VoiceTipInfoView voiceTipInfoView = baseVoicePrintUI.f166110i;
        voiceTipInfoView.f166167d.getVisibility();
        if (voiceTipInfoView.f166167d.getVisibility() != 0 || voiceTipInfoView.f166168e) {
            voiceTipInfoView.f166167d.clearAnimation();
            voiceTipInfoView.f166167d.setVisibility(4);
            voiceTipInfoView.f166167d.invalidate();
        } else {
            voiceTipInfoView.f166167d.clearAnimation();
            voiceTipInfoView.f166168e = true;
            g1.a(voiceTipInfoView.f166167d, voiceTipInfoView.getContext(), new w0(voiceTipInfoView));
        }
        baseVoicePrintUI.f166110i.setTipText(baseVoicePrintUI.f166114p);
        e4 e4Var = baseVoicePrintUI.f166119u;
        e4Var.d();
        e4Var.c(500L, 500L);
        View view = baseVoicePrintUI.f166108g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "pressMic", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/BaseVoicePrintUI", "pressMic", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        VoicePrintVolumeMeter voicePrintVolumeMeter = baseVoicePrintUI.f166109h;
        voicePrintVolumeMeter.f166165q = false;
        voicePrintVolumeMeter.f166164p = -1.0f;
        voicePrintVolumeMeter.f166166r = false;
        voicePrintVolumeMeter.f166163o = 0.0f;
        voicePrintVolumeMeter.postInvalidate();
        voicePrintVolumeMeter.f166166r = true;
        e4 e4Var2 = voicePrintVolumeMeter.f166160i;
        long j16 = VoicePrintVolumeMeter.f166151u;
        e4Var2.c(j16, j16);
        voicePrintVolumeMeter.b();
        return true;
    }
}
