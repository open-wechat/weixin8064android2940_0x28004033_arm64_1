package sl3;

import com.tencent.mm.modelbase.c3;
import wq4.ti;
import wq4.ui;

/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a */
    public static final r f357268a = new r();

    public final void a(Number businessId, String reqJson, di5.l onSuccess, di5.q onFail) {
        kotlin.jvm.internal.o.g(businessId, "businessId");
        kotlin.jvm.internal.o.g(reqJson, "reqJson");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onFail, "onFail");
        ti tiVar = new ti();
        tiVar.f410778d = businessId.intValue();
        tiVar.f410779e = reqJson;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = tiVar;
        lVar.f66575b = new ui();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/report/bizcommreport";
        lVar.f66577d = 4779;
        c3.d(lVar.a(), new q(onFail, onSuccess), false);
    }
}
