package com.tencent.mm.plugin.sns.ui.item;

import android.os.SystemClock;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class z0 implements com.tencent.mm.plugin.sight.decode.model.l {

    /* renamed from: a */
    public final /* synthetic */ SnsInfo f159523a;

    /* renamed from: b */
    public final /* synthetic */ long f159524b;

    /* renamed from: c */
    public final /* synthetic */ b1 f159525c;

    public z0(b1 b1Var, SnsInfo snsInfo, long j16) {
        this.f159525c = b1Var;
        this.f159523a = snsInfo;
        this.f159524b = j16;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.l
    public void a(com.tencent.mm.plugin.sight.decode.model.s sVar, long j16) {
        l1 l1Var;
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("onDecodeProgress", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$5");
        long j17 = this.f159524b;
        SnsInfo snsInfo = this.f159523a;
        if (snsInfo == null || !snsInfo.isAd()) {
            pw3.x0.t0(j17);
            SnsMethodCalculate.markEndTimeMs("onDecodeProgress", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$5");
            return;
        }
        b1 b1Var = this.f159525c;
        pp ppVar = b1Var.f159344h;
        if (ppVar == null || (l1Var = ppVar.f160244b) == null || (a1Var = l1Var.f159688c) == null) {
            SnsMethodCalculate.markEndTimeMs("onDecodeProgress", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$5");
            return;
        }
        a1Var.v(snsInfo.field_snsId);
        b1Var.f159344h.f160244b.f159688c.y(snsInfo.field_snsId, j16 * 1000);
        if (!b1Var.f159344h.f160244b.f159688c.o(j17)) {
            double videoDuration = sVar.f152697e == -1 ? 0.0d : ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getVideoDuration(sVar.f152697e);
            mt3.a1 a1Var2 = b1Var.f159344h.f160244b.f159688c;
            boolean z16 = x8.f182599a;
            a1Var2.A(j17, SystemClock.elapsedRealtime());
            b1Var.f159344h.f160244b.f159688c.B(j17, (int) videoDuration, true);
            b1Var.f159344h.f160244b.f159688c.d(j17, j17);
            pw3.x0.t0(j17);
        }
        pw3.x0.t0(j17);
        SnsMethodCalculate.markEndTimeMs("onDecodeProgress", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$5");
    }
}
