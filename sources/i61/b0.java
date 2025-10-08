package i61;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class b0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {
    public b0(c0 c0Var) {
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateVoIPChatMuteConfig", "hy: setHandsFree done! %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }
}
