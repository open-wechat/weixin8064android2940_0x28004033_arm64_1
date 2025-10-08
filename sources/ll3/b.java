package ll3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public static final b f298699a = new b();

    public final void a(Context context, String filePath) {
        o.g(context, "context");
        o.g(filePath, "filePath");
        if (!w6.k(filePath)) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = "\u6587\u4ef6\u4e0d\u5b58\u5728";
            b4Var.c();
            return;
        }
        m2.j("MicroMsg.Repairer.RepairerInnerLogic", "sendFile ".concat(filePath), null);
        WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXFileObject(filePath));
        z7 z7VarA = z7.a(filePath);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        wXMediaMessage.title = strSubstring;
        wXMediaMessage.description = x8.e0(w6.l(filePath));
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = null;
        req.message = wXMediaMessage;
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.ui.transmit.SendAppMessageWrapperUI");
        Intent intent2 = new Intent();
        if (!(context instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        intent2.setClassName(context, "com.tencent.mm.ui.transmit.SelectConversationUI");
        intent2.putExtra("Select_Conv_NextStep", intent.putExtras(bundle).putExtra("animation_pop_in", true));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/repairer/ui/model/RepairerInnerLogic", "sendFile", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/repairer/ui/model/RepairerInnerLogic", "sendFile", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
