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
import org.json.JSONException;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class oq implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f192014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192015e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192016f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f192017g;

    public oq(nr nrVar, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, Context context) {
        this.f192014d = nrVar;
        this.f192015e = i8Var;
        this.f192016f = cVar;
        this.f192017g = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        nr nrVar = this.f192014d;
        String string = nrVar.f191926n.toString();
        int itemId = menuItem.getItemId();
        com.tencent.mm.storage.i8 i8Var = this.f192015e;
        if (itemId == 0) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.b0.e(string);
            }
            or.d(8, i8Var);
            r55.t tVar = nrVar.f191925m;
            if (tVar != null) {
                tVar.h();
                nrVar.f191925m.d();
                r55.t tVar2 = nrVar.f191925m;
                tVar2.H = true;
                tVar2.I = true;
                tVar2.f();
                return;
            }
            return;
        }
        if (itemId == 1) {
            r55.t tVar3 = nrVar.f191925m;
            if (tVar3 != null) {
                r55.r rVar = tVar3.f342665g;
                if (rVar != null) {
                    rVar.d();
                }
                r55.t tVar4 = nrVar.f191925m;
                tVar4.H = true;
                tVar4.f();
                nrVar.f191925m.i(0, nrVar.f191921i.getContentView().a().length());
                nrVar.f191925m.k();
                r55.t tVar5 = nrVar.f191925m;
                if (tVar5.f342667i) {
                    tVar5.f342667i = false;
                    tVar5.j(Boolean.TRUE);
                }
                nrVar.f191925m.n();
                r55.r rVar2 = nrVar.f191925m.f342665g;
                if (rVar2 != null) {
                    rVar2.e();
                    return;
                }
                return;
            }
            return;
        }
        nx4.c cVar = this.f192016f;
        if (itemId == 2) {
            Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
            if (i8Var.W2()) {
                intent.putExtra("Retr_Msg_content", string);
                intent.putExtra("Retr_Msg_Type", 6);
            } else {
                intent.putExtra("Retr_Msg_content", string);
                intent.putExtra("Retr_Msg_Type", 4);
            }
            nx4.c cVar2 = this.f192016f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(cVar2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$13", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cVar2.W((Intent) arrayList.get(0));
            ie0.a.f(cVar2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$13", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            or.d(9, i8Var);
            r55.t tVar6 = nrVar.f191925m;
            if (tVar6 != null) {
                tVar6.h();
                nrVar.f191925m.d();
                return;
            }
            return;
        }
        if (itemId == 3) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, string, 1);
            BaseChattingUIFragment baseChattingUIFragment = cVar.f315264l;
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212566j = baseChattingUIFragment;
            d4Var.f212569m = 43;
            tl0 tl0Var = d4Var.f212557a;
            if (tl0Var != null) {
                bm0 bm0Var = tl0Var.f410836d;
                if (bm0Var != null) {
                    bm0Var.e(nt0.w1.s());
                    bm0Var.j(i8Var.V0());
                    doFavoriteEvent.e();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemVoice", "transform text fav failed", null);
            }
            or.d(10, i8Var);
            r55.t tVar7 = nrVar.f191925m;
            if (tVar7 != null) {
                tVar7.h();
                nrVar.f191925m.d();
                return;
            }
            return;
        }
        if (itemId != 4) {
            return;
        }
        String str = "65_" + nt0.kc.c();
        String string2 = nrVar.f191926n.toString();
        ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).da(string2);
        mh4.d2 d2Var = new mh4.d2();
        d2Var.f305075a = this.f192017g;
        d2Var.f305076b = 65;
        d2Var.f305078d = string2;
        d2Var.f305079e = str;
        d2Var.f305080f = true;
        d2Var.f305083i = false;
        d2Var.f305090p = true;
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
        r55.t tVar8 = nrVar.f191925m;
        if (tVar8 != null) {
            tVar8.h();
            nrVar.f191925m.d();
        }
    }
}
