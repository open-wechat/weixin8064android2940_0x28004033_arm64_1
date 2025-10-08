package bn3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import gj4.y2;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes.dex */
public final class o extends cn3.c {

    /* renamed from: e */
    public static final o f17139e = new o();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) ((HashMap) msg.f247333a).get("content");
        if (str == null) {
            str = "";
        }
        m2.j("MicroMsg.JsApiSend", "ScanJsApi-Call:send", null);
        if (str.length() == 0) {
            m2.e("MicroMsg.JsApiSend", "ScanJsApi-Call:send text is empty", null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", str);
            intent.putExtra("Retr_Msg_Type", 4);
            intent.putExtra("Retr_show_success_tips", false);
            Context context = env.f247396a;
            if (context instanceof MMFragmentActivity) {
                int iHashCode = hashCode() & 65535;
                Context context2 = env.f247396a;
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
                oq4.l.x((MMFragmentActivity) context2, "com.tencent.mm.ui.transmit.MsgRetransmitUI", intent, iHashCode, new n(this, env));
            } else {
                oq4.l.u(context, "com.tencent.mm.ui.transmit.MsgRetransmitUI", intent, null);
                ((t0) t0.f344539d).B(new m(env));
            }
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "send";
    }
}
