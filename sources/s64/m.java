package s64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.c3;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;
import oh5.f0;

/* loaded from: classes14.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f352308d;

    /* renamed from: e */
    public final /* synthetic */ dm.n f352309e;

    /* renamed from: f */
    public final /* synthetic */ v f352310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, dm.n nVar, v vVar) {
        super(0);
        this.f352308d = rVar;
        this.f352309e = nVar;
        this.f352310f = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f352308d;
        HashMap map = rVar.f352323a;
        dm.n nVar = this.f352309e;
        boolean zContainsKey = map.containsKey(nVar.field_mediaId);
        v vVar = this.f352310f;
        int iJ = -1;
        if (!zContainsKey) {
            dm.c cVar = new dm.c();
            String field_mediaId = nVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            r.c(rVar, field_mediaId, cVar);
            nVar.field_startTime = kc.c();
            if (nVar.W == 8) {
                HashMap map2 = rVar.f352324b;
                String field_mediaId2 = nVar.field_mediaId;
                kotlin.jvm.internal.o.f(field_mediaId2, "field_mediaId");
                map2.put(field_mediaId2, nVar);
                ((wv.a) ((xv.w) n0.c(xv.w.class))).getClass();
                iJ = c3.Ka().j(nVar);
                if (iJ != 0) {
                    map2.remove(nVar.field_mediaId);
                }
                CopyOnWriteArrayList copyOnWriteArrayList = rVar.f352327e;
                String field_mediaId3 = nVar.field_mediaId;
                kotlin.jvm.internal.o.f(field_mediaId3, "field_mediaId");
                s.c(copyOnWriteArrayList, field_mediaId3, iJ, nVar);
                m2.j("MicroMsg.TP.CdnTaskController", "startJniPreloadTask " + nVar.field_mediaId + ' ' + iJ, null);
            }
            if (vVar != null) {
                vVar.a(iJ, nVar);
            }
        } else if (vVar != null) {
            vVar.a(-1, nVar);
        }
        return f0.f319900a;
    }
}
