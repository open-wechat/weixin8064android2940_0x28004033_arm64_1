package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.RepairerConfigAttachVoiceInput;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInput;
import com.tencent.mm.ui.ok;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class a2 implements v {

    /* renamed from: a */
    public final /* synthetic */ ChatFooter f179859a;

    public a2(ChatFooter chatFooter) {
        this.f179859a = chatFooter;
    }

    public void a() throws Resources.NotFoundException {
        j4 j4Var;
        int iC = qy1.d.g().c(new RepairerConfigVoiceInput());
        ChatFooter chatFooter = this.f179859a;
        if (iC == 1 && qy1.d.g().c(new RepairerConfigAttachVoiceInput()) == 1 && (j4Var = chatFooter.D2) != null) {
            com.tencent.mm.ui.chatting.component.y6 y6Var = (com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) j4Var.a().f315255c.a(hx4.c0.class));
            if (!(y6Var.u0() && !y6Var.l0().i("show_dialog_guide", false))) {
                ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) chatFooter.D2.a().f315255c.a(hx4.c0.class))).r0(5);
                return;
            }
            ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) chatFooter.D2.a().f315255c.a(hx4.c0.class))).l0().C("show_dialog_guide", true);
            final com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(chatFooter.C2, 2, 0);
            o3Var.w(chatFooter.getResources().getString(R.string.vi));
            o3Var.F = new com.tencent.mm.ui.widget.dialog.l3() { // from class: com.tencent.mm.pluginsdk.ui.chat.a2$$a
                @Override // com.tencent.mm.ui.widget.dialog.l3
                public final void a() {
                    a2 a2Var = this.f179860a;
                    a2Var.getClass();
                    o3Var.z();
                    ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) a2Var.f179859a.D2.a().f315255c.a(hx4.c0.class))).r0(5);
                }
            };
            View viewInflate = LayoutInflater.from(chatFooter.C2).inflate(R.layout.e1m, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.u1q);
            ok.i(textView.getPaint());
            textView.setTextSize(0, is4.a.f(chatFooter.C2, R.dimen.r));
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.o_w);
            ok.i(textView2.getPaint());
            textView2.setTextSize(0, is4.a.f(chatFooter.C2, R.dimen.r));
            o3Var.j(viewInflate);
            o3Var.v(1);
            o3Var.A();
            return;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activity = chatFooter.C2;
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activity, "android.permission.RECORD_AUDIO", 80, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "summerper checkPermission checkmicrophone[%s], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), chatFooter.C2);
        if (zA) {
            int iO = nt0.n8.e().o();
            if (iO != 4 && iO != 6) {
                com.tencent.mm.ui.widget.dialog.g0 g0Var = chatFooter.A;
                if (g0Var == null || !g0Var.isShowing()) {
                    chatFooter.A = tw4.e1.i(chatFooter.getContext(), R.string.wu, R.string.yv);
                    return;
                }
                return;
            }
            if (gp.b.C(chatFooter.getContext()) || gp.b.v(chatFooter.getContext()) || gp.b.e(chatFooter.getContext()) || gp.b.z(chatFooter.getContext())) {
                return;
            }
            chatFooter.G1 = 1;
            chatFooter.f179734p.setVisibility(8);
            chatFooter.i1(R.drawable.o3);
            iq.b.f271870a.a();
            chatFooter.B(3, false, -1);
            chatFooter.w0(false);
            int i16 = com.tencent.mm.sdk.platformtools.d2.i(chatFooter.getContext(), chatFooter.getKeyBordHeightPX(), chatFooter.W1) + chatFooter.f179753s.getHeight() + chatFooter.f179759t.getHeight();
            if (chatFooter.f179691g == null) {
                t9 t9Var = new t9(chatFooter.getContext(), false, null);
                chatFooter.f179691g = t9Var;
                chatFooter.addView(t9Var, new ViewGroup.LayoutParams(-1, i16));
                chatFooter.f179691g.setCallback(new c2(chatFooter));
            }
            ViewGroup.LayoutParams layoutParams = chatFooter.f179691g.getLayoutParams();
            if (layoutParams != null && layoutParams.height != i16) {
                layoutParams.height = i16;
                chatFooter.f179691g.setLayoutParams(layoutParams);
            }
            chatFooter.f179691g.k(true);
            chatFooter.f179691g.h();
            chatFooter.f179691g.setToUser(chatFooter.O2);
            chatFooter.f179691g.setVisibility(0);
            chatFooter.f179691g.setTranslationY(i16);
            chatFooter.f179691g.animate().cancel();
            chatFooter.f179691g.animate().translationY(0.0f).withEndAction(new d2(chatFooter)).start();
            chatFooter.K1 = true;
            j4 j4Var2 = chatFooter.D2;
            if (j4Var2 == null || j4Var2.a() == null || chatFooter.D2.a().f315255c.a(ym.i.class) == null) {
                return;
            }
            ym.i iVar = (ym.i) chatFooter.D2.a().f315255c.a(ym.i.class);
            int i17 = chatFooter.O1;
            boolean z17 = chatFooter.K1;
            Iterator it = ((com.tencent.mm.ui.chatting.component.k3) iVar).f187638d.iterator();
            while (it.hasNext()) {
                ((ym.h) it.next()).o(i17, z17);
            }
        }
    }
}
