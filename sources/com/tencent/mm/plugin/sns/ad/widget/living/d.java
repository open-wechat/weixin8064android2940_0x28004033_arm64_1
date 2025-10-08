package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.ej1;
import wq4.v61;

/* loaded from: classes4.dex */
public final class d implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f153912d;

    public d(WeakReference containerRef) {
        kotlin.jvm.internal.o.g(containerRef, "containerRef");
        this.f153912d = containerRef;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AdLivingStreamContainer adLivingStreamContainer;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderJoinLiveCallback");
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderJoinLiveCallback");
        kotlin.jvm.internal.o.g(result, "result");
        try {
            adLivingStreamContainer = (AdLivingStreamContainer) this.f153912d.get();
        } catch (Throwable unused) {
        }
        if (adLivingStreamContainer == null) {
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderJoinLiveCallback");
            oh5.f0 f0Var = oh5.f0.f319900a;
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderJoinLiveCallback");
            return f0Var;
        }
        if (result.f66520a == 0 && result.f66521b == 0) {
            ej1 ej1Var = (ej1) ((v61) result.f66523d).getCustom(68);
            if ((((int) (ej1Var != null ? ej1Var.getLong(1) : 0L)) & 1) != 1) {
                adLivingStreamContainer.setMNeedExitAdRoomReq(false);
            }
            adLivingStreamContainer.setMFinderJoinLiveResp((v61) result.f66523d);
        }
        StringBuilder sb6 = new StringBuilder("do joinLiveRequest callback, result errType is ");
        sb6.append(result.f66520a);
        sb6.append(", errCode is ");
        sb6.append(result.f66521b);
        sb6.append(", preview_joinlive_flag is ");
        ej1 ej1Var2 = (ej1) ((v61) result.f66523d).getCustom(68);
        sb6.append(ej1Var2 != null ? Long.valueOf(ej1Var2.getLong(1)) : null);
        sb6.append(", mNeedExitAdRoomReq is ");
        sb6.append(adLivingStreamContainer.getMNeedExitAdRoomReq());
        m2.j("MicroMsg.AdLivingStreamContainer", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderJoinLiveCallback");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$Companion$FinderJoinLiveCallback");
        return f0Var2;
    }
}
