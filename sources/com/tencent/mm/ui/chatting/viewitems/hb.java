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
public class hb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ db f191382d;

    /* renamed from: e */
    public final /* synthetic */ Context f191383e;

    /* renamed from: f */
    public final /* synthetic */ nx4.c f191384f;

    /* renamed from: g */
    public final /* synthetic */ lb f191385g;

    public hb(lb lbVar, db dbVar, Context context, nx4.c cVar) {
        this.f191385g = lbVar;
        this.f191382d = dbVar;
        this.f191383e = context;
        this.f191384f = cVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        bm0 bm0Var;
        gt gtVar;
        lb lbVar = this.f191385g;
        lbVar.f191711w = i16;
        lbVar.f191710v = menuItem.getItemId();
        int itemId = menuItem.getItemId();
        final Context context = this.f191383e;
        wn4.e eVarA = null;
        db dbVar = this.f191382d;
        if (itemId == 0) {
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            CharSequence charSequence = lbVar.f191708t;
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
        if (itemId == 1) {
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
        if (itemId == 2) {
            gt gtVar2 = (gt) dbVar.f190794b.getTag();
            if (gtVar2 != null) {
                com.tencent.mm.ui.chatting.manager.z.a(gtVar2.f180291a, context, new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.hb$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context3 = context;
                        hb hbVar = this.f191386d;
                        hbVar.getClass();
                        Intent intent = new Intent(context3, (Class<?>) MsgRetransmitUI.class);
                        intent.putExtra("Retr_Msg_content", hbVar.f191385g.f191708t);
                        intent.putExtra("Retr_Msg_Type", 4);
                        intent.putExtra("scene_from", 17);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireFrom$4", "lambda$onMMMenuItemSelected$0", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context3.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireFrom$4", "lambda$onMMMenuItemSelected$0", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                });
                return;
            }
            return;
        }
        if (itemId != 3) {
            if (itemId == 136 && ((gt) dbVar.f190794b.getTag()) != null) {
                if (!com.tencent.mm.sdk.platformtools.x8.J0(lbVar.f191708t)) {
                    eVarA = wn4.f.a(dbVar.f190794b.a().toString(), lbVar.f191708t, ((Integer) dbVar.f190798f.c().first).intValue(), ((Integer) dbVar.f190798f.c().second).intValue());
                    r55.t tVar6 = dbVar.f190798f;
                    if (tVar6 != null) {
                        tVar6.h();
                        r55.t tVar7 = dbVar.f190798f;
                        tVar7.H = true;
                        tVar7.I = true;
                        tVar7.f();
                    }
                }
                nx4.c cVar = this.f191384f;
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).k0(dbVar.getCurrentMsgInfo(cVar), eVarA);
                return;
            }
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, lbVar.f191708t.toString(), 1);
        BaseChattingUIFragment baseChattingUIFragment = lbVar.f191707s.f315264l;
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
