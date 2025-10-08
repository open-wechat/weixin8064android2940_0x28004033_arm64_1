package lk;

import com.tencent.mm.sdk.platformtools.m2;
import ok.m;

/* loaded from: classes13.dex */
public class a implements mk.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f298496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f298497b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f298498c;

    public a(e eVar, String str, String str2) {
        this.f298498c = eVar;
        this.f298496a = str;
        this.f298497b = str2;
    }

    @Override // mk.e
    public void a() {
        String strC = uk.a.c(this.f298496a, "audio_cache_path_file.txt");
        e eVar = this.f298498c;
        eVar.f298506c = strC;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioCachePathMgr", "saveData", null);
        mk.d dVar = new mk.d(new c(eVar), "saveData", 5);
        m.a();
        m.b(dVar);
        eVar.f298506c = uk.a.c(this.f298497b, "audio_cache_path_file.txt");
        m2.j("MicroMsg.Mix.AudioCachePathMgr", "readData", null);
        mk.d dVar2 = new mk.d(new d(eVar), "readData", 5);
        m.a();
        m.b(dVar2);
    }

    @Override // mk.e
    public void end() {
    }
}
