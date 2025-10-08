package s64;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArrayList;
import oh5.f0;

/* loaded from: classes14.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352274e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.f f352275f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f352276g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ dm.g f352277h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r rVar, String str, dm.f fVar, String str2, dm.g gVar) {
        super(0);
        this.f352273d = rVar;
        this.f352274e = str;
        this.f352275f = fVar;
        this.f352276g = str2;
        this.f352277h = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        dm.f fVar;
        r rVar = this.f352273d;
        dm.n nVar = (dm.n) rVar.f352324b.get(this.f352274e);
        if (nVar != null) {
            String str = this.f352276g;
            dm.g gVar = this.f352277h;
            dm.j jVar = nVar.f214949f;
            if (jVar != null && (fVar = this.f352275f) != null) {
                r.a(rVar);
                m2.j("MicroMsg.TP.CdnTaskController", "callback by CdnTaskController onProgress mediaId:" + str + " progressFinishLength:" + fVar.field_finishedLength, null);
                jVar.N5(str, 0, fVar, gVar, nVar.field_onlycheckexist);
                CopyOnWriteArrayList copyOnWriteArrayList = rVar.f352327e;
                String field_mediaId = nVar.field_mediaId;
                kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                s.b(copyOnWriteArrayList, field_mediaId, fVar.field_finishedLength, fVar.field_toltalLength);
            }
        }
        return f0.f319900a;
    }
}
