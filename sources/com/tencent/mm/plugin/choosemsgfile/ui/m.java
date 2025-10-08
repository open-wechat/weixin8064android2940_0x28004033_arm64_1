package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.Context;
import android.content.res.Resources;
import android.webkit.ValueCallback;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public class m implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ ChooseMsgFileShowUI f90245a;

    public m(ChooseMsgFileShowUI chooseMsgFileShowUI) {
        this.f90245a = chooseMsgFileShowUI;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) throws Resources.NotFoundException {
        String str = (String) obj;
        m2.j("MicroMsg.ChooseMsgFileShowUI", "openReadFile, receiveValue = %s", str);
        boolean zEquals = "query for feature_wx_float_window successfully".equals(str);
        ChooseMsgFileShowUI chooseMsgFileShowUI = this.f90245a;
        if (zEquals) {
            chooseMsgFileShowUI.f90205p = true;
            ((nc0.w) ((oc0.s) n0.c(oc0.s.class))).aa(chooseMsgFileShowUI.f90203n.s(), chooseMsgFileShowUI.f90203n.a(), false, false, chooseMsgFileShowUI, chooseMsgFileShowUI.f90197e, chooseMsgFileShowUI.f90200h, chooseMsgFileShowUI.f90198f, chooseMsgFileShowUI.f90201i, 7, chooseMsgFileShowUI.f90209t, chooseMsgFileShowUI.L6(true), true);
            return;
        }
        if ("xwebFileReaderReachEnd".equals(str) || "xwebFileReaderUserOperated".equals(str)) {
            return;
        }
        if ("fileReaderClosed".equals(str)) {
            boolean z16 = chooseMsgFileShowUI.f90204o;
            if (z16) {
                chooseMsgFileShowUI.finish();
                return;
            } else {
                m2.j("MicroMsg.ChooseMsgFileShowUI", "opCallback isFinishCurPage:%s", Boolean.valueOf(z16));
                chooseMsgFileShowUI.f90204o = true;
                return;
            }
        }
        if ("fileReaderMenuClicked".equals(str)) {
            i1 i1Var = new i1((Context) chooseMsgFileShowUI, 1, false);
            i1Var.f198461i = new j(this);
            i1Var.f198469q = new l(this);
            i1Var.u();
        }
    }
}
