package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Context;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import tw4.u7;

/* loaded from: classes13.dex */
public final class h3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ l3 f174420a;

    public h3(l3 l3Var) {
        this.f174420a = l3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what == 1) {
            removeMessages(1);
            l3 l3Var = this.f174420a;
            gw0.d dVar = l3Var.A;
            if (dVar != null) {
                dVar.cancel(true);
            }
            if (msg.arg1 == 99 && y2.f174669f == l3Var.f174473c) {
                BaseSearchWebViewUI baseSearchWebViewUI = (BaseSearchWebViewUI) l3Var.f174472b.get();
                String strU9 = baseSearchWebViewUI != null ? baseSearchWebViewUI.u9() : null;
                if (strU9 == null) {
                    strU9 = "";
                }
                if (x8.K0(strU9)) {
                    if (com.tencent.mm.sdk.platformtools.w4.s(l3Var.f174471a)) {
                        Context context = l3Var.f174471a;
                        u7.i(context, context.getResources().getString(R.string.azu), R.raw.voice_to_short);
                        SoundWaveView soundWaveView = l3Var.f174484n;
                        kotlin.jvm.internal.o.d(soundWaveView);
                        soundWaveView.setVisibility(8);
                        return;
                    }
                    Context context2 = l3Var.f174471a;
                    u7.i(context2, context2.getResources().getString(R.string.h8t), R.raw.voice_to_short);
                    SoundWaveView soundWaveView2 = l3Var.f174484n;
                    kotlin.jvm.internal.o.d(soundWaveView2);
                    soundWaveView2.setVisibility(8);
                }
            }
        }
    }
}
