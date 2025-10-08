package nk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class g extends ok.n {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f312441g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, String str, int i16) {
        super(str, i16);
        this.f312441g = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f312441g;
        hVar.getClass();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "clean mix convert file", null);
        hVar.a(uk.a.d().t());
        ok.m.c(this);
    }
}
