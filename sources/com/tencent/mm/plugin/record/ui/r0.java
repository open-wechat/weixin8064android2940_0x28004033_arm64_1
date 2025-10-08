package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ui.chatting.ChattingUI;
import dl.d4;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import tw4.t4;

/* loaded from: classes7.dex */
public class r0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ s0 f146250d;

    public r0(s0 s0Var) {
        this.f146250d = s0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        s0 s0Var = this.f146250d;
        if (itemId == 0) {
            if (((Boolean) n8.b().q().l(327714, Boolean.FALSE)).booleanValue()) {
                RecordMsgDetailUI.X6(s0Var.f146257e);
            } else {
                n8.b().q().w(327714, Boolean.TRUE);
                RecordMsgDetailUI recordMsgDetailUI = s0Var.f146257e;
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198335s = s0Var.f146257e.getResources().getString(R.string.hu2);
                aVar.f198315a = s0Var.f146257e.getResources().getString(R.string.yv);
                aVar.f198338v = c05.b.a(recordMsgDetailUI).getString(R.string.fz1);
                aVar.E = new q0(this);
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(recordMsgDetailUI, R.style.wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.show();
            }
            com.tencent.mm.modelstat.b.b(s0Var.f146257e.f146059x, 2);
            return;
        }
        if (itemId == 2) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            RecordMsgDetailUI recordMsgDetailUI2 = s0Var.f146257e;
            com.tencent.mm.pluginsdk.model.x1.j(doFavoriteEvent, recordMsgDetailUI2.f146060y, recordMsgDetailUI2.f146061z);
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212569m = 9;
            d4Var.f212565i = s0Var.f146257e;
            doFavoriteEvent.e();
            return;
        }
        if (itemId != 3) {
            return;
        }
        Intent intentPutExtra = new Intent(s0Var.f146257e, (Class<?>) ChattingUI.class).putExtra("msg_local_id", s0Var.f146257e.f146060y).putExtra("finish_direct", true).putExtra("show_search_chat_content_result", true).putExtra("need_hight_item", true).putExtra("Chat_User", s0Var.f146257e.f146059x.V0());
        RecordMsgDetailUI recordMsgDetailUI3 = s0Var.f146257e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(recordMsgDetailUI3, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgDetailUI$4$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        recordMsgDetailUI3.startActivity((Intent) arrayList.get(0));
        ie0.a.f(recordMsgDetailUI3, "com/tencent/mm/plugin/record/ui/RecordMsgDetailUI$4$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
