package i61;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class a0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ boolean f267185a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267186b;

    /* renamed from: c */
    public final /* synthetic */ int f267187c;

    /* renamed from: d */
    public final /* synthetic */ c0 f267188d;

    public a0(c0 c0Var, boolean z16, com.tencent.mm.plugin.appbrand.service.c0 c0Var2, int i16) {
        this.f267188d = c0Var;
        this.f267185a = z16;
        this.f267186b = c0Var2;
        this.f267187c = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateVoIPChatMuteConfig", "hy: microphone done! %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int i18 = this.f267187c;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267186b;
        c0 c0Var2 = this.f267188d;
        if (i16 != 0 || i17 != 0) {
            c0Var.a(i18, c0Var2.o("fail: " + str));
        } else {
            c0Var2.f267196i = true;
            x3.i(new z(this), 500L);
            if (c0Var2.f267196i && c0Var2.f267197m) {
                c0Var.a(i18, c0Var2.o("ok"));
            }
        }
    }
}
