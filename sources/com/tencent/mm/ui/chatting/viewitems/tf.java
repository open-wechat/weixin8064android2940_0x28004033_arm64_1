package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class tf extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192710s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f192711t = "";

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44666x1);
        hf hfVar = new hf();
        hfVar.a(ziVar, true);
        ziVar.setTag(hfVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int itemId = menuItem.getItemId();
        if (itemId == 102) {
            String str = rn0.q.u(i8Var.j()).f347423f;
            com.tencent.mm.sdk.platformtools.b0.e(str);
            yo3.a.INSTANCE.C8(1, i8Var.P0() + "", com.tencent.mm.sdk.platformtools.x8.n0(str));
            return false;
        }
        if (itemId != 111) {
            return false;
        }
        Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", i8Var.j());
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        String strB = pz4.x0.b(i8Var);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
            intent.putExtra("weAppSourceUserName", strB);
        }
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$ChattingItemAppMsgTextTo", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$ChattingItemAppMsgTextTo", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (!nt0.s9.w(i8Var)) {
            g4Var.c(iC, 102, 0, this.f192710s.q().getString(R.string.b3m), R.raw.icons_filled_copy);
            g4Var.c(iC, 111, 0, this.f192710s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        oq4.l.g("favorite");
        g4Var.c(iC, 116, 0, this.f192710s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
        if (nt0.s9.z(i8Var)) {
            g4Var.clear();
        }
        if (!i8Var.w2() && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f192710s) && a0.F(i8Var.V0()))) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        if (!this.f192710s.D()) {
            g4Var.c(iC, 100, 0, this.f192710s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            cVar.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        String str2;
        hf hfVar = (hf) g0Var;
        this.f192710s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        int i16 = 0;
        if (qVarU != null && qVarU.f347435i == 1) {
            Bundle bundleA = com.tencent.mm.pluginsdk.ui.span.k1.a(cVar.B(), vt0.d.a(i8Var.V0()));
            Bundle bundleC = dq.c(i8Var, cVar, str);
            bundleC.putAll(bundleA);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = hfVar.f191398b.getContext();
            boolean z16 = !ef.a(i8Var);
            String str3 = qVarU.f347423f;
            int textSize = (int) hfVar.f191398b.getTextSize();
            x90.r rVar = x90.x.f421566i1;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringK = com.tencent.mm.pluginsdk.ui.span.a0.k(context, z16, str3, textSize, 4, bundleC, rVar, 0, true);
            hfVar.f191398b.c(spannableStringK, TextView.BufferType.SPANNABLE, null);
            hfVar.f191398b.setClickable(true);
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str4 = qVarU.f347415d;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str4);
            String str5 = (mVarG == null || (str2 = mVarG.field_appName) == null || str2.trim().length() <= 0) ? qVarU.G : mVarG.field_appName;
            String str6 = qVarU.f347415d;
            if (str6 == null || str6.length() <= 0 || !com.tencent.mm.ui.chatting.l5.t(str5)) {
                hfVar.f191399c.setVisibility(8);
            } else {
                hfVar.f191399c.setText(cVar.q().getString(R.string.f46858b65, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarG, str5)));
                hfVar.f191399c.setVisibility(0);
                com.tencent.mm.ui.chatting.l5.o(cVar, hfVar.f191399c, qVarU.f347415d);
                com.tencent.mm.ui.chatting.l5.s(cVar, hfVar.f191399c, qVarU.f347415d);
            }
            if (pz4.x0.c(qVarU)) {
                WxaInfo wxaInfoE = pz4.x0.e(qVarU);
                com.tencent.mm.pluginsdk.ui.chat.o8 o8Var = new com.tencent.mm.pluginsdk.ui.chat.o8();
                o8Var.f180160a = wxaInfoE;
                o8Var.f180161b = cVar.v();
                o8Var.f180162c = pz4.x0.b(i8Var);
                com.tencent.mm.ui.chatting.l5.n(cVar, hfVar.f191404h, o8Var);
                hfVar.f191404h.setVisibility(0);
                hfVar.f191405i.setText(cVar.g().getString(R.string.epp, wxaInfoE.f67121e));
                hfVar.f191406j.setImageResource(R.raw.app_brand_source_view_icon);
            } else {
                hfVar.f191404h.setVisibility(8);
            }
            if (i8Var.S0() == 2 || i8Var.S0() == 5) {
                V(hfVar, false, true);
            } else {
                V(hfVar, true, true);
            }
            R(hfVar, i8Var, cVar.r(), cVar.B(), cVar, this);
            int iJ = nt0.s9.j(i8Var);
            boolean z17 = !ef.a(i8Var);
            MMNeat7extView mMNeat7extView = hfVar.f191398b;
            gt gtVar = (gt) mMNeat7extView.getTag();
            a0.m(iJ, spannableStringK, mMNeat7extView, z17, gtVar != null ? gtVar.f180291a : null, new ff(cVar, spannableStringK));
        }
        hfVar.f191398b.setTag(new gt(i8Var, cVar.B(), hfVar, null));
        hfVar.f191398b.setTag(R.id.nwp, Boolean.TRUE);
        if (nt0.n8.b().F() && qVarU != null && qVarU.f347435i == 1) {
            if (hfVar.f191402f == null) {
                Activity activityG = this.f192710s.g();
                o55.r rVar2 = new o55.r(activityG, hfVar.f191398b);
                hfVar.f191402f = rVar2;
                rVar2.L = new qf(this, hfVar);
                boolean zM = l73.i.m(i8Var);
                boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
                o55.r rVar3 = hfVar.f191402f;
                rVar3.C = true;
                rVar3.Q = false;
                rVar3.f316751y = new rf(this, activityG, hfVar, zIsTeenMode, zM, i8Var);
                rVar3.f316750x = new sf(this, hfVar, activityG, i8Var);
            }
            if (nt0.s9.z(i8Var)) {
                hfVar.f191398b.setTag(R.id.nwp, Boolean.FALSE);
                hfVar.f191398b.setOnTouchListener(hfVar.b(this.f192710s));
                hfVar.f191398b.setOnLongClickListener(q(this.f192710s));
                return;
            }
            int i17 = nt0.s9.i(i8Var);
            if (i17 <= 0 || i17 >= r55.u.m(hfVar.f191398b).length()) {
                i17 = r55.u.m(hfVar.f191398b).length();
            }
            q0 q0VarQ = q(this.f192710s);
            r55.r rVarT = t(q0VarQ);
            r55.t tVar = hfVar.f191403g;
            if (tVar != null) {
                tVar.b();
            }
            int[] iArr = new int[2];
            MMNeat7extView mMNeat7extView2 = hfVar.f191398b;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.getLocationInWindow(iArr);
                i16 = iArr[0];
                if (i16 == 0) {
                    Rect rect = new Rect();
                    hfVar.f191398b.getGlobalVisibleRect(rect);
                    i16 = rect.left;
                }
            }
            r55.m mVar = new r55.m(hfVar.f191398b, hfVar.f191402f, rVarT, null, hfVar.b(this.f192710s));
            mVar.f342633g = R.color.a3y;
            mVar.f342634h = 18;
            mVar.f342632f = R.color.f35692j6;
            if (i16 != 0) {
                mVar.a(i16 + com.tencent.mm.ui.lk.e(hfVar.f191398b.getContext(), R.dimen.f36506cn));
            }
            r55.t tVar2 = new r55.t(mVar);
            hfVar.f191403g = tVar2;
            uf ufVar = new uf(tVar2);
            tVar2.f342662d = new of(this);
            q0VarQ.f192130i = new pf(this, hfVar);
            tVar2.f342683y = i17;
            tVar2.R = ufVar;
        }
    }
}
