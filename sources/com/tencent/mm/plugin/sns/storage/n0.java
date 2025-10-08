package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class n0 implements c1 {

    /* renamed from: a */
    public String f156339a;

    public Object a(Object obj, ki5.v property) {
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        kotlin.jvm.internal.o.g(property, "property");
        String str = this.f156339a;
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        return str;
    }

    public void b(Object obj, ki5.v property, Object obj2) {
        Object objM311constructorimpl;
        List<t0> list;
        SnsMethodCalculate.markStartTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        String str = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        kotlin.jvm.internal.o.g(property, "property");
        try {
            Result.Companion companion = Result.INSTANCE;
            ThreadLocal<List<t0>> threadLocal = ADXml.sPreloadListThreadLocal;
            objM311constructorimpl = Result.m311constructorimpl((threadLocal == null || (list = threadLocal.get()) == null) ? null : Boolean.valueOf(list.add(new e1(str))));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("add preload error?", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        this.f156339a = str;
        SnsMethodCalculate.markEndTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
        SnsMethodCalculate.markEndTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes");
    }
}
