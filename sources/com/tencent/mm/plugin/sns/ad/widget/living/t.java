package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import s00.u0;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes4.dex */
public final class t implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f153977a;

    /* renamed from: b, reason: collision with root package name */
    public final String f153978b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f153979c;

    public t(WeakReference helperRef, String snsId, Long l16) {
        kotlin.jvm.internal.o.g(helperRef, "helperRef");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        this.f153977a = helperRef;
        this.f153978b = snsId;
        this.f153979c = l16;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        v vVar;
        int i17;
        String str = this.f153978b;
        Long l16 = this.f153979c;
        SnsMethodCalculate.markStartTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion$FinderLiveStatusCallback");
        try {
            vVar = (v) this.f153977a.get();
        } catch (Throwable unused) {
        }
        if (vVar == null) {
            SnsMethodCalculate.markEndTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion$FinderLiveStatusCallback");
            return;
        }
        StringBuilder sb6 = new StringBuilder("doRequestFinderObject, onLiveStatusCallback, snsId is ");
        sb6.append(str);
        sb6.append(", liveId is ");
        sb6.append(l16);
        sb6.append(", respLiveId is ");
        sb6.append(j16);
        sb6.append(", status is ");
        sb6.append(i16);
        sb6.append(", mShouldVideoPlay is ");
        SnsMethodCalculate.markStartTimeMs("getMShouldVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        boolean z16 = vVar.f153984c;
        SnsMethodCalculate.markEndTimeMs("getMShouldVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        sb6.append(z16);
        sb6.append(", mPlayerStatus is ");
        AdLivingStreamContainer adLivingStreamContainerE = vVar.e();
        sb6.append(adLivingStreamContainerE != null ? Integer.valueOf(adLivingStreamContainerE.getMPlayerStatus()) : null);
        m2.j("MicroMsg.AdLivingStreamHelper", sb6.toString(), null);
        boolean z17 = false;
        if (l16 != null && j16 == l16.longValue()) {
            if (i16 != 2) {
                AdLivingStreamContainer adLivingStreamContainerE2 = vVar.e();
                if (adLivingStreamContainerE2 != null) {
                    adLivingStreamContainerE2.setMIsPlayCompleted(false);
                }
                i17 = 770;
            } else {
                AdLivingStreamContainer adLivingStreamContainerE3 = vVar.e();
                if (adLivingStreamContainerE3 != null) {
                    adLivingStreamContainerE3.setMIsPlayCompleted(true);
                }
                i17 = 771;
            }
            i0.g(str, i17);
        }
        if (l16 != null && j16 == l16.longValue() && (obj instanceof a21)) {
            if (((jp1) ((a21) obj).getCustom(1)) == null) {
                m2.e("MicroMsg.AdLivingStreamHelper", "liveInfoResp liveInfo is null", null);
                SnsMethodCalculate.markEndTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion$FinderLiveStatusCallback");
                return;
            }
            AdLivingStreamContainer adLivingStreamContainerE4 = vVar.e();
            if (adLivingStreamContainerE4 != null) {
                adLivingStreamContainerE4.setMGetLiveInfoResp((a21) obj);
            }
            FinderObject finderObject = new FinderObject();
            finderObject.setLiveInfo((jp1) ((a21) obj).getCustom(1));
            AdLivingStreamContainer adLivingStreamContainerE5 = vVar.e();
            if (adLivingStreamContainerE5 != null) {
                adLivingStreamContainerE5.setMFinderObject(finderObject);
            }
            SnsMethodCalculate.markStartTimeMs("getMShouldVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
            boolean z18 = vVar.f153984c;
            SnsMethodCalculate.markEndTimeMs("getMShouldVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
            if (z18) {
                AdLivingStreamContainer adLivingStreamContainerE6 = vVar.e();
                if (adLivingStreamContainerE6 != null && adLivingStreamContainerE6.getMPlayerStatus() == 0) {
                    z17 = true;
                }
                if (z17) {
                    vVar.e().p();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion$FinderLiveStatusCallback");
    }
}
