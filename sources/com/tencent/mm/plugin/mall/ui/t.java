package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.fu4;

/* loaded from: classes4.dex */
public class t implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fu4 f139710a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f139711b;

    public t(u uVar, fu4 fu4Var) {
        this.f139711b = uVar;
        this.f139710a = fu4Var;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        fu4 fu4Var = this.f139710a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "click switch: %s, id: %s", boolValueOf, fu4Var.f399384d);
        if (z16) {
            fu4Var.f399385e = 0;
        } else {
            fu4Var.f399385e = 1;
        }
        u uVar = this.f139711b;
        if (z16) {
            uVar.f139722f.announceForAccessibility(uVar.f139724h.getString(R.string.gar));
        } else {
            uVar.f139722f.announceForAccessibility(uVar.f139724h.getString(R.string.gaw));
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(fu4Var);
        MallFunctionSettingsUI mallFunctionSettingsUI = uVar.f139724h;
        mallFunctionSettingsUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "do batch function operate", null);
        d43.a aVar = new d43.a(linkedList, mallFunctionSettingsUI.f139465m, 0);
        aVar.j().s(new q(mallFunctionSettingsUI, aVar));
    }
}
