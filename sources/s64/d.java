package s64;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oh5.f0;

/* loaded from: classes14.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.g f352280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f352281g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, String str, dm.g gVar, String str2) {
        super(0);
        this.f352278d = rVar;
        this.f352279e = str;
        this.f352280f = gVar;
        this.f352281g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        dm.g gVar;
        r rVar = this.f352278d;
        HashMap map = rVar.f352324b;
        String str = this.f352279e;
        dm.n nVar = (dm.n) map.get(str);
        if (nVar != null) {
            rVar.f352324b.remove(str);
            dm.k kVar = nVar.X;
            if (kVar != null && (gVar = this.f352280f) != null) {
                m2.j("MicroMsg.TP.CdnTaskController", "callback by CdnTaskController onPreloadCompleted mediaId:" + this.f352281g + " retCode:" + gVar.field_retCode, null);
                kVar.y(str, gVar);
                CopyOnWriteArrayList copyOnWriteArrayList = rVar.f352327e;
                String field_mediaId = nVar.field_mediaId;
                kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                s.a(copyOnWriteArrayList, field_mediaId, 0, nVar, gVar);
            }
        }
        return f0.f319900a;
    }
}
