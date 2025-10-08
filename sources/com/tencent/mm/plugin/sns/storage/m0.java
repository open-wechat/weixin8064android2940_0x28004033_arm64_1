package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class m0 implements c1 {

    /* renamed from: a */
    public List f156320a;

    public void a(Object obj, ki5.v property, Object obj2) {
        Object objM311constructorimpl;
        ArrayList arrayList;
        ThreadLocal<List<t0>> threadLocal;
        List<t0> list;
        SnsMethodCalculate.markStartTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        List list2 = (List) obj2;
        SnsMethodCalculate.markStartTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        kotlin.jvm.internal.o.g(property, "property");
        try {
            Result.Companion companion = Result.INSTANCE;
            Boolean boolValueOf = null;
            if (list2 != null) {
                arrayList = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new e1((String) it.next()));
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && (threadLocal = ADXml.sPreloadListThreadLocal) != null && (list = threadLocal.get()) != null) {
                boolValueOf = Boolean.valueOf(list.addAll(arrayList));
            }
            objM311constructorimpl = Result.m311constructorimpl(boolValueOf);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("add preload error?", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        this.f156320a = list2;
        SnsMethodCalculate.markEndTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
        SnsMethodCalculate.markEndTimeMs("setValue", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion$withList$1");
    }
}
