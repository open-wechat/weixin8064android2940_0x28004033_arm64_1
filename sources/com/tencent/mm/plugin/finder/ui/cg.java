package com.tencent.mm.plugin.finder.ui;

import android.app.Dialog;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.y92;

/* loaded from: classes7.dex */
public final class cg implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingMsgUI f121319d;

    public cg(FinderSettingMsgUI finderSettingMsgUI) {
        this.f121319d = finderSettingMsgUI;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        y92 req = (y92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingMsgUI", "[onModifyResult] retCode=" + ret.getInteger(1), null);
        FinderSettingMsgUI finderSettingMsgUI = this.f121319d;
        Dialog dialog = finderSettingMsgUI.f121092e;
        if (dialog != null) {
            dialog.dismiss();
        }
        finderSettingMsgUI.f121092e = null;
        if (ret.getInteger(1) != 0) {
            tw4.u7.makeText(finderSettingMsgUI, finderSettingMsgUI.getString(R.string.eo9), 0).show();
        }
    }
}
