package com.tencent.mm.feature.lite;

import com.tencent.liteapp.report.WxaLiteAppStartReport;

/* loaded from: classes9.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f63309d;

    public q0(i iVar) {
        this.f63309d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f63309d.ob(7, new WxaLiteAppStartReport());
    }
}
