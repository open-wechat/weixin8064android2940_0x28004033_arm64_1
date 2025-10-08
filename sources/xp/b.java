package xp;

import bv4.n0;
import kotlin.jvm.internal.o;
import xv.z;

/* loaded from: classes10.dex */
public final class b implements i {

    /* renamed from: a, reason: collision with root package name */
    public j f425747a;

    /* renamed from: b, reason: collision with root package name */
    public di5.l f425748b;

    /* renamed from: c, reason: collision with root package name */
    public final a f425749c = new a(this);

    @Override // xp.i
    public void a(j fetcherConfig, di5.l lVar) {
        o.g(fetcherConfig, "fetcherConfig");
        this.f425747a = fetcherConfig;
        this.f425748b = lVar;
        z zVar = (z) n0.c(z.class);
        dm.l lVar2 = new dm.l();
        lVar2.f214951h = -3;
        lVar2.f214947d = "task_EmojiCdnFetcher";
        j jVar = this.f425747a;
        if (jVar == null) {
            o.o("fetcherConfig");
            throw null;
        }
        lVar2.field_authKey = jVar.f425766d;
        lVar2.field_fileType = 19;
        StringBuilder sb6 = new StringBuilder("downemoji_");
        j jVar2 = this.f425747a;
        if (jVar2 == null) {
            o.o("fetcherConfig");
            throw null;
        }
        sb6.append(jVar2.f425763a.getMd5());
        lVar2.field_mediaId = sb6.toString();
        j jVar3 = this.f425747a;
        if (jVar3 == null) {
            o.o("fetcherConfig");
            throw null;
        }
        lVar2.field_fullpath = jVar3.f425765c;
        lVar2.f214975z = jVar3.f425764b;
        lVar2.f214949f = this.f425749c;
        ((wv.l) zVar).aa(lVar2);
    }
}
