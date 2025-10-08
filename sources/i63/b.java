package i63;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import j63.p;
import j63.q;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final p f267371a;

    /* renamed from: b, reason: collision with root package name */
    public final o63.b f267372b;

    /* renamed from: c, reason: collision with root package name */
    public final String f267373c;

    /* renamed from: d, reason: collision with root package name */
    public final String f267374d;

    /* renamed from: e, reason: collision with root package name */
    public jt0.a f267375e;

    public b(p onePlayContext, o63.b mediaSource, String originMediaId, String playMediaId) {
        o.g(onePlayContext, "onePlayContext");
        o.g(mediaSource, "mediaSource");
        o.g(originMediaId, "originMediaId");
        o.g(playMediaId, "playMediaId");
        this.f267371a = onePlayContext;
        this.f267372b = mediaSource;
        this.f267373c = originMediaId;
        this.f267374d = playMediaId;
        jt0.a aVarA = it0.b.f272371a.a(mediaSource.f316882a, false);
        String value = mediaSource.f316883b;
        o.g(value, "value");
        aVarA.field_url = value;
        this.f267375e = aVarA;
        boolean zK = w6.k(aVarA.y0());
        m2.j(i(), "create ResourceLoaderProxy, cache:" + this.f267375e + " mediaCache path:" + this.f267375e.y0() + ", exists:" + zK + ' ', null);
        int i16 = this.f267375e.field_state;
        if (i16 == -2 || i16 == -1 || i16 == 0) {
            j();
        } else if ((i16 == 2 || i16 == 3) && !zK) {
            j();
        }
    }

    @Override // i63.a
    public boolean a() {
        jt0.a aVar = this.f267375e;
        return aVar.field_totalSize > 0 && aVar.field_cacheSize > 0 && aVar.field_state == 3;
    }

    @Override // i63.a
    public long b() {
        return this.f267375e.field_cacheSize;
    }

    @Override // i63.a
    public long c() {
        return this.f267375e.field_totalSize;
    }

    @Override // i63.a
    public void d(String fileFormat) {
        o.g(fileFormat, "fileFormat");
        m2.j(i(), "updateFileFormat fileFormat:".concat(fileFormat), null);
        jt0.a aVarA = it0.b.f272371a.a(this.f267374d, false);
        if (!o.b(aVarA.field_specFormat, fileFormat)) {
            aVarA.field_specFormat = fileFormat;
        }
        k();
    }

    @Override // i63.a
    public boolean e() {
        return this.f267375e.field_moovReady;
    }

    @Override // i63.a
    public void f(int i16) {
        m2.j(i(), "markStateError retCode:" + i16, null);
        it0.b bVar = it0.b.f272371a;
        jt0.a aVarA = bVar.a(this.f267374d, false);
        aVarA.field_cacheSize = aVarA.field_cacheSize;
        aVarA.field_totalSize = aVarA.field_totalSize;
        aVarA.field_state = aVarA.field_state;
        String str = this.f267374d;
        String str2 = this.f267373c;
        String str3 = this.f267372b.f316883b;
        int i17 = aVarA.field_codecFormat;
        String str4 = aVarA.field_specFormat;
        if (str4 == null) {
            str4 = "";
        }
        bVar.c(str, str2, str3, i17, str4, 0, 0L, 0L, -1, aVarA.field_duration, "", "");
        k();
    }

    @Override // i63.a
    public void g(long j16, long j17, int i16) {
        m2.j(i(), "updateProgressMemory cacheSize:" + j16 + " totalSize:" + j17 + " state:" + i16, null);
        jt0.a aVarA = it0.b.f272371a.a(this.f267374d, false);
        aVarA.field_cacheSize = j16;
        aVarA.field_totalSize = j17;
        aVarA.field_state = i16;
        k();
    }

    @Override // i63.a
    public String getFilePath() {
        return this.f267375e.y0();
    }

    @Override // i63.a
    public void h() {
        m2.j(i(), "updateMoovReady", null);
        it0.b.f272371a.a(this.f267374d, false).field_moovReady = true;
        k();
    }

    public final String i() {
        return ((q) this.f267371a).f("FVFDbCache");
    }

    public final void j() {
        m2.j(i(), "resetMediaCache", null);
        it0.b bVar = it0.b.f272371a;
        jt0.a aVarA = bVar.a(this.f267374d, false);
        aVarA.field_cacheSize = aVarA.field_cacheSize;
        aVarA.field_totalSize = aVarA.field_totalSize;
        aVarA.field_state = aVarA.field_state;
        String str = this.f267374d;
        String str2 = this.f267373c;
        String str3 = this.f267372b.f316883b;
        int i16 = aVarA.field_codecFormat;
        String str4 = aVarA.field_specFormat;
        if (str4 == null) {
            str4 = "";
        }
        bVar.c(str, str2, str3, i16, str4, 0, 0L, 0L, 1, aVarA.field_duration, "", "");
        k();
    }

    public final void k() {
        this.f267375e = it0.b.f272371a.a(this.f267374d, false);
    }
}
