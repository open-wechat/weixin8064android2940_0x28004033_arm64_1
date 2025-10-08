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
public class ad implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rc f190590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f190591e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190592f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190593g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tc f190594h;

    public ad(tc tcVar, rc rcVar, Context context, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f190594h = tcVar;
        this.f190590d = rcVar;
        this.f190591e = context;
        this.f190592f = cVar;
        this.f190593g = i8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        bm0 bm0Var;
        gt gtVar;
        gt gtVar2;
        tc tcVar = this.f190594h;
        tcVar.f192659w = i16;
        tcVar.f192658v = menuItem.getItemId();
        int itemId = menuItem.getItemId();
        wn4.e eVarA = null;
        final Context context = this.f190591e;
        rc rcVar = this.f190590d;
        if (itemId == 0) {
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            CharSequence charSequence = tcVar.f192656t;
            com.tencent.mm.sdk.platformtools.b0.d(context2, charSequence, charSequence, null);
            r55.t tVar = rcVar.f192276j;
            if (tVar != null) {
                tVar.h();
                r55.t tVar2 = rcVar.f192276j;
                tVar2.H = true;
                tVar2.I = true;
                tVar2.f();
            }
            dq.g(context);
            return;
        }
        if (itemId == 1) {
            r55.t tVar3 = rcVar.f192276j;
            if (tVar3 != null) {
                r55.r rVar = tVar3.f342665g;
                if (rVar != null) {
                    rVar.d();
                }
                r55.t tVar4 = rcVar.f192276j;
                tVar4.H = true;
                tVar4.f();
                rcVar.f192276j.i(0, rcVar.f192268b.a().length());
                rcVar.f192276j.k();
                rcVar.f192276j.n();
                r55.r rVar2 = rcVar.f192276j.f342665g;
                if (rVar2 != null) {
                    rVar2.e();
                    return;
                }
                return;
            }
            return;
        }
        if (itemId == 2) {
            gt gtVar3 = (gt) rcVar.f192268b.getTag();
            if (gtVar3 != null) {
                com.tencent.mm.ui.chatting.manager.z.a(gtVar3.f180291a, context, new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.ad$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context3 = context;
                        ad adVar = this.f190595d;
                        adVar.getClass();
                        Intent intent = new Intent(context3, (Class<?>) MsgRetransmitUI.class);
                        intent.putExtra("Retr_Msg_content", adVar.f190594h.f192656t);
                        intent.putExtra("Retr_Msg_Type", 4);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$6", "lambda$onMMMenuItemSelected$0", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context3.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$6", "lambda$onMMMenuItemSelected$0", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                });
                return;
            }
            return;
        }
        if (itemId == 3) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, tcVar.f192656t.toString(), 1);
            BaseChattingUIFragment baseChattingUIFragment = tcVar.f192655s.f315264l;
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212566j = baseChattingUIFragment;
            d4Var.f212569m = 43;
            tl0 tl0Var = d4Var.f212557a;
            if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null && (gtVar = (gt) rcVar.f192268b.getTag()) != null) {
                bm0Var.e(gtVar.f180291a.V0());
                bm0Var.j(nt0.w1.s());
                doFavoriteEvent.e();
            }
            r55.t tVar5 = rcVar.f192276j;
            if (tVar5 != null) {
                tVar5.h();
                r55.t tVar6 = rcVar.f192276j;
                tVar6.H = true;
                tVar6.I = true;
                tVar6.f();
                return;
            }
            return;
        }
        if (itemId != 4) {
            if (itemId == 136 && (gtVar2 = (gt) rcVar.f192268b.getTag()) != null) {
                if (!com.tencent.mm.sdk.platformtools.x8.J0(tcVar.f192656t)) {
                    eVarA = wn4.f.a(rcVar.f192268b.a().toString(), tcVar.f192656t, ((Integer) rcVar.f192276j.c().first).intValue(), ((Integer) rcVar.f192276j.c().second).intValue());
                    ae.a(rcVar);
                }
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) this.f190592f.f315255c.a(hx4.k0.class))).k0(gtVar2.f180291a, eVarA);
                return;
            }
            return;
        }
        String str = "65_" + nt0.kc.c();
        String string = tcVar.f192656t.toString();
        this.f190594h.z(this.f190592f, this.f190593g, 2, !com.tencent.mm.sdk.platformtools.x8.K0(((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).da(string)), string, true, str, 3);
        mh4.d2 d2Var = new mh4.d2();
        d2Var.f305075a = context;
        d2Var.f305076b = 65;
        d2Var.f305078d = string;
        d2Var.f305079e = str;
        d2Var.f305080f = true;
        d2Var.f305083i = false;
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
    }
}
