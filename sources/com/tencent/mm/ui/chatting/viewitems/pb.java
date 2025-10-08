package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class pb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ db f192054d;

    /* renamed from: e */
    public final /* synthetic */ Context f192055e;

    /* renamed from: f */
    public final /* synthetic */ nx4.c f192056f;

    /* renamed from: g */
    public final /* synthetic */ tb f192057g;

    public pb(tb tbVar, db dbVar, Context context, nx4.c cVar) {
        this.f192057g = tbVar;
        this.f192054d = dbVar;
        this.f192055e = context;
        this.f192056f = cVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        bm0 bm0Var;
        gt gtVar;
        int itemId = menuItem.getItemId();
        tb tbVar = this.f192057g;
        tbVar.f192653v = itemId;
        tbVar.f192654w = i16;
        int itemId2 = menuItem.getItemId();
        Context context = this.f192055e;
        wn4.e eVarA = null;
        db dbVar = this.f192054d;
        if (itemId2 == 0) {
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            CharSequence charSequence = tbVar.f192651t;
            com.tencent.mm.sdk.platformtools.b0.d(context2, charSequence, charSequence, null);
            r55.t tVar = dbVar.f190798f;
            if (tVar != null) {
                tVar.h();
                r55.t tVar2 = dbVar.f190798f;
                tVar2.H = true;
                tVar2.I = true;
                tVar2.f();
            }
            dq.g(context);
            return;
        }
        if (itemId2 == 1) {
            r55.t tVar3 = dbVar.f190798f;
            if (tVar3 != null) {
                r55.r rVar = tVar3.f342665g;
                if (rVar != null) {
                    rVar.d();
                }
                r55.t tVar4 = dbVar.f190798f;
                tVar4.H = true;
                tVar4.f();
                dbVar.f190798f.i(0, dbVar.f190794b.a().length());
                dbVar.f190798f.k();
                r55.t tVar5 = dbVar.f190798f;
                if (tVar5.f342667i) {
                    tVar5.f342667i = false;
                    tVar5.j(Boolean.TRUE);
                }
                dbVar.f190798f.n();
                r55.r rVar2 = dbVar.f190798f.f342665g;
                if (rVar2 != null) {
                    rVar2.e();
                    return;
                }
                return;
            }
            return;
        }
        if (itemId2 == 2) {
            Intent intent = new Intent(context, (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_content", tbVar.f192651t);
            intent.putExtra("Retr_Msg_Type", 4);
            Context context3 = this.f192055e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireTo$4", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireTo$4", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (itemId2 != 3) {
            if (itemId2 == 136 && ((gt) dbVar.f190794b.getTag()) != null) {
                if (!com.tencent.mm.sdk.platformtools.x8.J0(tbVar.f192651t)) {
                    eVarA = wn4.f.a(dbVar.f190794b.a().toString(), tbVar.f192651t, ((Integer) dbVar.f190798f.c().first).intValue(), ((Integer) dbVar.f190798f.c().second).intValue());
                    r55.t tVar6 = dbVar.f190798f;
                    if (tVar6 != null) {
                        tVar6.h();
                        r55.t tVar7 = dbVar.f190798f;
                        tVar7.H = true;
                        tVar7.I = true;
                        tVar7.f();
                    }
                }
                nx4.c cVar = this.f192056f;
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).k0(dbVar.getCurrentMsgInfo(cVar), eVarA);
                return;
            }
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, tbVar.f192651t.toString(), 1);
        BaseChattingUIFragment baseChattingUIFragment = tbVar.f192650s.f315264l;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212566j = baseChattingUIFragment;
        d4Var.f212569m = 43;
        tl0 tl0Var = d4Var.f212557a;
        if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null && (gtVar = (gt) dbVar.f190794b.getTag()) != null) {
            bm0Var.e(gtVar.f180291a.V0());
            bm0Var.j(nt0.w1.s());
            doFavoriteEvent.e();
        }
        r55.t tVar8 = dbVar.f190798f;
        if (tVar8 != null) {
            tVar8.h();
            r55.t tVar9 = dbVar.f190798f;
            tVar9.H = true;
            tVar9.I = true;
            tVar9.f();
        }
    }
}
