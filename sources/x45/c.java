package x45;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.websearch.l;
import com.tencent.mm.ui.websearch.WebSearchVoiceUI;

/* loaded from: classes12.dex */
public class c implements l {

    /* renamed from: a */
    public final /* synthetic */ WebSearchVoiceUI f419993a;

    public c(WebSearchVoiceUI webSearchVoiceUI) {
        this.f419993a = webSearchVoiceUI;
    }

    public void a() {
        WebSearchVoiceUI webSearchVoiceUI = this.f419993a;
        webSearchVoiceUI.setResult(0);
        g0.INSTANCE.c(15178, 4, Long.valueOf(System.currentTimeMillis()), "", webSearchVoiceUI.f197836g, webSearchVoiceUI.f197837h, Integer.valueOf(webSearchVoiceUI.f197838i), Integer.valueOf(webSearchVoiceUI.f197839m));
        webSearchVoiceUI.finish();
    }
}
