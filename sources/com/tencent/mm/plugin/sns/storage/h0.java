package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class h0 implements c1 {

    /* renamed from: a */
    public AdClickActionInfo f156281a;

    public Object a(Object obj, ki5.v property) {
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        kotlin.jvm.internal.o.g(property, "property");
        AdClickActionInfo adClickActionInfo = this.f156281a;
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        return adClickActionInfo;
    }

    public void b(Object obj, ki5.v property, Object obj2) {
        Object objM311constructorimpl;
        List<t0> list;
        SnsMethodCalculate.markStartTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        AdClickActionInfo adClickActionInfo = (AdClickActionInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        kotlin.jvm.internal.o.g(property, "property");
        try {
            Result.Companion companion = Result.INSTANCE;
            ThreadLocal<List<t0>> threadLocal = ADXml.sPreloadListThreadLocal;
            objM311constructorimpl = Result.m311constructorimpl((threadLocal == null || (list = threadLocal.get()) == null) ? null : Boolean.valueOf(list.add(new x0(adClickActionInfo))));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("add preload error?", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        this.f156281a = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
        SnsMethodCalculate.markEndTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdClickRes");
    }
}
