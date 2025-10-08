package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

@ym.c(exportInterface = hx4.i.class)
/* loaded from: classes7.dex */
public class l0 extends a implements hx4.i {
    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        String stringExtra;
        com.tencent.mm.storage.d3 d3VarM;
        if (i16 != 223) {
            if (i16 == 224 && i17 == -1 && intent != null) {
                String stringExtra2 = intent.getStringExtra("be_send_card_name");
                String stringExtra3 = intent.getStringExtra("received_card_name");
                String stringExtra4 = intent.getStringExtra("custom_send_text");
                boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
                Intent intent2 = new Intent(this.f186947d.g(), (Class<?>) ChattingUI.class);
                intent2.putExtra("Chat_User", stringExtra3);
                intent2.putExtra("send_card_username", stringExtra2);
                intent2.putExtra("send_card_edittext", stringExtra4);
                intent2.putExtra("Is_Chatroom", booleanExtra);
                BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/CardComponent", "dealWithRequestCode", "(IILandroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
                ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/component/CardComponent", "dealWithRequestCode", "(IILandroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            return;
        }
        if (i17 != -1 || intent == null || (d3VarM = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m((stringExtra = intent.getStringExtra("be_send_card_name")))) == null || d3VarM.v2()) {
            return;
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(stringExtra);
        String stringExtra5 = intent.getStringExtra("received_card_name");
        boolean booleanExtra2 = intent.getBooleanExtra("Is_Chatroom", false);
        xp4.h1 h1Var = new xp4.h1(this.f186947d.g());
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ba(stringExtra, true);
        int iL1 = d3VarM.l1();
        Set set = nt0.b2.f314095a;
        StringBuffer stringBuffer = new StringBuffer(com.tencent.mm.storage.d3.C3(iL1) ? d3VarM.q2() ? this.f186947d.f315264l.getResources().getString(R.string.v_) : this.f186947d.f315264l.getResources().getString(R.string.mgi) : com.tencent.mm.storage.d3.d4(stringExtra) ? SelectConversationUI.E7(com.tencent.mm.sdk.platformtools.a3.f181960a, d3VarM) : this.f186947d.f315264l.getResources().getString(R.string.vb));
        stringBuffer.append(strC);
        String string = stringBuffer.toString();
        h1Var.l(stringExtra5);
        h1Var.i(string);
        h1Var.g(Boolean.TRUE);
        h1Var.j(R.string.ya);
        h1Var.a(new k0(this, stringExtra, stringExtra5, booleanExtra2));
        h1Var.k();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        nx4.c cVar = this.f186947d;
        if (cVar == null) {
            return;
        }
        Intent intent = cVar.g().getIntent();
        String stringExtra = intent.getStringExtra("Chat_User");
        String stringExtra2 = intent.getStringExtra("send_card_username");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
        String stringExtra3 = intent.getStringExtra("send_card_edittext");
        if (booleanExtra) {
            String str = stringExtra != null ? stringExtra : "";
            String strA = com.tencent.mm.ui.contact.wa.a(stringExtra2, null);
            if (dv0.v1.a(str)) {
                dv0.t1 t1VarA = dv0.u1.a(str);
                t1VarA.h(str);
                t1VarA.e(strA);
                t1VarA.i(com.tencent.mm.storage.d3.d4(stringExtra2) ? 66 : 42);
                t1VarA.b();
            } else {
                dv0.t1 t1VarA2 = dv0.u1.a(str);
                t1VarA2.h(str);
                t1VarA2.e(strA);
                t1VarA2.i(com.tencent.mm.storage.d3.d4(stringExtra2) ? 66 : 42);
                t1VarA2.f216435f = 0;
                t1VarA2.f216438i = 4;
                t1VarA2.a().a();
            }
        } else {
            ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((stringExtra != null ? stringExtra : "").split(","));
            String strA2 = com.tencent.mm.ui.contact.wa.a(stringExtra2, null);
            for (int i16 = 0; i16 < arrayListP1.size(); i16++) {
                String str2 = (String) arrayListP1.get(i16);
                if (dv0.v1.a(str2)) {
                    dv0.t1 t1VarA3 = dv0.u1.a(str2);
                    t1VarA3.h(str2);
                    t1VarA3.e(strA2);
                    t1VarA3.i(com.tencent.mm.storage.d3.d4(stringExtra2) ? 66 : 42);
                    t1VarA3.b();
                } else {
                    dv0.t1 t1VarA4 = dv0.u1.a(str2);
                    t1VarA4.h(str2);
                    t1VarA4.e(strA2);
                    t1VarA4.i(com.tencent.mm.storage.d3.d4(stringExtra2) ? 66 : 42);
                    t1VarA4.f216435f = 0;
                    t1VarA4.f216438i = 4;
                    t1VarA4.a().a();
                }
            }
        }
        if (stringExtra3 != null) {
            ((b45.u5) p53.s1.a()).ma(stringExtra3, stringExtra);
        }
    }
}
