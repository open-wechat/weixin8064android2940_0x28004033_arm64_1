package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageButton;
import com.tencent.mm.ui.chatting.component.li;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180197d;

    public r1(ChatFooter chatFooter) {
        this.f180197d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        Integer num;
        k4 k4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatFooter chatFooter = this.f180197d;
        ImageButton imageButton = chatFooter.f179777w;
        int iIntValue = 0;
        int i16 = -1;
        if (chatFooter.getAppPanelUnCertainEnterArrayList() != null && chatFooter.getAppPanelUnCertainEnterArrayList().size() > 0) {
            int i17 = -1;
            for (int i18 = 0; i18 < chatFooter.getAppPanelUnCertainEnterArrayList().size(); i18++) {
                x xVar = chatFooter.getAppPanelUnCertainEnterArrayList().get(i18);
                if (xVar.f180301a2 == 1) {
                    if (!com.tencent.mm.sdk.platformtools.r4.H("plus_uncertain_enter").getBoolean(xVar.Z1, false)) {
                        String str = xVar.Z1;
                        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("plus_uncertain_enter");
                        r4VarH.getClass();
                        r4VarH.putBoolean(str, true);
                        if (i17 == -1) {
                            i17 = i18;
                        }
                    }
                }
            }
            i16 = i17;
        }
        chatFooter.f179783x.setVisibility(8);
        imageButton.setTag(Integer.valueOf(i16));
        chatFooter.t(view);
        if (nt0.w1.I().booleanValue() && (k4Var = chatFooter.f179767u2) != null) {
            Boolean bool = Boolean.TRUE;
            ((li) k4Var).f187750a.i0(bool, bool);
        }
        j4 j4Var = chatFooter.D2;
        if (j4Var != null && com.tencent.mm.storage.d3.G3(j4Var.c())) {
            HashMap map = new HashMap();
            map.put("chat_name", chatFooter.D2.c());
            map.put("enter_type", Integer.valueOf(bw.f0.a(chatFooter.D2.d())));
            map.put("enter_sessionid", chatFooter.D2.b());
            map.put("view_id", "yuanbao_plus_button");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
        j4 j4Var2 = chatFooter.D2;
        if (j4Var2 != null && j4Var2.a() != null) {
            ox.x1 x1Var = (ox.x1) bv4.n0.c(ox.x1.class);
            boolean zB = chatFooter.D2.a().B();
            com.tencent.mm.storage.d3 d3VarS = chatFooter.D2.a().s();
            ux.d1 d1Var = (ux.d1) x1Var;
            if (d1Var.ya(zB) && d1Var.fa(zB, d3VarS)) {
                if (zB) {
                    wx.g gVar = wx.g.f417809a;
                    gVar.getClass();
                    ki5.v[] vVarArr = wx.g.f417810b;
                    wx.g.f417814f.c(gVar, vVarArr[3], Boolean.TRUE);
                    gf5.l6 l6VarB = gVar.b().b();
                    if (l6VarB != null) {
                        Integer numValueOf = Integer.valueOf(l6VarB.f241879r);
                        num = numValueOf.intValue() > 0 ? numValueOf : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                    }
                    wx.g.f417820l.c(gVar, vVarArr[9], Integer.valueOf(iIntValue));
                } else {
                    wx.g gVar2 = wx.g.f417809a;
                    gVar2.getClass();
                    ki5.v[] vVarArr2 = wx.g.f417810b;
                    wx.g.f417813e.c(gVar2, vVarArr2[2], Boolean.TRUE);
                    gf5.l6 l6VarC = gVar2.b().c();
                    if (l6VarC != null) {
                        Integer numValueOf2 = Integer.valueOf(l6VarC.f241879r);
                        num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                    }
                    wx.g.f417819k.c(gVar2, vVarArr2[8], Integer.valueOf(iIntValue));
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
