package xw4;

import android.content.Intent;
import android.view.View;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.bizchat.BizChatSelectConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizChatSelectConversationUI f428085d;

    public l0(BizChatSelectConversationUI bizChatSelectConversationUI) {
        this.f428085d = bizChatSelectConversationUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatSelectConversationUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BizChatSelectConversationUI.I;
        BizChatSelectConversationUI bizChatSelectConversationUI = this.f428085d;
        bizChatSelectConversationUI.getClass();
        cu0.a0 a0VarX0 = x2.Ba().x0(x2.Ba().G0(bizChatSelectConversationUI.D));
        bizChatSelectConversationUI.G = a0VarX0;
        if (a0VarX0 == null || x8.K0(a0VarX0.field_addMemberUrl)) {
            Object[] objArr = new Object[1];
            cu0.a0 a0Var = bizChatSelectConversationUI.G;
            objArr[0] = a0Var != null ? a0Var.field_addMemberUrl : null;
            m2.j("MicroMsg.BizChatSelectConversationUI", "field_addMemberUrl:%s", objArr);
            co.a.makeText(bizChatSelectConversationUI, bizChatSelectConversationUI.getString(R.string.ao1), 0).show();
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", bizChatSelectConversationUI.G.field_addMemberUrl);
            m2.j("MicroMsg.BizChatSelectConversationUI", "KRawUrl :%s", bizChatSelectConversationUI.G.field_addMemberUrl);
            intent.putExtra("useJs", true);
            oq4.l.n(bizChatSelectConversationUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, 1);
        }
        ie0.a.h(this, "com/tencent/mm/ui/bizchat/BizChatSelectConversationUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
