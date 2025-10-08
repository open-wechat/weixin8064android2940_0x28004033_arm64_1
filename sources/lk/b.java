package lk;

import com.tencent.mm.sdk.platformtools.m2;
import ok.m;

/* loaded from: classes13.dex */
public class b implements mk.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f298499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f298500b;

    public b(e eVar, String str) {
        this.f298500b = eVar;
        this.f298499a = str;
    }

    @Override // mk.e
    public void a() {
        String strC = uk.a.c(this.f298499a, "audio_cache_path_file.txt");
        e eVar = this.f298500b;
        eVar.f298506c = strC;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioCachePathMgr", "readData", null);
        mk.d dVar = new mk.d(new d(eVar), "readData", 5);
        m.a();
        m.b(dVar);
    }

    @Override // mk.e
    public void end() {
    }
}
