package com.tencent.mm.plugin.ipcall.ui;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public class h5 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IPCallTalkUI f134378a;

    public h5(IPCallTalkUI iPCallTalkUI) {
        this.f134378a = iPCallTalkUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) throws NoSuchAlgorithmException, IOException {
        boolean zBooleanValue = bool.booleanValue();
        IPCallTalkUI iPCallTalkUI = this.f134378a;
        if (!zBooleanValue) {
            iPCallTalkUI.finish();
        } else {
            int i16 = IPCallTalkUI.f134237q;
            iPCallTalkUI.K6();
        }
    }
}
