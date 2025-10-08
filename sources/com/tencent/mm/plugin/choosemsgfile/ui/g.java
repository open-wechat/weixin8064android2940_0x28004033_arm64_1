package com.tencent.mm.plugin.choosemsgfile.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.choosemsgfile.ui.ChooseMsgFileShowUI;

/* loaded from: classes6.dex */
public class g implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ ChooseMsgFileShowUI.AnonymousClass1 f90240a;

    public g(ChooseMsgFileShowUI.AnonymousClass1 anonymousClass1) {
        this.f90240a = anonymousClass1;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        ChooseMsgFileShowUI chooseMsgFileShowUI = ChooseMsgFileShowUI.this;
        co.a.makeText(chooseMsgFileShowUI, chooseMsgFileShowUI.getString(R.string.jzm, mt4.c.c(str2)), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        ChooseMsgFileShowUI chooseMsgFileShowUI = ChooseMsgFileShowUI.this;
        co.a.makeText(chooseMsgFileShowUI, chooseMsgFileShowUI.getString(R.string.jzl), 1).show();
    }
}
