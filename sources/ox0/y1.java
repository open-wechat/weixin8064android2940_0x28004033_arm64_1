package ox0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.k4;
import wq4.ro4;

@cv4.b
/* loaded from: classes7.dex */
public final class y1 extends bv4.w implements mx0.z {
    public final void aa(OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest) {
        k4 k4Var = openIMKefuStartConversationRequest.f68090i;
        if (k4Var != null) {
            if (k4Var.f402870g == null) {
                k4Var.f402870g = new ro4();
            }
            ro4 ro4Var = k4Var.f402870g;
            if (ro4Var != null) {
                ro4Var.f409203d = openIMKefuStartConversationRequest.f68087f;
                k4 k4Var2 = openIMKefuStartConversationRequest.f68090i;
                kotlin.jvm.internal.o.d(k4Var2);
                ro4Var.f409205f = k4Var2.f402867d;
            }
        }
    }

    public void da(OpenIMKefuStartConversationRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        aa(request);
        m2.j("MicroMsg.OpenIMKefuStartConversationService", "startConversation %s", request);
        if (request.f68086e == 0) {
            request.f68086e = System.currentTimeMillis();
        }
        Intent intent = request.f68101w;
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("key_start_conversation_request", request);
        intent.putExtras(request.f68102x);
        intent.setClassName(request.f68085d, "com.tencent.mm.openim.ui.OpenIMKefuConfirmUI");
        if (!(request.f68085d instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.tencent.mm.ui.d2.a(request.f68085d, true, new Intent[]{intent}, new Object[0])) {
            m2.e("MicroMsg.OpenIMKefuStartConversationService", "startConversation hit duplicated start", null);
            return;
        }
        Context context = request.f68085d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/openim/model/OpenIMKefuStartConversationService", "startConversation", "(Lcom/tencent/mm/openim/api/OpenIMKefuStartConversationRequest;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/openim/model/OpenIMKefuStartConversationService", "startConversation", "(Lcom/tencent/mm/openim/api/OpenIMKefuStartConversationRequest;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
