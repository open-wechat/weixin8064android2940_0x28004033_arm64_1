package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public final class y implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f170969a;

    public y(di5.p pVar) {
        this.f170969a = pVar;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData data) {
        kotlin.jvm.internal.o.g(data, "data");
        int i16 = data.getInt("compliance_half_page_action");
        long j16 = data.getLong("usecase_platform_session");
        m2.j("MicroMsg.WCPayComplianceHalfPage", "closed with action: " + i16, null);
        di5.p pVar = this.f170969a;
        if (pVar != null) {
            x.f170961e.getClass();
            for (x xVar : x.values()) {
                if (xVar.f170965d == i16) {
                    pVar.invoke(xVar, Long.valueOf(j16));
                    return;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }
}
