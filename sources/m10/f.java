package m10;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.feature.forward.ui.PreviewProfileUI;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import lq1.v;
import ph5.c1;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f301932d;

    /* renamed from: e */
    public final /* synthetic */ s0 f301933e;

    public f(String str, s0 s0Var) {
        this.f301932d = str;
        this.f301933e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/ui/ForwardPreviewConversationConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f301932d;
        boolean zE4 = d3.E4(str);
        s0 s0Var = this.f301933e;
        if (zE4) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("RoomInfo_Id", str);
            intent.putExtra("Is_Chatroom", true);
            intent.putExtra("fromChatting", true);
            j15.c cVar = new j15.c();
            cVar.d(intent);
            cVar.f276078a.f276079a = s0Var.f20431e;
            cVar.e(true);
            cVar.c(false);
            cVar.a(PreviewProfileUI.class.getName());
            cVar.f();
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", str);
            oq4.l.j(s0Var.f20431e, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
        }
        v vVar = (v) n0.c(v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("forward_sid", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b);
        lVarArr[1] = new oh5.l("forw_confirm_screen_from", Integer.valueOf(com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196126d));
        if (str == null) {
            str = "";
        }
        lVarArr[2] = new oh5.l("click_username", str);
        ((kq1.a) vVar).yc("forward_profile", "view_clk", c1.j(lVarArr), 32337);
        ie0.a.h(this, "com/tencent/mm/feature/forward/ui/ForwardPreviewConversationConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
