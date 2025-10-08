package vu;

import com.tencent.mm.modelbase.p0;
import java.util.Map;
import r53.b4;

/* loaded from: classes8.dex */
public final class s implements b4 {
    @Override // r53.b4
    public void Y(String subType, Map values, p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        rj1.m.a("BrandServiceWorkerThread", new r(subType, addMsgInfo), 0L);
    }
}
