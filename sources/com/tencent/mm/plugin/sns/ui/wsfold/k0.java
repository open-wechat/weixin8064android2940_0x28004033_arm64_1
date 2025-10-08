package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.xe;

/* loaded from: classes4.dex */
public final class k0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f161539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f161540b;

    public k0(List list, Continuation continuation) {
        this.f161539a = list;
        this.f161540b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$runGetDataCgi$2$1");
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$runGetDataCgi$2$1");
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        xe xeVar = (xe) fVar.f66523d;
        m2.j("MicroMsg.SnsWsFoldDataUIC", "runCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f161540b;
        if (i16 == 0 && i17 == 0) {
            fz3.d.f234378a.x(xeVar.f414236e);
            LinkedList object_list = xeVar.f414235d;
            kotlin.jvm.internal.o.f(object_list, "object_list");
            m2.j("MicroMsg.SnsWsFoldDataUIC", "runCgi id list:".concat(ph5.n0.e0(object_list, ";", null, null, 0, null, j0.f161536d, 30, null)), null);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f161539a.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                long jLongValue = ((Number) next).longValue();
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(object_list, 10));
                Iterator it5 = object_list.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(Long.valueOf(((SnsObject) it5.next()).Id));
                    it = it;
                }
                Iterator it6 = it;
                if (!arrayList2.contains(Long.valueOf(jLongValue))) {
                    arrayList.add(next);
                }
                it = it6;
            }
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                long jLongValue2 = ((Number) it7.next()).longValue();
                l4.ic().delete(jLongValue2);
                m2.j("MicroMsg.SnsWsFoldDataUIC", "delete snsinfo:" + pw3.x0.t0(jLongValue2), null);
            }
            continuation.resumeWith(Result.m311constructorimpl(xeVar));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$runGetDataCgi$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$runGetDataCgi$2$1");
        return f0Var;
    }
}
