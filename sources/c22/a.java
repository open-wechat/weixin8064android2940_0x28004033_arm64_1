package c22;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import wq4.a51;
import wq4.b51;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class a {
    public a(i iVar) {
    }

    public final o a(a51 request) {
        kotlin.jvm.internal.o.g(request, "request");
        l lVar = new l();
        lVar.f66574a = request;
        b51 b51Var = new b51();
        b51Var.set(0, new kd());
        kd kdVar = (kd) b51Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = b51Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopicinfo";
        lVar.f66577d = 6277;
        if (m2.k()) {
            m2.j("Cgi.FinderGetTopicInfoCgi", "initReqResp init request:" + request.toJSON(), null);
        }
        return lVar.a();
    }
}
