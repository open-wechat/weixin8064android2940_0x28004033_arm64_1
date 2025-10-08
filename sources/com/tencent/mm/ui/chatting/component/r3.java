package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class r3 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d55.g f188035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dw2.u f188036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f188037f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u3 f188038g;

    public r3(u3 u3Var, d55.g gVar, dw2.u uVar, ChatFooter chatFooter) {
        this.f188038g = u3Var;
        this.f188035d = gVar;
        this.f188036e = uVar;
        this.f188037f = chatFooter;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        d55.g gVar = this.f188035d;
        int i36 = gVar.i();
        if (i36 < 0) {
            return;
        }
        u3 u3Var = this.f188038g;
        int iB = i36 - is4.a.b(u3Var.f186947d.g(), 52);
        dw2.u uVar = this.f188036e;
        String str = (TextUtils.isEmpty(((hw2.m) uVar).field_tag) || ((hw2.m) uVar).field_accountType != 1) ? null : String.format(" (%s)", ((hw2.m) uVar).field_tag);
        String strS0 = ((hw2.m) uVar).E0().S0();
        if (strS0 == null) {
            strS0 = "";
        }
        if (str != null) {
            strS0 = strS0.concat(str);
        }
        float desiredWidth = Layout.getDesiredWidth(strS0 + " : ", gVar.getPaint());
        StringBuilder sb6 = new StringBuilder();
        String strS02 = ((hw2.m) uVar).E0().S0();
        if (strS02 == null || desiredWidth <= iB) {
            sb6.append(strS02);
        } else {
            String strH = com.tencent.mm.ui.tools.q3.h(strS02, str == null ? 20 : 12);
            if (Character.isHighSurrogate(strH.charAt(strH.length() - 1))) {
                strH = strH.substring(0, strH.length() - 1);
            }
            sb6.append(strH);
            sb6.append("...");
        }
        if (str != null) {
            sb6.append(str);
        }
        if (sb6.length() != 0) {
            sb6.append(" : ");
        }
        String strR = u3Var.f186947d.r();
        Boolean bool = Boolean.FALSE;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = u3Var.f186947d.g();
        ((w90.e) xVar).getClass();
        this.f188037f.N0(strR, bool, com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, sb6), bool);
        gVar.removeOnLayoutChangeListener(this);
    }
}
