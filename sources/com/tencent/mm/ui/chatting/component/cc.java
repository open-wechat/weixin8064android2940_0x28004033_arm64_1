package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class cc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f187172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb f187173e;

    public cc(tb tbVar, LinearLayout linearLayout) {
        this.f187173e = tbVar;
        this.f187172d = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/HeaderComponent$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tb tbVar = this.f187173e;
        if (((jd) ((hx4.t0) tbVar.f186947d.f315255c.a(hx4.t0.class))).f187607e) {
            hx4.t0 t0Var = (hx4.t0) tbVar.f186947d.f315255c.a(hx4.t0.class);
            int i16 = tbVar.f188110i;
            jd jdVar = (jd) t0Var;
            if (jdVar.f187608f != null) {
                String string = jdVar.f186947d.q().getString(R.string.af7);
                String strM = nt0.w1.m();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                String str2 = String.format(string, strM);
                xp4.d4 d4Var = new xp4.d4(jdVar.f186947d.g(), null);
                d4Var.f425932q = str2;
                d4Var.g(Arrays.asList(jdVar.f187610h), Arrays.asList(18));
                jdVar.f187609g = true;
            } else {
                com.tencent.mm.storage.w7 w7VarO0 = yv0.w.fa().O0(jdVar.f187610h, 1);
                nt0.n8.e().g(new com.tencent.mm.pluginsdk.model.a3(3, jdVar.f187610h, w7VarO0.field_ticket, i16));
                w7VarO0.field_flag = 2;
                yv0.w.fa().update(w7VarO0, new String[0]);
            }
            ((tb) ((hx4.r0) jdVar.f186947d.f315255c.a(hx4.r0.class))).j0();
        } else {
            if (((int) tbVar.f186947d.s().f61774x2) == 0 && ((com.tencent.mm.storage.o3) nt0.n8.b().r()).i0(tbVar.f186947d.s()) != -1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.HeaderComponent", "[insertRetId] successfully! username:%s", tbVar.f186947d.s());
            }
            String str3 = "";
            String strH1 = com.tencent.mm.storage.d3.E4(tbVar.f186947d.s().h1()) ? tbVar.f186947d.s().h1() : "";
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(tbVar.f188109h, true);
            if (d3VarN != null && (str = d3VarN.f248426y1) != null) {
                str3 = str;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.HeaderComponent", "dkverify banner add:%s chat:%s ticket", tbVar.f188109h, strH1, str3);
            if ((TextUtils.isEmpty(strH1) || !TextUtils.isEmpty(str3)) && !com.tencent.mm.storage.d3.d4(d3VarN.h1())) {
                xp4.a aVar = new xp4.a(tbVar.f186947d.g(), new zb(this));
                LinkedList linkedList = new LinkedList();
                linkedList.add(3);
                aVar.m(str3);
                aVar.f425881z = true;
                aVar.a(tbVar.f188109h, strH1, linkedList);
            } else {
                ((nt0.w6) nt0.x7.a()).a(tbVar.f188109h, strH1, new bc(this, strH1));
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11004, tbVar.f188109h, 3);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/HeaderComponent$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
