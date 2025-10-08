package com.tencent.mm.modelstat;

import com.tencent.mm.plugin.report.kvdata.log_13913;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67343d;

    public c(h hVar, String str) {
        this.f67343d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException {
        String str = this.f67343d;
        m2.e("MicroMsg.ChattingOperationUitl", "check error:%s", str);
        log_13913 log_13913Var = new log_13913();
        log_13913Var.scene_ = 1;
        log_13913Var.error_ = str;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.H(13913, log_13913Var, false, false);
    }
}
