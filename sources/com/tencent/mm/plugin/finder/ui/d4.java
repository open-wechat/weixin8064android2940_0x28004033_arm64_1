package com.tencent.mm.plugin.finder.ui;

import android.widget.EditText;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dl.jx;

/* loaded from: classes9.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f121370d;

    /* renamed from: e */
    public final /* synthetic */ String f121371e;

    /* renamed from: f */
    public final /* synthetic */ FinderCreateContactUI f121372f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(String str, String str2, FinderCreateContactUI finderCreateContactUI) {
        super(1);
        this.f121370d = str;
        this.f121371e = str2;
        this.f121372f = finderCreateContactUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "click ".concat(it), null);
        FinderCreateContactUI finderCreateContactUI = this.f121372f;
        String str2 = this.f121370d;
        if (str2 != null && (str = this.f121371e) != null) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213341f = finderCreateContactUI;
            jxVar.f213336a = str2;
            jxVar.f213337b = str;
            startAppBrandUIFromOuterEvent.e();
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        a3 a3Var = FinderCreateContactUI.f120842x1;
        finderCreateContactUI.getClass();
        int i16 = FinderCreateContactUI.E1;
        int i17 = FinderCreateContactUI.D1;
        int i18 = FinderCreateContactUI.C1;
        int i19 = finderCreateContactUI.S;
        boolean z16 = FinderCreateContactUI.I1;
        String str3 = FinderCreateContactUI.J1;
        EditText editText = finderCreateContactUI.f120855t;
        if (editText == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        boolean z17 = !kotlin.jvm.internal.o.b(str3, editText.getText().toString());
        jz jzVar = (jz) d05.z.f207384a.a(finderCreateContactUI).a(jz.class);
        f3Var.Na(0, 2, i16, false, i17, i18, i19, z16, z17, jzVar != null ? jzVar.J3() : null);
        return oh5.f0.f319900a;
    }
}
