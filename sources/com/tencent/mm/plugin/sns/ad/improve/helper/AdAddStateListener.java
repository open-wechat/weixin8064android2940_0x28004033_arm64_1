package com.tencent.mm.plugin.sns.ad.improve.helper;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.SnsAdCommonEvent;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.vu;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tr3.f;
import xr3.d;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/improve/helper/AdAddStateListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/SnsAdCommonEvent;", "Lxr3/d;", "handler", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lxr3/d;Landroidx/lifecycle/y;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class AdAddStateListener extends IListener<SnsAdCommonEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f152998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdAddStateListener(d handler, y lifecycleOwner) {
        super(lifecycleOwner);
        o.g(handler, "handler");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.f152998d = new WeakReference(handler);
        this.__eventId = -1093521692;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        f fVarC;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
        SnsAdCommonEvent event = (SnsAdCommonEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
        o.g(event, "event");
        d dVar = (d) this.f152998d.get();
        boolean z16 = false;
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
        } else {
            CommonShakeLogic commonShakeLogic = (CommonShakeLogic) dVar;
            SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
            SnsInfo snsInfo = commonShakeLogic.f154081r;
            long j16 = snsInfo != null ? snsInfo.field_snsId : -1L;
            SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
            vu vuVar = event.f52129g;
            if (j16 != vuVar.f214408a) {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
            } else {
                int i16 = vuVar.f214409b;
                if (i16 == 1) {
                    SnsMethodCalculate.markStartTimeMs("onAdAdded", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    m2.j("CommonShakeLogic", "onAdAdded, hash=" + commonShakeLogic.hashCode(), null);
                    commonShakeLogic.f154076m = true;
                    commonShakeLogic.f154077n = false;
                    commonShakeLogic.f154083t = false;
                    commonShakeLogic.f154084u = false;
                    commonShakeLogic.f154085v = false;
                    SnsMethodCalculate.markEndTimeMs("onAdAdded", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
                } else if (i16 != 2) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
                } else {
                    SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    m2.j("CommonShakeLogic", "onAdRemoved, hash=" + commonShakeLogic.hashCode(), null);
                    if (commonShakeLogic.f154073g == 0 && (fVarC = commonShakeLogic.c()) != null) {
                        SnsMethodCalculate.markStartTimeMs("onShakableAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
                        if (o.b(fVarC.f366753h, commonShakeLogic)) {
                            fVarC.f366753h = null;
                        }
                        SnsMethodCalculate.markEndTimeMs("onShakableAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
                    }
                    commonShakeLogic.f154077n = true;
                    commonShakeLogic.b();
                    commonShakeLogic.a();
                    commonShakeLogic.f154083t = false;
                    commonShakeLogic.f154084u = false;
                    SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
                }
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.improve.helper.AdAddStateListener");
        return z16;
    }
}
