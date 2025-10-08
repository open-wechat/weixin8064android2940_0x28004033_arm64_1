package it1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import pp.g;
import pp.h;

/* loaded from: classes4.dex */
public final class d extends i {
    public d(String keyword, String uxinfo, int i16, String traceId) {
        o.g(keyword, "keyword");
        o.g(uxinfo, "uxinfo");
        o.g(traceId, "traceId");
        g gVar = new g();
        gVar.f329297d = keyword;
        gVar.f329298e = uxinfo;
        gVar.f329299f = i16;
        gVar.f329300g = traceId;
        l lVar = new l();
        lVar.f66574a = gVar;
        lVar.f66575b = new h();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmoc-bin/interaction/get_interaction_material";
        lVar.f66577d = 4310;
        k(lVar.a());
    }
}
