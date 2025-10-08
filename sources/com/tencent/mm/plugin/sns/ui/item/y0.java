package com.tencent.mm.plugin.sns.ui.item;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class y0 implements com.tencent.mm.plugin.sight.decode.model.k {

    /* renamed from: a */
    public final /* synthetic */ SnsInfo f159520a;

    /* renamed from: b */
    public final /* synthetic */ long f159521b;

    /* renamed from: c */
    public final /* synthetic */ b1 f159522c;

    public y0(b1 b1Var, SnsInfo snsInfo, long j16) {
        this.f159522c = b1Var;
        this.f159520a = snsInfo;
        this.f159521b = j16;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.k
    public void a(com.tencent.mm.plugin.sight.decode.model.s sVar, int i16) {
        l1 l1Var;
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$4");
        if (i16 != -1) {
            long j16 = this.f159521b;
            SnsInfo snsInfo = this.f159520a;
            if (snsInfo == null || !snsInfo.isAd()) {
                m2.e("MicroMsg.VideoTimeLineItem", "onCompletion, !isAd,  snsId=" + pw3.x0.t0(j16), null);
                SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$4");
                return;
            }
            pp ppVar = this.f159522c.f159344h;
            if (ppVar == null || (l1Var = ppVar.f160244b) == null || (a1Var = l1Var.f159688c) == null) {
                SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$4");
                return;
            } else {
                a1Var.b(j16);
                pw3.x0.t0(j16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$4");
    }
}
