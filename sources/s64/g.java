package s64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oh5.f0;
import qr.c1;
import wq4.qs;

/* loaded from: classes14.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f352284d;

    /* renamed from: e */
    public final /* synthetic */ String f352285e;

    /* renamed from: f */
    public final /* synthetic */ dm.f f352286f;

    /* renamed from: g */
    public final /* synthetic */ dm.g f352287g;

    /* renamed from: h */
    public final /* synthetic */ String f352288h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(r rVar, String str, dm.f fVar, dm.g gVar, String str2) {
        super(0);
        this.f352284d = rVar;
        this.f352285e = str;
        this.f352286f = fVar;
        this.f352287g = gVar;
        this.f352288h = str2;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f352284d;
        HashMap map = rVar.f352323a;
        String str = this.f352285e;
        dm.n nVar = (dm.n) map.get(str);
        if (nVar != null) {
            String str2 = this.f352288h;
            dm.m mVar = nVar.T1;
            if (mVar != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = rVar.f352327e;
                dm.f fVar = this.f352286f;
                if (fVar != null) {
                    r.a(rVar);
                    m2.j("MicroMsg.TP.CdnTaskController", "callback by CdnTaskController onProgress mediaId:" + str2 + " progressFinishLength:" + fVar.field_finishedLength, null);
                    mVar.f(str2, fVar.field_finishedLength, fVar.field_toltalLength);
                    String field_mediaId = nVar.field_mediaId;
                    kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                    s.b(copyOnWriteArrayList, field_mediaId, fVar.field_finishedLength, fVar.field_toltalLength);
                }
                dm.g gVar = this.f352287g;
                if (gVar != null) {
                    r.a(rVar);
                    m2.j("MicroMsg.TP.CdnTaskController", "callback by CdnTaskController onFinish mediaId:" + str2 + " sceneResultRet:" + gVar.field_retCode, null);
                    rVar.f352323a.remove(str);
                    rVar.f352325c.put(str, nVar);
                    rVar.f352326d.put(str, gVar);
                    mVar.e(str2, gVar.field_retCode, gVar);
                    String field_mediaId2 = nVar.field_mediaId;
                    kotlin.jvm.internal.o.f(field_mediaId2, "field_mediaId");
                    s.a(copyOnWriteArrayList, field_mediaId2, gVar.field_retCode, nVar, gVar);
                    if (nVar.R1 && gVar.field_retCode == 0) {
                        qs qsVar = new qs();
                        qsVar.f408479d = nVar.field_fullpath;
                        qsVar.f408480e = gVar.field_fileLength;
                        ((so3.r) ((c1) n0.c(c1.class))).sa(6, nVar.field_mediaId, qsVar, new f(rVar));
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
