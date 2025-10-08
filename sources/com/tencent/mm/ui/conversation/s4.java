package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.ui.bizchat.BizChatSearchUI;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class s4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f195199d;

    public s4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f195199d = enterpriseConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        bu0.x xVarKa = bu0.x2.Ka();
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f195199d;
        String strM1 = xVarKa.m1(enterpriseConversationFmUI.f194412n);
        if (TextUtils.isEmpty(strM1)) {
            Intent intent = new Intent();
            intent.putExtra("enterprise_biz_name", enterpriseConversationFmUI.f194412n);
            intent.addFlags(67108864);
            oq4.l.j(enterpriseConversationFmUI.getContext(), "brandservice", ".ui.EnterpriseBizSearchUI", intent, null);
        } else {
            Intent intent2 = new Intent(enterpriseConversationFmUI.getContext(), (Class<?>) BizChatSearchUI.class);
            intent2.putExtra("enterprise_biz_name", strM1);
            intent2.putExtra("enterprise_biz_father_name", enterpriseConversationFmUI.f194412n);
            intent2.putExtra("biz_chat_search_scene", 1);
            intent2.putExtra("biz_chat_search_text", "");
            intent2.addFlags(67108864);
            EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI2 = this.f195199d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(enterpriseConversationFmUI2, arrayList.toArray(), "com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$5", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            enterpriseConversationFmUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(enterpriseConversationFmUI2, "com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$5", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }
}
