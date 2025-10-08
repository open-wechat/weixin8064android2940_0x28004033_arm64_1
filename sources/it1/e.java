package it1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import pp.r;
import pp.s;

/* loaded from: classes4.dex */
public final class e extends i {
    public e(String uxInfo, int i16, long j16, String traceId) {
        o.g(uxInfo, "uxInfo");
        o.g(traceId, "traceId");
        r rVar = new r();
        rVar.f329343d = uxInfo;
        rVar.f329344e = i16;
        rVar.f329345f = j16;
        rVar.f329346g = traceId;
        l lVar = new l();
        lVar.f66574a = rVar;
        lVar.f66575b = new s();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66577d = 4919;
        lVar.f66576c = "/cgi-bin/mmoc-bin/interaction/open_money ";
        k(lVar.a());
    }
}
