package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ch implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsHeader f158308d;

    public ch(SnsHeader snsHeader) {
        this.f158308d = snsHeader;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsHeader$8");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsHeader", "needShowChangeAlbumDialog = true", null);
        SnsHeader snsHeader = this.f158308d;
        if (SnsHeader.c(snsHeader) != null) {
            SnsHeader.d(snsHeader);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsHeader$8");
    }
}
