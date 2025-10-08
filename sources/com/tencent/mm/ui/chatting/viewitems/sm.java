package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class sm extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192426s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44621vn);
        tm tmVar = new tm();
        tmVar.a(ziVar, true);
        ziVar.setTag(tmVar);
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

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0254  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(android.view.View r11, nx4.c r12, com.tencent.mm.storage.i8 r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.sm.N(android.view.View, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f192426s = cVar;
        tm tmVar = (tm) g0Var;
        if (i8Var.getType() == 37) {
            com.tencent.mm.storage.h8 h8VarIa = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).Ia(i8Var.j());
            String str2 = h8VarIa.f183435a;
            if (str2 == null || str2.length() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemFMessageFrom", "getView : parse verify msg failed", null);
                return;
            }
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String str3 = h8VarIa.f183435a;
            int i16 = h8VarIa.f183441g;
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            com.tencent.mm.modelavatar.g.f(str3, i16);
            if (nt0.b2.H(h8VarIa.f183435a)) {
                tmVar.f192732f.setVisibility(8);
                tmVar.f192733g.setVisibility(8);
                tmVar.f192734h.setVisibility(0);
                tmVar.f192731e.setBackgroundColor(16777215);
                tmVar.f192734h.setText(cVar.q().getString(R.string.ffb));
            } else {
                tmVar.f192732f.setVisibility(0);
                tmVar.f192733g.setVisibility(0);
                tmVar.f192734h.setVisibility(0);
                tmVar.f192731e.setBackgroundResource(R.drawable.f38025nn);
                tmVar.f192734h.setText(cVar.q().getString(R.string.ffa));
            }
            int i17 = h8VarIa.f183442h;
            if (i17 == 13) {
                rz0.a aVarG = nz0.k.aa().g(h8VarIa.f183435a);
                if (aVarG == null || aVarG.h() == null || aVarG.h().equals("")) {
                    tmVar.f192735i.setVisibility(8);
                } else {
                    tmVar.f192735i.setVisibility(0);
                    tmVar.f192735i.setText(cVar.q().getString(R.string.b1v, aVarG.h()));
                }
            } else if (i17 != 18) {
                switch (i17) {
                    case 22:
                    case 23:
                    case 24:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        tmVar.f192728b.setText(R.string.b27);
                        break;
                    case 25:
                        tmVar.f192728b.setText(R.string.f46828b20);
                        break;
                    case 30:
                        tmVar.f192728b.setText(R.string.hq9);
                        break;
                    default:
                        tmVar.f192728b.setText(R.string.f46829b21);
                        break;
                }
            } else {
                tmVar.f192728b.setText(R.string.f46833b25);
            }
            TextView textView = tmVar.f192729c;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG = cVar.g();
            String strB = h8VarIa.b();
            float textSize = tmVar.f192729c.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, strB, textSize));
            a0.P(tmVar.avatarIV, h8VarIa.f183435a);
            tmVar.f192730d.setVisibility(0);
            String str4 = h8VarIa.f183440f;
            if (str4 == null || str4.trim().equals("")) {
                tmVar.f192730d.setText(cVar.q().getString(R.string.b26));
            } else {
                tmVar.f192730d.setText(h8VarIa.f183440f);
            }
        } else if (i8Var.getType() == 40) {
            com.tencent.mm.storage.b8 b8VarP3 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j());
            String str5 = b8VarP3.f183259a;
            if (str5 == null || str5.length() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemFMessageFrom", "getView : parse possible friend msg failed", null);
                return;
            }
            rt.c0 c0Var2 = (rt.c0) bv4.n0.c(rt.c0.class);
            String str6 = b8VarP3.f183259a;
            int i18 = b8VarP3.f183264f;
            ((com.tencent.mm.feature.avatar.w) c0Var2).getClass();
            com.tencent.mm.modelavatar.g.f(str6, i18);
            if (nt0.b2.H(b8VarP3.f183259a)) {
                tmVar.f192732f.setVisibility(8);
                tmVar.f192733g.setVisibility(8);
                tmVar.f192734h.setVisibility(0);
                tmVar.f192731e.setBackgroundColor(16777215);
                tmVar.f192734h.setText(cVar.q().getString(R.string.ffb));
            } else {
                tmVar.f192732f.setVisibility(0);
                tmVar.f192733g.setVisibility(0);
                tmVar.f192734h.setVisibility(0);
                tmVar.f192731e.setBackgroundResource(R.drawable.f38025nn);
                tmVar.f192734h.setText(cVar.q().getString(R.string.ffa));
            }
            int i19 = b8VarP3.f183265g;
            if (i19 == 4) {
                tmVar.f192728b.setText(R.string.b1r);
                tmVar.f192730d.setText(R.string.b1s);
                String strG = b8VarP3.g();
                if (strG == null) {
                    strG = b8VarP3.c();
                }
                TextView textView2 = tmVar.f192729c;
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG2 = cVar.g();
                float textSize2 = tmVar.f192729c.getTextSize();
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG2, strG, textSize2));
            } else if (i19 == 10 || i19 == 11) {
                tmVar.f192728b.setText(R.string.b1u);
                String strE = rz0.p0.e(b8VarP3.f183266h);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                    strE = rz0.p0.e(b8VarP3.f183267i);
                }
                tmVar.f192730d.setText(cVar.q().getString(R.string.b1v, strE));
                TextView textView3 = tmVar.f192729c;
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG3 = cVar.g();
                String strC = b8VarP3.c();
                float textSize3 = tmVar.f192729c.getTextSize();
                ((w90.e) xVar3).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG3, strC, textSize3));
            } else if (i19 == 31) {
                tmVar.f192728b.setText(R.string.f46831b23);
                tmVar.f192730d.setText(R.string.f46832b24);
                TextView textView4 = tmVar.f192729c;
                x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG4 = cVar.g();
                String strC2 = b8VarP3.c();
                float textSize4 = tmVar.f192729c.getTextSize();
                ((w90.e) xVar4).getClass();
                textView4.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG4, strC2, textSize4));
            } else if (i19 != 32) {
                tmVar.f192728b.setText(R.string.b1w);
                tmVar.f192730d.setText(R.string.b1x);
                TextView textView5 = tmVar.f192729c;
                x90.x xVar5 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG5 = cVar.g();
                String strC3 = b8VarP3.c();
                float textSize5 = tmVar.f192729c.getTextSize();
                ((w90.e) xVar5).getClass();
                textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG5, strC3, textSize5));
            } else {
                tmVar.f192728b.setText(R.string.b1z);
                tmVar.f192730d.setText(R.string.b1y);
                TextView textView6 = tmVar.f192729c;
                x90.x xVar6 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG6 = cVar.g();
                String strC4 = b8VarP3.c();
                float textSize6 = tmVar.f192729c.getTextSize();
                ((w90.e) xVar6).getClass();
                textView6.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG6, strC4, textSize6));
            }
            a0.P(tmVar.avatarIV, b8VarP3.f183259a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemFMessageFrom", "FROM_FMESSAGE did not include this type, msgType = " + i8Var.getType(), null);
        }
        tmVar.clickArea.setTag(new gt(i8Var, cVar.B(), tmVar, null));
        tmVar.clickArea.setOnClickListener(s(cVar));
        tmVar.clickArea.setOnLongClickListener(q(cVar));
        tmVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
    }
}
