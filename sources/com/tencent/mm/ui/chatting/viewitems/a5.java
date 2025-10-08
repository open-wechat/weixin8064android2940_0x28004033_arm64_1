package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class a5 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190580s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) throws Resources.NotFoundException {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44642wb);
        y4 y4Var = new y4();
        y4Var.a(ziVar, false);
        ziVar.setTag(y4Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (nt0.s9.z(i8Var)) {
            g4Var.clear();
        }
        g4Var.c(iC, 100, 0, this.f190580s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            rn0.b bVar = (rn0.b) qVarU.x(rn0.b.class);
            if (com.tencent.mm.sdk.platformtools.x8.K0(bVar.C)) {
                String str = com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347429g1) ? qVarU.f347439j : qVarU.f347429g1;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", str);
                    intent.putExtra("msgUsername", w(cVar, i8Var));
                    intent.putExtra("geta8key_username", cVar.v());
                    oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
                }
            } else {
                b5.b(bVar.C, w(cVar, i8Var), cVar.v(), cVar.g());
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException {
        this.f190580s = cVar;
        y4 y4Var = (y4) g0Var;
        i8Var.j();
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            b5.a(g0Var.clickArea, qVarU, "MicroMsg.ChattingItemAppMsgC2CNewTo", true, y4Var);
            y4Var.f193086c.setTypeface(Typeface.defaultFromStyle(0));
            cVar.g().getResources().getDimensionPixelSize(R.dimen.f36735j3);
            cVar.g().getResources().getDimensionPixelSize(R.dimen.f37020rc);
            y4Var.clickArea.setPadding(0, 0, 0, 0);
            y4Var.resetChatBubbleWidth(y4Var.clickArea, y4Var.f193089f);
            rn0.b bVar = (rn0.b) qVarU.x(rn0.b.class);
            String str2 = i8Var.J0() == 1 ? bVar.f347195g : bVar.f347194f;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                str2 = qVarU.f347427g;
                y4Var.f193086c.setSingleLine(false);
                y4Var.f193086c.setMaxLines(3);
            } else {
                y4Var.f193086c.setSingleLine(true);
            }
            y4Var.f193086c.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(cVar.g(), str2, y4Var.f193090g));
            y4Var.f193086c.setTextSize(0, y4Var.f193090g);
            if (com.tencent.mm.ui.oj.C()) {
                long jU = com.tencent.mm.sdk.platformtools.x8.U(bVar.f347209u, -1L);
                if (jU >= 0) {
                    y4Var.f193086c.setTextColor((int) jU);
                }
            } else {
                long jU2 = com.tencent.mm.sdk.platformtools.x8.U(bVar.f347196h, -1L);
                if (jU2 >= 0) {
                    y4Var.f193086c.setTextColor((int) jU2);
                }
            }
            y4Var.f193087d.setText(i8Var.J0() == 1 ? bVar.f347199k : bVar.f347200l);
            if (com.tencent.mm.ui.oj.C()) {
                long jU3 = com.tencent.mm.sdk.platformtools.x8.U(bVar.f347211w, -1L);
                if (jU3 >= 0) {
                    y4Var.f193087d.setTextColor((int) jU3);
                }
            } else {
                long jU4 = com.tencent.mm.sdk.platformtools.x8.U(bVar.f347201m, -1L);
                if (jU4 >= 0) {
                    y4Var.f193087d.setTextColor((int) jU4);
                }
            }
            y4Var.f193088e.setText(i8Var.J0() == 1 ? bVar.f347197i : bVar.f347198j);
            if (com.tencent.mm.ui.oj.C()) {
                long jU5 = com.tencent.mm.sdk.platformtools.x8.U(bVar.f347213y, -1L);
                if (jU5 >= 0) {
                    y4Var.f193088e.setTextColor((int) jU5);
                }
            } else {
                long jU6 = com.tencent.mm.sdk.platformtools.x8.U(bVar.f347214z, -1L);
                if (jU6 >= 0) {
                    y4Var.f193088e.setTextColor((int) jU6);
                }
            }
            y4Var.f193085b.setImageBitmap(null);
            if (!com.tencent.mm.ui.oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347193e)) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(bVar.f347192d)) {
                    if (bVar.f347192d.startsWith("http")) {
                        wu0.f fVar = new wu0.f();
                        fVar.f417286g = py2.a.b();
                        fVar.f417281b = true;
                        fVar.f417298s = true;
                        vu0.a.b().h(bVar.f347192d, y4Var.f193085b, fVar.a());
                    } else {
                        int identifier = com.tencent.mm.sdk.platformtools.a3.f181964e.getIdentifier(bVar.f347192d, "drawable", com.tencent.mm.sdk.platformtools.a3.f181961b);
                        if (identifier > 0) {
                            y4Var.f193085b.setImageResource(identifier);
                        }
                    }
                }
            } else if (bVar.f347193e.startsWith("http")) {
                wu0.f fVar2 = new wu0.f();
                fVar2.f417286g = py2.a.b();
                fVar2.f417281b = true;
                fVar2.f417298s = true;
                vu0.a.b().h(bVar.f347193e, y4Var.f193085b, fVar2.a());
            } else {
                int identifier2 = com.tencent.mm.sdk.platformtools.a3.f181964e.getIdentifier(bVar.f347193e, "drawable", com.tencent.mm.sdk.platformtools.a3.f181961b);
                if (identifier2 > 0) {
                    y4Var.f193085b.setImageResource(identifier2);
                }
            }
        }
        g0Var.clickArea.setOnClickListener(s(cVar));
        g0Var.clickArea.setOnLongClickListener(q(cVar));
        g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        g0Var.clickArea.setTag(new gt(i8Var, this.f190580s.B(), g0Var, null));
    }
}
