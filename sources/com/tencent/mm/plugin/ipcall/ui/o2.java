package com.tencent.mm.plugin.ipcall.ui;

import android.os.Looper;

/* loaded from: classes4.dex */
public class o2 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ IPCallMsgUI f134497d;

    public o2(IPCallMsgUI iPCallMsgUI) {
        this.f134497d = iPCallMsgUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new n2(this));
    }
}
