package com.tencent.mm.plugin.choosemsgfile.ui;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i extends oc0.v {

    /* renamed from: b */
    public final /* synthetic */ ChooseMsgFileShowUI f90241b;

    public i(ChooseMsgFileShowUI chooseMsgFileShowUI) {
        this.f90241b = chooseMsgFileShowUI;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        if (this.f317779a) {
            m2.j("MicroMsg.ChooseMsgFileShowUI", "openReadFile, ignore ret = %d", num);
            return;
        }
        m2.j("MicroMsg.ChooseMsgFileShowUI", "openReadFile, ret = %d", num);
        oc0.r rVar = (oc0.r) n0.c(oc0.r.class);
        ChooseMsgFileShowUI chooseMsgFileShowUI = this.f90241b;
        String str = chooseMsgFileShowUI.f90197e;
        String str2 = chooseMsgFileShowUI.f90198f;
        int iIntValue = num.intValue();
        ((nc0.u) rVar).getClass();
        com.tencent.mm.xwebutil.i.g(chooseMsgFileShowUI, str, str2, iIntValue);
        if (num.intValue() != 0) {
            chooseMsgFileShowUI.finish();
        }
    }
}
