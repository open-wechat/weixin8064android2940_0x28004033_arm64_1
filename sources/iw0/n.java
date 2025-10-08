package iw0;

import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class n implements gw0.o {

    /* renamed from: a */
    public final /* synthetic */ VoiceSearchLayout f273172a;

    public n(VoiceSearchLayout voiceSearchLayout) {
        this.f273172a = voiceSearchLayout;
    }

    public void a(String[] strArr, long j16) {
        VoiceSearchLayout voiceSearchLayout = this.f273172a;
        if (strArr != null) {
            try {
                strArr.toString();
                for (String str : strArr) {
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.VoiceSearchLayout", e16, "", new Object[0]);
                return;
            }
        }
        voiceSearchLayout.f();
        r rVar = ((q) voiceSearchLayout.f67638e).f273173a;
        m50.j jVar = rVar.f273177u;
        if (jVar != null) {
            jVar.h2(true, strArr, j16, rVar.f273176t);
        }
    }
}
