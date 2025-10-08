package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.timeline.BizTimeLineNewMsgUI;
import com.tencent.mm.plugin.brandservice.ui.timeline.BizTimeLineSettingUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.aa4;
import wq4.z94;

/* loaded from: classes7.dex */
public class m8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f194967d;

    public m8(n8 n8Var) {
        this.f194967d = n8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        int i17 = 0;
        n8 n8Var = this.f194967d;
        if (itemId == 1) {
            Intent intent = new Intent(n8Var.f195004f.getContext(), (Class<?>) BizTimeLineNewMsgUI.class);
            intent.putExtra("biz_time_line_line_enter_scene", 2);
            intent.putExtra("biz_time_line_line_session_id", n8Var.f195004f.f194464t);
            NewBizConversationUI newBizConversationUI = n8Var.f195004f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(newBizConversationUI, arrayList.toArray(), "com/tencent/mm/ui/conversation/NewBizConversationUI$2$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            newBizConversationUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(newBizConversationUI, "com/tencent/mm/ui/conversation/NewBizConversationUI$2$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (itemId == 2) {
            n8Var.f195004f.f194465u.C("NeedShowPayRedDot", false);
            NewBizConversationUI.M6(n8Var.f195004f, n8Var.f195004f.f194465u.t("PaySubscribeEntryUrl", ""), true);
            return;
        }
        if (itemId == 3) {
            Intent intent2 = new Intent(n8Var.f195004f.getContext(), (Class<?>) BizTimeLineSettingUI.class);
            NewBizConversationUI newBizConversationUI2 = n8Var.f195004f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(newBizConversationUI2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/NewBizConversationUI$2$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            newBizConversationUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(newBizConversationUI2, "com/tencent/mm/ui/conversation/NewBizConversationUI$2$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        aa4 aa4VarK6 = NewBizConversationUI.K6(n8Var.f195004f);
        if (aa4VarK6 != null) {
            LinkedList linkedList = aa4VarK6.f394566d;
            if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
                while (true) {
                    if (i17 < linkedList.size()) {
                        z94 z94Var = (z94) linkedList.get(i17);
                        if (z94Var != null && z94Var.f415856f == 3 && !com.tencent.mm.sdk.platformtools.x8.K0(z94Var.f415855e) && !com.tencent.mm.sdk.platformtools.x8.K0(z94Var.f415854d) && i17 + 100 == menuItem.getItemId()) {
                            NewBizConversationUI.M6(n8Var.f195004f, z94Var.f415854d, z94Var.f415857g);
                            break;
                        }
                        i17++;
                    } else {
                        break;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NewBizConversationUI", "default onMMMenuItemSelected err", null);
    }
}
