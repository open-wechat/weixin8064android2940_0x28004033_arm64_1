package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipEvent;
import dl.x00;
import wq4.ym6;

/* loaded from: classes7.dex */
public final class ns extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f191939b;

    /* renamed from: c, reason: collision with root package name */
    public View f191940c = null;

    public static void b(ns nsVar, com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, ms msVar, View.OnLongClickListener onLongClickListener) {
        if (nsVar == null) {
            return;
        }
        String strG0 = i8Var.G0();
        if (!TextUtils.isEmpty(strG0) && !strG0.equals(nt0.w1.s())) {
            ((z75.d0) ((s95.n) bv4.n0.c(s95.n.class))).sa(strG0);
        }
        ImageView imageView = nsVar.stateIV;
        if (imageView != null) {
            imageView.setVisibility(i8Var.S0() == 6 ? 8 : 0);
        }
        ym6 ym6VarT = null;
        nsVar.clickArea.setTag(new gt(i8Var, cVar.B(), nsVar, null));
        nsVar.clickArea.setOnClickListener(msVar);
        nsVar.clickArea.setOnLongClickListener(onLongClickListener);
        nsVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        String str = i8Var.G;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            try {
                ym6VarT = com.tencent.mm.plugin.voip.model.j0.t(i8Var.j());
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemVoip", "parseInviteMsgBubbleMsg error = " + th6.getMessage(), null);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemVoip", th6, "", new Object[0]);
            }
            if (ym6VarT != null) {
                nsVar.f191939b.setText(ym6VarT.f415343d);
            } else {
                nsVar.f191939b.setText(str);
            }
        } else if (z16) {
            nsVar.f191939b.setText(R.string.f49200ka2);
        } else {
            nsVar.f191939b.setText(R.string.f49201ka3);
        }
        if (nsVar.f191940c == null || i8Var.j() == null) {
            return;
        }
        if (ym6VarT != null) {
            if (ym6VarT.f415344e == 1) {
                if (!z16) {
                    nsVar.f191940c.setBackgroundResource(R.raw.voip_voicecall);
                    return;
                }
                View view = nsVar.f191940c;
                Drawable drawable = cVar.g().getDrawable(R.raw.voip_voicecall);
                com.tencent.mm.ui.gk.f(drawable, cVar.g().getResources().getColor(R.color.FG_0));
                view.setBackground(drawable);
                return;
            }
            if (!z16) {
                nsVar.f191940c.setBackgroundResource(R.raw.voip_videocall_to);
                return;
            }
            View view2 = nsVar.f191940c;
            Drawable drawable2 = cVar.g().getDrawable(R.raw.voip_videocall);
            com.tencent.mm.ui.gk.f(drawable2, cVar.g().getResources().getColor(R.color.FG_0));
            view2.setBackground(drawable2);
            return;
        }
        String strJ = i8Var.j();
        int i16 = com.tencent.mm.storage.i8.f183483g2;
        if (!strJ.equals("voip_content_voice")) {
            String strJ2 = i8Var.j();
            VoipEvent voipEvent = new VoipEvent();
            x00 x00Var = voipEvent.f52286g;
            x00Var.f214525b = 1;
            x00Var.f214524a = strJ2;
            voipEvent.e();
            if (!(voipEvent.f52287h.f214615a == 3)) {
                if (!i8Var.j().equals("voip_content_video")) {
                    String strJ3 = i8Var.j();
                    VoipEvent voipEvent2 = new VoipEvent();
                    x00 x00Var2 = voipEvent2.f52286g;
                    x00Var2.f214525b = 1;
                    x00Var2.f214524a = strJ3;
                    voipEvent2.e();
                    if (!(voipEvent2.f52287h.f214615a == 2)) {
                        return;
                    }
                }
                if (!z16) {
                    nsVar.f191940c.setBackgroundResource(R.raw.voip_videocall_to);
                    return;
                }
                View view3 = nsVar.f191940c;
                Drawable drawable3 = cVar.g().getDrawable(R.raw.voip_videocall);
                com.tencent.mm.ui.gk.f(drawable3, cVar.g().getResources().getColor(R.color.FG_0));
                view3.setBackground(drawable3);
                return;
            }
        }
        if (!z16) {
            nsVar.f191940c.setBackgroundResource(R.raw.voip_voicecall);
            return;
        }
        View view4 = nsVar.f191940c;
        Drawable drawable4 = cVar.g().getDrawable(R.raw.voip_voicecall);
        com.tencent.mm.ui.gk.f(drawable4, cVar.g().getResources().getColor(R.color.FG_0));
        view4.setBackground(drawable4);
    }

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.f191939b = (TextView) view.findViewById(R.id.f40382bs3);
        this.clickArea = view.findViewById(R.id.bkg);
        this.f191940c = view.findViewById(R.id.f40381bs2);
        this.stateIV = (ImageView) view.findViewById(R.id.bqx);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }
}
