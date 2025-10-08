package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.graphics.Color;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class d5 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190784s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44593ur);
        c5 c5Var = new c5();
        c5Var.b(ziVar, false);
        ziVar.setTag(c5Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        menuItem.getItemId();
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        g4Var.c(((gt) view.getTag()).c(), 100, 0, this.f190784s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        String strX1 = i8Var.X1();
        if (strX1 != null) {
            rn0.q qVarU = rn0.q.u(strX1);
            String str = com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347429g1) ? qVarU.f347439j : qVarU.f347429g1;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347465p1)) {
                rn0.d dVar = (rn0.d) qVarU.x(rn0.d.class);
                Intent intent = new Intent();
                intent.putExtra("key_native_url", qVarU.f347465p1);
                intent.putExtra("key_username", cVar.v());
                intent.putExtra("key_image_id", qVarU.f347477s1);
                intent.putExtra("key_image_aes_key", qVarU.f347481t1);
                intent.putExtra("key_image_length", qVarU.f347485u1);
                intent.putExtra("key_msgid", i8Var.getMsgId());
                intent.putExtra("key_msg_newyear_localreceivestatus", dVar.f347245c);
                EmojiInfo emojiInfo = dVar.f347244b;
                if (emojiInfo != null) {
                    intent.putExtra("key_emoji_md5", emojiInfo.field_md5);
                }
                rn0.e eVar = (rn0.e) qVarU.x(rn0.e.class);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(eVar.f347248c)) {
                    intent.putExtra("key_voice_url", eVar.f347247b);
                    intent.putExtra("key_voice_asekey", eVar.f347248c);
                    intent.putExtra("key_voice_length", eVar.f347249d);
                    intent.putExtra("key_voice_play_time", eVar.f347250e);
                    intent.putExtra("key_voice_keyword", eVar.f347252g);
                }
                oq4.l.j(cVar.g(), "luckymoney", ".ui.LuckyMoneyNewYearReceiveUIV2", intent, null);
                qVarU.f347469q1 = 1;
                i8Var.g1(rn0.q.t(qVarU, null, null));
                ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
                String str2 = qVarU.f347473r1;
                Long lValueOf = Long.valueOf(i8Var.getMsgId());
                ((pb0.s3) g0Var).getClass();
                HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
                synchronized (com.tencent.mm.plugin.luckymoney.model.z4.class) {
                    try {
                        com.tencent.mm.plugin.luckymoney.model.z4.f137047a.put(str2, lValueOf);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyUtil", e16, "", new Object[0]);
                    }
                }
                Intent intent2 = new Intent();
                intent2.putExtra("rawUrl", str);
                oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent2, null);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f190784s = cVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        c5 c5Var = (c5) g0Var;
        rn0.d dVar = (rn0.d) qVarU.x(rn0.d.class);
        if (qVarU.E1 == 1) {
            c5Var.a(2, this);
            if (dVar.f347245c == 0) {
                c5Var.f190690d.setBackgroundResource(R.drawable.cab);
                c5Var.f190691e.setBackgroundResource(R.drawable.c_w);
                c5Var.f190689c.setVisibility(8);
            } else {
                c5Var.f190690d.setBackgroundResource(R.drawable.cac);
                c5Var.f190691e.setBackgroundResource(R.drawable.c_v);
                c5Var.f190689c.setVisibility(0);
                int i16 = dVar.f347245c;
                if (i16 == 1) {
                    c5Var.f190689c.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48261gm0));
                } else if (i16 == 2) {
                    c5Var.f190689c.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48263gm2));
                }
            }
        } else {
            c5Var.a(1, this);
            if (dVar.f347245c == 0) {
                if (com.tencent.mm.ui.oj.C()) {
                    c5Var.f190691e.setBackgroundResource(R.drawable.a5i);
                } else {
                    c5Var.f190691e.setBackgroundResource(R.drawable.a5i);
                }
                c5Var.f190697k.setTextColor(Color.parseColor("#FFE2B1"));
                c5Var.f190696j.setTextColor(Color.parseColor("#FFE2B1"));
                c5Var.f190695i.setIconColor(Color.parseColor("#FFE2B1"));
                c5Var.f190697k.setVisibility(8);
            } else {
                if (com.tencent.mm.ui.oj.C()) {
                    c5Var.f190691e.setBackgroundResource(R.drawable.a5k);
                    c5Var.f190697k.setTextColor(Color.parseColor("#7FFFE2B1"));
                    c5Var.f190696j.setTextColor(Color.parseColor("#7FFFE2B1"));
                    c5Var.f190695i.setIconColor(Color.parseColor("#7FFFE2B1"));
                } else {
                    c5Var.f190691e.setBackgroundResource(R.drawable.a5j);
                    c5Var.f190697k.setTextColor(Color.parseColor("#FFE2B1"));
                    c5Var.f190696j.setTextColor(Color.parseColor("#FFE2B1"));
                    c5Var.f190695i.setIconColor(Color.parseColor("#FFE2B1"));
                }
                c5Var.f190697k.setVisibility(0);
                int i17 = dVar.f347245c;
                if (i17 == 1) {
                    c5Var.f190697k.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48261gm0));
                } else if (i17 == 2) {
                    c5Var.f190697k.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48263gm2));
                }
            }
            rn0.e eVar = (rn0.e) qVarU.x(rn0.e.class);
            if (com.tencent.mm.sdk.platformtools.x8.K0(eVar.f347248c)) {
                c5Var.f190694h.setVisibility(8);
                c5Var.c(104);
            } else {
                c5Var.f190694h.setVisibility(0);
                c5Var.f190696j.setText(String.format("%d\"", Long.valueOf(eVar.f347250e / 1000)));
                c5Var.c(84);
            }
            c5Var.f190690d.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = c5Var.f190691e.getLayoutParams();
            layoutParams.width = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 131);
            c5Var.f190691e.setLayoutParams(layoutParams);
        }
        g0Var.clickArea.setOnClickListener(s(cVar));
        g0Var.clickArea.setOnLongClickListener(q(cVar));
        g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        g0Var.clickArea.setTag(new gt(i8Var, this.f190784s.B(), g0Var, null));
    }
}
