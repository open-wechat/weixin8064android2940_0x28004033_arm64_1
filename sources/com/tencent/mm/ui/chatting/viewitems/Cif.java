package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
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
import java.util.HashMap;

/* renamed from: com.tencent.mm.ui.chatting.viewitems.if, reason: invalid class name */
/* loaded from: classes7.dex */
public class Cif extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191489s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f191490t = "";

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44615vg);
        hf hfVar = new hf();
        hfVar.a(ziVar, true);
        ziVar.setTag(hfVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var) {
        int itemId = menuItem.getItemId();
        if (itemId != 102) {
            if (itemId != 111) {
                return false;
            }
            com.tencent.mm.ui.chatting.manager.z.a(i8Var, cVar.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.if$$a
                @Override // java.lang.Runnable
                public final void run() {
                    nx4.c cVar2 = cVar;
                    Intent intent = new Intent(cVar2.g(), (Class<?>) MsgRetransmitUI.class);
                    boolean zB = cVar2.B();
                    com.tencent.mm.storage.i8 i8Var2 = i8Var;
                    intent.putExtra("Retr_Msg_content", nt0.g9.l(zB, i8Var2.j(), i8Var2.J0()));
                    intent.putExtra("Retr_Msg_Type", 2);
                    intent.putExtra("Retr_Msg_Id", i8Var2.getMsgId());
                    intent.putExtra("Retr_MsgTalker", i8Var2.V0());
                    String strB = pz4.x0.b(i8Var2);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                        intent.putExtra("weAppSourceUserName", strB);
                    }
                    intent.putExtra("scene_from", 17);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(cVar2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$ChattingItemAppMsgTextFrom", "lambda$onContextItemSelected$0", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cVar2.W((Intent) arrayList.get(0));
                    ie0.a.f(cVar2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgText$ChattingItemAppMsgTextFrom", "lambda$onContextItemSelected$0", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            });
            return false;
        }
        String str = rn0.q.u(nt0.g9.l(cVar.A(), i8Var.j(), i8Var.J0())).f347423f;
        com.tencent.mm.sdk.platformtools.b0.e(str);
        yo3.a.INSTANCE.C8(1, i8Var.P0() + "", com.tencent.mm.sdk.platformtools.x8.n0(str));
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (!nt0.s9.w(i8Var)) {
            g4Var.c(iC, 102, 0, this.f191489s.q().getString(R.string.b3m), R.raw.icons_filled_copy);
            g4Var.c(iC, 111, 0, this.f191489s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        oq4.l.g("favorite");
        g4Var.c(iC, 116, 0, this.f191489s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
        if (nt0.s9.z(i8Var)) {
            g4Var.clear();
        }
        if (this.f191489s.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, this.f191489s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        int i16;
        com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr;
        String str2;
        this.f191489s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        hf hfVar = (hf) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null && qVarU.f347435i == 1) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str3 = qVarU.f347415d;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str3);
            String str4 = (mVarG == null || (str2 = mVarG.field_appName) == null || str2.trim().length() <= 0) ? qVarU.G : mVarG.field_appName;
            String str5 = qVarU.f347415d;
            if (str5 == null || str5.length() <= 0 || !com.tencent.mm.ui.chatting.l5.t(str4)) {
                hfVar.f191399c.setVisibility(8);
            } else {
                hfVar.f191399c.setText(cVar.q().getString(R.string.f46858b65, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarG, str4)));
                hfVar.f191399c.setVisibility(0);
                com.tencent.mm.ui.chatting.l5.o(cVar, hfVar.f191399c, qVarU.f347415d);
                com.tencent.mm.ui.chatting.l5.s(cVar, hfVar.f191399c, qVarU.f347415d);
                TextView textView = hfVar.f191399c;
                Drawable drawable = com.tencent.mm.ui.oj.C() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getDrawable(R.raw.spannable_app_brand_link_logo_dark) : com.tencent.mm.sdk.platformtools.a3.f181960a.getDrawable(R.raw.spannable_app_brand_link_logo);
                if (drawable != null) {
                    int dimension = (int) cVar.q().getDimension(R.dimen.f36742ja);
                    drawable.setBounds(0, 0, dimension, dimension);
                    textView.setCompoundDrawables(drawable, null, null, null);
                }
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
            String str6 = qVarU.f347495x;
            if (str6 == null || str6.length() <= 0) {
                hfVar.f191400d.setVisibility(8);
            } else {
                C(cVar, hfVar.f191400d, gt.a(qVarU.f347495x));
                hfVar.f191400d.setVisibility(0);
            }
            hfVar.f191398b.setClickable(true);
            Bundle bundleA = com.tencent.mm.pluginsdk.ui.span.k1.a(cVar.B(), vt0.d.a(i8Var.V0()));
            Bundle bundleC = dq.c(i8Var, cVar, str);
            bundleC.putAll(bundleA);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = hfVar.f191398b.getContext();
            boolean z16 = !ef.a(i8Var);
            String str7 = qVarU.f347423f;
            int textSize = (int) hfVar.f191398b.getTextSize();
            x90.r rVar = x90.x.f421566i1;
            int i17 = 10;
            int i18 = com.tencent.mm.storage.d3.G3(i8Var.G0()) ? 10 : 0;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringK = com.tencent.mm.pluginsdk.ui.span.a0.k(context, z16, str7, textSize, 1, bundleC, rVar, i18, true);
            hfVar.f191398b.c(spannableStringK, TextView.BufferType.SPANNABLE, null);
            final String str8 = "yuanbao_text_link";
            final lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            final ArrayList arrayList = new ArrayList(4);
            if (com.tencent.mm.storage.d3.G3(cVar.v()) && !TextUtils.isEmpty(spannableStringK) && (x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannableStringK.getSpans(0, spannableStringK.length(), com.tencent.mm.pluginsdk.ui.span.x0.class)) != null && x0VarArr.length != 0) {
                int length = x0VarArr.length;
                int i19 = 0;
                while (i19 < length) {
                    com.tencent.mm.pluginsdk.ui.span.x0 x0Var = x0VarArr[i19];
                    if (x0Var.getHrefInfo().f426049n == i17) {
                        String strE = x0Var.getHrefInfo().e();
                        if (strE.startsWith("weixin://chatbot/")) {
                            Uri uri = Uri.parse(strE);
                            if ("/SetRedEnvelopeCover".equals(uri.getPath())) {
                                arrayList.add(uri);
                            }
                        }
                    }
                    i19++;
                    i17 = 10;
                }
            }
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.ef$$a
                @Override // java.lang.Runnable
                public final void run() {
                    for (Uri uri2 : arrayList) {
                        HashMap map = new HashMap(16);
                        f4.d[] dVarArr = new f4.d[4];
                        nx4.c cVar2 = cVar;
                        dVarArr[0] = new f4.d("chat_name", cVar2.v());
                        dVarArr[1] = new f4.d("enter_sessionid", cVar2.f315269q);
                        dVarArr[2] = new f4.d("enter_type", Integer.valueOf(bw.f0.a(cVar2.k())));
                        com.tencent.mm.storage.i8 i8Var2 = i8Var;
                        dVarArr[3] = new f4.d("msgid", Long.valueOf(i8Var2 != null ? i8Var2.P0() : 0L));
                        ((kq1.a) vVar).yc(str8, "view_exp", v55.z.a(map, dVarArr), 34004);
                    }
                }
            }, "yb_txt_link_exp_rpt");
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
                Activity activityG = this.f191489s.g();
                o55.r rVar2 = new o55.r(activityG, hfVar.f191398b);
                hfVar.f191402f = rVar2;
                rVar2.L = new lf(this, hfVar);
                boolean zM = l73.i.m(i8Var);
                boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
                o55.r rVar3 = hfVar.f191402f;
                rVar3.C = true;
                rVar3.Q = false;
                rVar3.f316751y = new mf(this, activityG, hfVar, zIsTeenMode, zM, i8Var);
                rVar3.f316750x = new nf(this, hfVar, activityG, i8Var);
            }
            if (nt0.s9.z(i8Var)) {
                hfVar.f191398b.setTag(R.id.nwp, Boolean.FALSE);
                hfVar.f191398b.setOnTouchListener(hfVar.b(this.f191489s));
                hfVar.f191398b.setOnLongClickListener(q(this.f191489s));
                return;
            }
            int i26 = nt0.s9.i(i8Var);
            if (i26 <= 0 || i26 >= r55.u.m(hfVar.f191398b).length()) {
                i26 = r55.u.m(hfVar.f191398b).length();
            }
            q0 q0VarQ = q(this.f191489s);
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
            } else {
                i16 = 0;
            }
            r55.m mVar = new r55.m(hfVar.f191398b, hfVar.f191402f, rVarT, null, hfVar.b(this.f191489s));
            mVar.f342633g = R.color.a3y;
            mVar.f342634h = 18;
            mVar.f342632f = R.color.f35692j6;
            if (i16 != 0) {
                mVar.a(i16 + com.tencent.mm.ui.lk.e(hfVar.f191398b.getContext(), R.dimen.f36506cn));
            }
            r55.t tVar2 = new r55.t(mVar);
            hfVar.f191403g = tVar2;
            uf ufVar = new uf(tVar2);
            tVar2.f342662d = new jf(this);
            q0VarQ.f192130i = new kf(this, hfVar);
            tVar2.f342683y = i26;
            tVar2.R = ufVar;
        }
    }
}
