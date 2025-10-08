package ic1;

import com.tencent.luggage.sdk.processes.s;
import com.tencent.mm.plugin.appbrand.tipsmsg.AppBrandOnGetTipsMsg;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TipsMsgInfo f269244d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TipsMsgInfo tipsMsgInfo) {
        super(1);
        this.f269244d = tipsMsgInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s it = (s) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TipsMsgInfo tipsMsgInfo = this.f269244d;
        String field_appId = tipsMsgInfo.field_appId;
        kotlin.jvm.internal.o.f(field_appId, "field_appId");
        ArrayList arrayList = new ArrayList();
        arrayList.add(tipsMsgInfo);
        return new AppBrandOnGetTipsMsg(field_appId, arrayList, true);
    }
}
