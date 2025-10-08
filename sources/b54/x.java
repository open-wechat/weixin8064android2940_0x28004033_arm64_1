package b54;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import s44.v0;
import s44.w0;
import wk5.n0;

@cv4.b
/* loaded from: classes9.dex */
public final class x extends bv4.w implements w0 {
    public static n1 aa(x xVar, oh5.l params, v0 v0Var, androidx.lifecycle.y yVar, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            v0Var = null;
        }
        if ((i16 & 4) != 0) {
            yVar = null;
        }
        if ((i16 & 8) != 0) {
            z16 = true;
        }
        xVar.getClass();
        kotlin.jvm.internal.o.g(params, "params");
        w44.a aVar = new w44.a(ph5.b0.c(params), z16);
        s1 s1VarD = j1.d();
        kotlin.jvm.internal.o.f(s1VarD, "getNetSceneQueue(...)");
        z44.a.a(s1VarD, aVar, yVar, new t(aVar, v0Var));
        return aVar;
    }

    public final b64.r da(String str) {
        b64.s sVarS = e54.x.f218689d.s();
        sVarS.getClass();
        if (str == null || n0.K(str)) {
            return null;
        }
        lt4.i0 TABLE = g64.h.f236411u;
        kotlin.jvm.internal.o.f(TABLE, "TABLE");
        lt4.a SESSIONID = g64.h.f236412v;
        kotlin.jvm.internal.o.f(SESSIONID, "SESSIONID");
        lt4.d0 d0VarI = TABLE.i();
        x8.n(str);
        kotlin.jvm.internal.o.f(str, "escapeSqlValue(...)");
        d0VarI.f300465d = SESSIONID.j(str);
        return (b64.r) d0VarI.a().o(sVarS.f12833d, b64.r.class);
    }

    public final void fa(String str, Context context) {
        e54.x.f218689d.n().x0(str);
        Intent intent = new Intent();
        intent.putExtra("Chat_Self", tf1.a.a());
        intent.putExtra("Chat_User", str);
        intent.putExtra("finish_direct", true);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
    }

    public final void ga(String str, String str2, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (str == null || n0.K(str)) {
            return;
        }
        if (str2 == null || n0.K(str2)) {
            return;
        }
        e54.x xVar = e54.x.f218689d;
        String str3 = xVar.r().x0(str).field_sessionId;
        if (str3 == null) {
            str3 = "";
        }
        if (n0.K(str3)) {
            xVar.r().G0(str, str2, 0, 0, 0, 0, "");
        }
        b64.r rVarDa = da(str);
        StringBuilder sb6 = new StringBuilder("jumpChatting() called with: contact == null ");
        sb6.append(rVarDa == null);
        m2.j("MicroMsg.TextStatus.TextStatusContactService", sb6.toString(), null);
        if (rVarDa == null) {
            aa(this, new oh5.l(str, str2), new u(this, str, context), null, false, 12, null);
        } else {
            fa(str, context);
        }
    }

    public final void ma(Context context, String changeUserName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(changeUserName, "changeUserName");
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("Chat_User", changeUserName);
        intent.putExtra("Chat_Mode", 1);
        intent.setClassName(context, "com.tencent.mm.ui.chatting.ChattingUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/conversation/service/TextStatusContactService", "jumpFriendChatting", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/textstatus/conversation/service/TextStatusContactService", "jumpFriendChatting", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void sa(String str, int i16) {
        y44.k kVar = y44.m.f429761f;
        if (str == null) {
            str = "";
        }
        kVar.d(str, i16);
    }
}
