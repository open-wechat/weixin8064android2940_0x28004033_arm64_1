package com.tencent.mm.plugin.choosemsgfile.ui;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class k implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ l f90243a;

    public k(l lVar) {
        this.f90243a = lVar;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        ChooseMsgFileShowUI chooseMsgFileShowUI = this.f90243a.f90244d.f90245a;
        co.a.makeText(chooseMsgFileShowUI, chooseMsgFileShowUI.getString(R.string.jzm, mt4.c.c(str2)), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        ChooseMsgFileShowUI chooseMsgFileShowUI = this.f90243a.f90244d.f90245a;
        co.a.makeText(chooseMsgFileShowUI, chooseMsgFileShowUI.getString(R.string.jzl), 1).show();
    }
}
