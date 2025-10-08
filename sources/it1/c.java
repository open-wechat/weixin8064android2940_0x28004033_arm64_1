package it1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import pp.f;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes4.dex */
public final class c extends i {
    public c(String keyword, String uxinfo, int i16) {
        o.g(keyword, "keyword");
        o.g(uxinfo, "uxinfo");
        pp.e eVar = new pp.e();
        eVar.f329291d = keyword;
        eVar.f329292e = uxinfo;
        eVar.f329293f = i16;
        l lVar = new l();
        lVar.f66574a = eVar;
        f fVar = new f();
        kd kdVar = new kd();
        kdVar.f403045e = new oh5();
        fVar.setBaseResponse(kdVar);
        lVar.f66575b = fVar;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmoc-bin/interaction/get_interaction_ad";
        lVar.f66577d = 4947;
        k(lVar.a());
    }
}
