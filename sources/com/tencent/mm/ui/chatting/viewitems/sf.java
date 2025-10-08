package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.mmdata.rpt.ShareMsgClipStruct;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class sf implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ hf f192391d;

    /* renamed from: e */
    public final /* synthetic */ Context f192392e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192393f;

    /* renamed from: g */
    public final /* synthetic */ tf f192394g;

    public sf(tf tfVar, hf hfVar, Context context, com.tencent.mm.storage.i8 i8Var) {
        this.f192394g = tfVar;
        this.f192391d = hfVar;
        this.f192392e = context;
        this.f192393f = i8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        bm0 bm0Var;
        gt gtVar;
        int itemId = menuItem.getItemId();
        wn4.e eVarA = null;
        tf tfVar = this.f192394g;
        hf hfVar = this.f192391d;
        if (itemId == 0) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            CharSequence charSequence = tfVar.f192711t;
            com.tencent.mm.sdk.platformtools.b0.d(context, charSequence, charSequence, null);
            r55.t tVar = hfVar.f191403g;
            if (tVar != null) {
                tVar.h();
                r55.t tVar2 = hfVar.f191403g;
                tVar2.H = true;
                tVar2.I = true;
                tVar2.f();
            }
            Activity activityG = tfVar.f192710s.g();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG);
            b4Var.f198353c = tfVar.f192710s.g().getResources().getString(R.string.st);
            b4Var.c();
            try {
                gt gtVar2 = (gt) hfVar.f191398b.getTag();
                if (gtVar2 != null) {
                    String strL0 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) tfVar.f192710s.f315255c.a(hx4.z1.class))).l0(gtVar2.f180291a, false);
                    ShareMsgClipStruct shareMsgClipStruct = new ShareMsgClipStruct();
                    shareMsgClipStruct.f57424d = gtVar2.f180291a.P0();
                    shareMsgClipStruct.f57426f = strL0.length();
                    shareMsgClipStruct.f57425e = tfVar.f192711t.length();
                    shareMsgClipStruct.f57427g = nt0.s9.i(gtVar2.f180291a);
                    shareMsgClipStruct.k();
                    return;
                }
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgTextTo", "report occur exception! %s", e16.getMessage());
                return;
            }
        }
        if (itemId == 1) {
            r55.t tVar3 = hfVar.f191403g;
            if (tVar3 != null) {
                r55.r rVar = tVar3.f342665g;
                if (rVar != null) {
                    rVar.d();
                }
                r55.t tVar4 = hfVar.f191403g;
                tVar4.H = true;
                tVar4.f();
                hfVar.f191403g.i(0, hfVar.f191398b.a().length());
                hfVar.f191403g.k();
                r55.t tVar5 = hfVar.f191403g;
                if (tVar5.f342667i) {
                    tVar5.f342667i = false;
                    tVar5.j(Boolean.TRUE);
                }
                hfVar.f191403g.n();
                r55.r rVar2 = hfVar.f191403g.f342665g;
                if (rVar2 != null) {
                    rVar2.e();
                    return;
                }
                return;
            }
            return;
        }
        Context context2 = this.f192392e;
        com.tencent.mm.storage.i8 i8Var = this.f192393f;
        if (itemId == 2) {
            Intent intent = new Intent(context2, (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_MsgTalker", i8Var.V0());
            intent.putExtra("Retr_Msg_content", tfVar.f192711t);
            intent.putExtra("Retr_Msg_Type", 4);
            intent.putExtra("scene_from", 17);
            Context context3 = this.f192392e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$ChattingItemAppMsgTextTo$5", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$ChattingItemAppMsgTextTo$5", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (itemId == 3) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, tfVar.f192711t.toString(), 1);
            BaseChattingUIFragment baseChattingUIFragment = tfVar.f192710s.f315264l;
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212566j = baseChattingUIFragment;
            d4Var.f212569m = 43;
            tl0 tl0Var = d4Var.f212557a;
            if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null && (gtVar = (gt) hfVar.f191398b.getTag()) != null) {
                bm0Var.e(nt0.w1.s());
                bm0Var.j(gtVar.f180291a.V0());
                doFavoriteEvent.e();
            }
            r55.t tVar6 = hfVar.f191403g;
            if (tVar6 != null) {
                tVar6.h();
                r55.t tVar7 = hfVar.f191403g;
                tVar7.H = true;
                tVar7.I = true;
                tVar7.f();
                return;
            }
            return;
        }
        if (itemId != 4) {
            if (itemId == 136 && ((gt) hfVar.f191398b.getTag()) != null) {
                if (!com.tencent.mm.sdk.platformtools.x8.J0(tfVar.f192711t)) {
                    eVarA = wn4.f.a(hfVar.f191398b.a().toString(), tfVar.f192711t, ((Integer) hfVar.f191403g.c().first).intValue(), ((Integer) hfVar.f191403g.c().second).intValue());
                    r55.t tVar8 = hfVar.f191403g;
                    if (tVar8 != null) {
                        tVar8.h();
                        r55.t tVar9 = hfVar.f191403g;
                        tVar9.H = true;
                        tVar9.I = true;
                        tVar9.f();
                    }
                }
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) tfVar.f192710s.f315255c.a(hx4.k0.class))).k0(i8Var, eVarA);
                return;
            }
            return;
        }
        String str = "65_" + nt0.kc.c();
        String string = tfVar.f192711t.toString();
        tfVar.z(tfVar.f192710s, this.f192393f, 2, !com.tencent.mm.sdk.platformtools.x8.K0(((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).da(string)), string, true, str, 3);
        mh4.d2 d2Var = new mh4.d2();
        d2Var.f305075a = context2;
        d2Var.f305076b = 65;
        d2Var.f305078d = string;
        d2Var.f305079e = str;
        d2Var.f305080f = true;
        d2Var.f305083i = false;
        d2Var.f305090p = true;
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
    }
}
