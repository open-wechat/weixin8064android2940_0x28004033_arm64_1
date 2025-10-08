package fz1;

import android.content.Context;
import android.content.Intent;
import bu0.z;
import bv4.n0;
import com.tencent.mm.plugin.ext.voicecontrol.ExtControlProviderVoiceControl;
import nt0.x1;
import oq4.l;
import p53.u0;
import vr.v1;
import xt.o;
import yt.u2;

/* loaded from: classes9.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f234280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderVoiceControl f234281b;

    public f(ExtControlProviderVoiceControl extControlProviderVoiceControl, String str) {
        this.f234281b = extControlProviderVoiceControl;
        this.f234280a = str;
    }

    public void a() {
        int i16 = ExtControlProviderVoiceControl.f94381z;
        ExtControlProviderVoiceControl extControlProviderVoiceControl = this.f234281b;
        extControlProviderVoiceControl.getClass();
        ((o) ((u2) n0.c(u2.class))).getClass();
        String str = this.f234280a;
        boolean zI = z.i(str);
        Context context = extControlProviderVoiceControl.f94384q;
        if (zI) {
            Intent intent = new Intent();
            intent.putExtra("enterprise_biz_name", str);
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            intent.putExtra("enterprise_biz_display_name", x1.c(str));
            l.u(context, ".ui.conversation.EnterpriseConversationUI", intent, null);
            return;
        }
        ((o) ((u2) n0.c(u2.class))).getClass();
        if (z.f(str)) {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", str);
            intent2.addFlags(67108864);
            intent2.putExtra("biz_chat_from_scene", 7);
            l.u(context, ".ui.bizchat.BizChatConversationUI", intent2, null);
            return;
        }
        if (!z.k(str)) {
            Intent intent3 = new Intent();
            intent3.putExtra("Chat_User", str);
            intent3.addFlags(268435456);
            intent3.addFlags(32768);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intent3, context);
            return;
        }
        vj.o oVarB = z.b(str);
        String strI0 = oVarB == null ? null : oVarB.I0();
        if (strI0 == null) {
            strI0 = "";
        }
        Intent intent4 = new Intent();
        intent4.putExtra("rawUrl", strI0);
        intent4.putExtra("useJs", true);
        intent4.putExtra("srcUsername", str);
        intent4.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
        intent4.addFlags(67108864);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent4, null);
    }
}
