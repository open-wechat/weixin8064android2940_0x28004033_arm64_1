package wi1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import mx0.f0;
import mx0.z;
import ox0.y1;
import wq4.k4;
import wq4.ro4;
import wq4.sx;

/* loaded from: classes7.dex */
public final class m extends a {
    public m() {
        q[] qVarArr = q.f392200d;
    }

    @Override // wi1.g
    public boolean a(BizComSchIntermediateUI ui6, b context, com.tencent.mm.protobuf.g actionBuffer, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionBuffer, "actionBuffer");
        l lVar = l.f392195a;
        if (!lVar.a(c.f392190d, context, lVar.b())) {
            return false;
        }
        sx sxVar = new sx();
        try {
            sxVar.parseFrom(actionBuffer.g());
            final WeakReference weakReference = new WeakReference(ui6);
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
            openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
            openIMKefuStartConversationRequest.f68087f = 17;
            Intent intent = new Intent();
            openIMKefuStartConversationRequest.f68101w = intent;
            final Handler handlerCreateFreeHandler = q3.createFreeHandler(Looper.getMainLooper());
            intent.putExtra("key_result_receiver", new ResultReceiver(handlerCreateFreeHandler) { // from class: com.tencent.mm.plugin.biz.scheme.handler.BizSchemeWWKefu$handle$1
                @Override // android.os.ResultReceiver
                public void onReceiveResult(int i16, Bundle bundle) {
                    Activity activity;
                    boolean z16 = false;
                    if (bundle != null && bundle.getInt("result_key_action", 0) == 3) {
                        z16 = true;
                    }
                    if (!z16 || (activity = (Activity) weakReference.get()) == null) {
                        return;
                    }
                    activity.finishAndRemoveTask();
                }
            });
            openIMKefuStartConversationRequest.f68085d = ui6;
            k4 k4Var = new k4();
            openIMKefuStartConversationRequest.f68090i = k4Var;
            String str2 = sxVar.f410257d;
            k4Var.f402867d = str2;
            k4Var.f402868e = str2;
            k4Var.f402870g = new ro4();
            ro4 ro4Var = openIMKefuStartConversationRequest.f68090i.f402870g;
            ro4Var.f409205f = sxVar.f410257d;
            ro4Var.f409204e = "";
            ro4Var.f409203d = openIMKefuStartConversationRequest.f68087f;
            openIMKefuStartConversationRequest.f68094p = true;
            openIMKefuStartConversationRequest.f68095q = openIMKefuStartConversationRequest.f68085d.getString(R.string.hez);
            openIMKefuStartConversationRequest.f68089h = f0.a(openIMKefuStartConversationRequest.f68087f);
            openIMKefuStartConversationRequest.f68096r = true;
            openIMKefuStartConversationRequest.f68098t = true;
            openIMKefuStartConversationRequest.f68099u = true;
            ((y1) ((z) n0.c(z.class))).da(openIMKefuStartConversationRequest);
            r3 r3Var = ui6.f88458i;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            return true;
        } catch (IOException e16) {
            m2.e("MicroMsg.BizSchemeWWKefu", "e = " + e16.getMessage(), null);
            return false;
        }
    }
}
