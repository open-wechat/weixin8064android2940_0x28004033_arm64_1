package i61;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class y implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267292a;

    /* renamed from: b */
    public final /* synthetic */ int f267293b;

    /* renamed from: c */
    public final /* synthetic */ c0 f267294c;

    public y(c0 c0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var2, int i16) {
        this.f267294c = c0Var;
        this.f267292a = c0Var2;
        this.f267293b = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateVoIPChatMuteConfig", "hy: earphone done! %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        c0 c0Var = this.f267294c;
        int i18 = this.f267293b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = this.f267292a;
        if (i16 != 0 || i17 != 0) {
            c0Var2.a(i18, c0Var.o("fail: " + str));
        } else {
            c0Var.f267197m = true;
            if (c0Var.f267196i) {
                c0Var2.a(i18, c0Var.o("ok"));
            }
        }
    }
}
