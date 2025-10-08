package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.openim.model.OpenImKefuStartChattingResultReceiver;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class mo implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final nx4.c f191808d;

    public mo(nx4.c ui6) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        this.f191808d = ui6;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        gt gtVar;
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemOpenIMKefuNameCard$CardOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemOpenIMKefuNameCard$CardOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getTag() instanceof gt) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
            gtVar = (gt) tag;
        } else {
            gtVar = null;
        }
        if (gtVar == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemOpenIMKefuNameCard$CardOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        hx4.c1 c1Var = (hx4.c1) this.f191808d.f315255c.a(hx4.c1.class);
        String str = gtVar.f191144b;
        Bundle bundle = gtVar.f191143J;
        com.tencent.mm.ui.chatting.component.cf cfVar = (com.tencent.mm.ui.chatting.component.cf) c1Var;
        cfVar.getClass();
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
        nx4.c cVar = cfVar.f186947d;
        openIMKefuStartConversationRequest.f68085d = cVar != null ? cVar.g() : null;
        openIMKefuStartConversationRequest.f68087f = 2;
        openIMKefuStartConversationRequest.f68089h = mx0.f0.a(2);
        openIMKefuStartConversationRequest.f68100v = true;
        openIMKefuStartConversationRequest.f68096r = true;
        openIMKefuStartConversationRequest.f68094p = true;
        Context context = openIMKefuStartConversationRequest.f68085d;
        String str2 = "";
        if (context == null || (string = context.getString(R.string.hez)) == null) {
            string = "";
        }
        openIMKefuStartConversationRequest.f68095q = string;
        wq4.k4 k4Var = new wq4.k4();
        if (bundle != null && (string2 = bundle.getString("kefu_card_ticket", "")) != null) {
            str2 = string2;
        }
        k4Var.f402869f = str2;
        k4Var.f402871h = str;
        openIMKefuStartConversationRequest.f68090i = k4Var;
        openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
        Intent intent = new Intent();
        Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
        kotlin.jvm.internal.o.f(handlerCreateFreeHandler, "createFreeHandler(...)");
        intent.putExtra("key_result_receiver", new OpenImKefuStartChattingResultReceiver(handlerCreateFreeHandler, new com.tencent.mm.ui.chatting.component.af(cfVar)));
        openIMKefuStartConversationRequest.f68101w = intent;
        mx0.z zVar = (mx0.z) bv4.n0.c(mx0.z.class);
        if (zVar != null) {
            ((ox0.y1) zVar).da(openIMKefuStartConversationRequest);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemOpenIMKefuNameCard$CardOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
