package com.tencent.mm.plugin.report.service;

import com.tencent.mm.network.u2;

/* loaded from: classes11.dex */
public class b implements IKVReportNotify {
    @Override // com.tencent.mm.plugin.report.service.IKVReportNotify
    public void onReportKVDataReady(byte[] bArr, byte[] buffer, int i16) {
        ((sl3.n) ((k) bv4.n0.c(k.class))).getClass();
        kotlin.jvm.internal.o.g(buffer, "buffer");
        new sl3.h(buffer, i16).doScene(u2.c(), sl3.m.f357261d);
    }
}
