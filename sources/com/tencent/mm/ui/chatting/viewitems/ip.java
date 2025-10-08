package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.HashMap;

/* loaded from: classes7.dex */
public abstract class ip extends a0 implements com.tencent.neattextview.textview.view.f {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191522s;

    /* renamed from: t, reason: collision with root package name */
    public bq f191523t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f191524u = "";

    /* renamed from: v, reason: collision with root package name */
    public int f191525v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f191526w = -1;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44589ul);
        cq cqVar = new cq();
        cqVar.a(ziVar, true);
        ziVar.setTag(cqVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0187  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.CharSequence] */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean L(android.view.MenuItem r16, final nx4.c r17, com.tencent.mm.ui.chatting.viewitems.gt r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ip.L(android.view.MenuItem, nx4.c, com.tencent.mm.ui.chatting.viewitems.gt):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (!i8Var.a3() && !i8Var.W2() && i8Var.getType() != 1107296305) {
            return true;
        }
        iq iqVar = (iq) view.getTag();
        int iC = iqVar.c();
        int i16 = iqVar.R;
        if (i16 == 1) {
            if (i8Var.a3()) {
                if (gx2.g.G(i8Var)) {
                    g4Var.c(iC, 151, 0, this.f191522s.q().getString(R.string.fsr), R.raw.icons_filled_continued_form);
                }
                if (!nt0.s9.x(i8Var) && !nt0.s9.w(i8Var)) {
                    g4Var.c(iC, 102, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
                }
            }
            if (!nt0.s9.x(i8Var) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 108, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (!this.f191522s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
            if (com.tencent.mm.app.plugin.k.a() && com.tencent.mm.plugin.record.ui.k2.b(i8Var.j())) {
                if (i8Var.l2() && i8Var.e2()) {
                    g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                } else {
                    g4Var.c(iC, 124, 0, view.getContext().getString(R.string.b4a), R.raw.icons_filled_translate);
                }
            }
            if (nt0.s9.z(i8Var) || nt0.s9.j(i8Var) == 4) {
                g4Var.clear();
                if (!this.f191522s.D()) {
                    g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
                }
            }
        } else if (i16 == 2) {
            g4Var.c(iC, 141, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            oq4.l.g("favorite");
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (com.tencent.mm.app.plugin.k.a() && i8Var.l2() && i8Var.e2()) {
                g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                g4Var.c(iC, 164, 0, view.getContext().getString(R.string.lsg), R.raw.language_transfer_filled);
                g4Var.c(iC, 152, 0, view.getContext().getString(R.string.b3s), R.raw.icons_filled_feedback_error);
            }
            g4Var.c(iC, 4, 0, view.getContext().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
            return false;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (view instanceof MMTextView) {
            ez4.d dVarA = ez4.d.a();
            CharSequence text = ((MMTextView) view).getText();
            dVarA.getClass();
            ez4.d.b(text, i8Var, 1);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return cVar.B();
    }

    public String Z(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        String strA = nt0.k2.a("" + i8Var.P0());
        nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
        i2VarC.i("prePublishId", "msg_" + i8Var.P0());
        i2VarC.i("preUsername", w(this.f191522s, i8Var));
        i2VarC.i("preChatName", v(this.f191522s, i8Var));
        return strA;
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        String strL0;
        if (wb.b(view)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTextFromBase", "onDoubleTap solitaire fold double click", null);
            return true;
        }
        if (com.tencent.mm.ui.fk.f195511c.a()) {
            return true;
        }
        Intent intent = new Intent(this.f191522s.g(), (Class<?>) TextPreviewUI.class);
        intent.addFlags(67108864);
        if (view.getTag() instanceof iq) {
            final iq iqVar = (iq) view.getTag();
            Long lValueOf = Long.valueOf(iqVar.f180291a.getMsgId());
            intent.putExtra("Chat_Msg_Id", lValueOf);
            intent.putExtra("Chat_User", iqVar.f180291a.V0());
            if (((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) this.f191522s.f315255c.a(hx4.w1.class))).f187615e == lValueOf.longValue() || ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) this.f191522s.f315255c.a(hx4.w1.class))).f187616f == lValueOf.longValue()) {
                ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) this.f191522s.f315255c.a(hx4.w1.class))).s0(this.f191522s, true);
            }
            if (((com.tencent.mm.ui.chatting.component.t9) ((hx4.n0) this.f191522s.f315255c.a(hx4.n0.class))).i0(iqVar.f180291a)) {
                strL0 = ((MMNeat7extView) view).a().toString();
            } else {
                strL0 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) this.f191522s.f315255c.a(hx4.z1.class))).l0(iqVar.f180291a, iqVar.R == 2);
            }
            intent.putExtra("key_chat_text", strL0);
            intent.putExtra("key_chat_from", view.getContext().getClass().getName());
            intent.putExtra("is_group_chat", this.f191522s.B());
            oq4.l.q(this.f191522s.f315256d, intent, 1010, new oq4.g() { // from class: com.tencent.mm.ui.chatting.viewitems.ip$$b
                @Override // oq4.g
                public final void onActivityResult(int i16, int i17, Intent intent2) throws Resources.NotFoundException {
                    ip ipVar = this.f191529a;
                    ipVar.getClass();
                    if (i16 == 1010 && i17 == 101) {
                        Object objA = m45.d.a(intent2, "kPartialQuoteContent");
                        ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) ipVar.f191522s.f315255c.a(hx4.k0.class))).k0(iqVar.f180291a, objA instanceof wn4.e ? (wn4.e) objA : null);
                    }
                }
            });
            tw4.f.h(view.getContext());
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(iqVar.f180291a.V0(), 1);
            com.tencent.mm.storage.i8 i8Var = iqVar.f180291a;
            if (com.tencent.mm.storage.d3.G3(i8Var.V0())) {
                rn0.q qVarU = rn0.q.u(i8Var.j());
                int i16 = qVarU != null ? qVarU.f347435i : 0;
                HashMap map = new HashMap();
                map.put("msgid", Long.valueOf(i8Var.P0()));
                map.put("msgtype", Integer.valueOf(i8Var.getType()));
                map.put("submsgtype", Integer.valueOf(i16));
                map.put("chat_name", i8Var.V0());
                map.put("enter_sessionid", this.f191522s.f315269q);
                map.put("enter_type", Integer.valueOf(bw.f0.a(this.f191522s.k())));
                map.put("fromtype", Integer.valueOf(i8Var.J0() == 1 ? 1 : 11));
                map.put("view_id", "yuanbao_msg_details");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new wp(i8Var);
    }
}
