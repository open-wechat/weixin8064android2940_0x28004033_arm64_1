package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.mmdata.rpt.ShareMsgClipStruct;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class vp implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cq f192907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f192908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pp f192910g;

    public vp(pp ppVar, cq cqVar, Context context, com.tencent.mm.storage.i8 i8Var) {
        this.f192910g = ppVar;
        this.f192907d = cqVar;
        this.f192908e = context;
        this.f192909f = i8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        bm0 bm0Var;
        gt gtVar;
        gt gtVar2;
        pp ppVar = this.f192910g;
        ppVar.f192105w = i16;
        ppVar.f192104v = menuItem.getItemId();
        int itemId = menuItem.getItemId();
        wn4.e eVarA = null;
        Context context = this.f192908e;
        cq cqVar = this.f192907d;
        if (itemId == 0) {
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            CharSequence charSequence = ppVar.f192103u;
            com.tencent.mm.sdk.platformtools.b0.d(context2, charSequence, charSequence, null);
            r55.t tVar = cqVar.f190755i;
            if (tVar != null) {
                tVar.h();
                r55.t tVar2 = cqVar.f190755i;
                tVar2.H = true;
                tVar2.I = true;
                tVar2.f();
            }
            dq.g(context);
            try {
                gt gtVar3 = (gt) cqVar.f190748b.getTag();
                if (gtVar3 != null) {
                    String strL0 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) ppVar.f192101s.f315255c.a(hx4.z1.class))).l0(gtVar3.f180291a, false);
                    ShareMsgClipStruct shareMsgClipStruct = new ShareMsgClipStruct();
                    shareMsgClipStruct.f57424d = gtVar3.f180291a.P0();
                    shareMsgClipStruct.f57426f = strL0.length();
                    shareMsgClipStruct.f57425e = ppVar.f192103u.length();
                    shareMsgClipStruct.f57427g = nt0.s9.i(gtVar3.f180291a);
                    shareMsgClipStruct.k();
                    dq.a(gtVar3.f180291a, 3, ppVar.f192103u.length());
                    return;
                }
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemTextToBase", "report occur exception! %s", e16.getMessage());
                return;
            }
        }
        if (itemId == 1) {
            r55.t tVar3 = cqVar.f190755i;
            if (tVar3 != null) {
                r55.r rVar = tVar3.f342665g;
                if (rVar != null) {
                    rVar.d();
                }
                r55.t tVar4 = cqVar.f190755i;
                tVar4.H = true;
                tVar4.f();
                cqVar.f190755i.i(0, cqVar.f190748b.a().length());
                cqVar.f190755i.k();
                r55.t tVar5 = cqVar.f190755i;
                if (tVar5.f342667i) {
                    tVar5.f342667i = false;
                    tVar5.j(Boolean.TRUE);
                }
                cqVar.f190755i.n();
                r55.r rVar2 = cqVar.f190755i.f342665g;
                if (rVar2 != null) {
                    rVar2.e();
                    return;
                }
                return;
            }
            return;
        }
        com.tencent.mm.storage.i8 i8Var = this.f192909f;
        if (itemId == 2) {
            dq.a(i8Var, 4, 0);
            Intent intent = new Intent(context, (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_MsgTalker", i8Var.V0());
            intent.putExtra("Retr_Msg_content", ppVar.f192103u);
            intent.putExtra("Retr_Msg_Type", 4);
            intent.putExtra("scene_from", 17);
            Context context3 = this.f192908e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase$ChattingItemTextToBase$6", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase$ChattingItemTextToBase$6", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (itemId == 3) {
            dq.a(i8Var, 5, 0);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, ppVar.f192103u.toString(), 1);
            BaseChattingUIFragment baseChattingUIFragment = ppVar.f192101s.f315264l;
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212566j = baseChattingUIFragment;
            d4Var.f212569m = 43;
            tl0 tl0Var = d4Var.f212557a;
            if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null && (gtVar = (gt) cqVar.f190748b.getTag()) != null) {
                bm0Var.e(nt0.w1.s());
                bm0Var.j(gtVar.f180291a.V0());
                doFavoriteEvent.e();
            }
            r55.t tVar6 = cqVar.f190755i;
            if (tVar6 != null) {
                tVar6.h();
                r55.t tVar7 = cqVar.f190755i;
                tVar7.H = true;
                tVar7.I = true;
                tVar7.f();
                return;
            }
            return;
        }
        if (itemId == 4) {
            String str = "65_" + nt0.kc.c();
            String string = ppVar.f192103u.toString();
            mh4.d2 d2Var = new mh4.d2();
            d2Var.f305075a = context;
            d2Var.f305076b = 65;
            d2Var.f305078d = string;
            d2Var.f305079e = str;
            d2Var.f305080f = true;
            d2Var.f305083i = false;
            d2Var.f305090p = true;
            ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
            return;
        }
        if (itemId == 136 && (gtVar2 = (gt) cqVar.f190748b.getTag()) != null) {
            CharSequence charSequenceA = cqVar.f190748b.a();
            if (!com.tencent.mm.sdk.platformtools.x8.J0(ppVar.f192103u)) {
                eVarA = wn4.f.a(charSequenceA.toString(), ppVar.f192103u, ((Integer) cqVar.f190755i.c().first).intValue(), ((Integer) cqVar.f190755i.c().second).intValue());
                r55.t tVar8 = cqVar.f190755i;
                if (tVar8 != null) {
                    tVar8.h();
                    r55.t tVar9 = cqVar.f190755i;
                    tVar9.H = true;
                    tVar9.I = true;
                    tVar9.f();
                }
            }
            ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) ppVar.f192101s.f315255c.a(hx4.k0.class))).k0(gtVar2.f180291a, eVarA);
        }
    }
}
