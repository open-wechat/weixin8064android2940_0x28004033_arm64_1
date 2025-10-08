package m10;

import android.content.Intent;
import android.view.View;
import androidx.activity.ComponentActivity;
import bv4.n0;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.storage.d3;
import gx4.m;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import lq1.v;
import lw.e0;
import ph5.c1;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f301934d;

    /* renamed from: e */
    public final /* synthetic */ ComponentActivity f301935e;

    /* renamed from: f */
    public final /* synthetic */ String f301936f;

    public g(h hVar, ComponentActivity componentActivity, String str) {
        this.f301934d = hVar;
        this.f301935e = componentActivity;
        this.f301936f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/ui/ForwardPreviewConversationConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f301934d.getClass();
        Intent intentPutExtra = new Intent().putExtra("Chat_Readonly", true).putExtra("Chat_BackBtnStyle", 0).putExtra("kHalfScreenClearTop", false);
        o.f(intentPutExtra, "putExtra(...)");
        String str = this.f301936f;
        if (d3.g4(str)) {
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
            openIMKefuStartConversationRequest.f68087f = 0;
            openIMKefuStartConversationRequest.f68100v = false;
            intentPutExtra.putExtra("key_start_conversation_request", openIMKefuStartConversationRequest);
        }
        intentPutExtra.putExtra("KHalfScreenUIC", ((m) ((wm.o) n0.c(wm.o.class))).aa(4));
        ((kw.o) ((e0) n0.c(e0.class))).aa(this.f301935e, str, intentPutExtra);
        ((kq1.a) ((v) n0.c(v.class))).yc("forward_chat_three_dotdot", "view_clk", c1.j(new oh5.l("forward_sid", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b), new oh5.l("forw_confirm_screen_from", Integer.valueOf(com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196126d)), new oh5.l("click_username", str)), 32337);
        ie0.a.h(this, "com/tencent/mm/feature/forward/ui/ForwardPreviewConversationConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
