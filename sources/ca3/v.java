package ca3;

import da3.o2;

/* loaded from: classes9.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f21329d;

    /* renamed from: e */
    public final /* synthetic */ String f21330e;

    /* renamed from: f */
    public final /* synthetic */ String f21331f;

    /* renamed from: g */
    public final /* synthetic */ String f21332g;

    /* renamed from: h */
    public final /* synthetic */ fa3.b f21333h;

    public v(z zVar, String str, String str2, String str3, String str4, fa3.b bVar) {
        this.f21329d = str;
        this.f21330e = str2;
        this.f21331f = str3;
        this.f21332g = str4;
        this.f21333h = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ia3.b bVarDa = o2.da();
        String str = this.f21329d;
        String str2 = this.f21330e;
        String str3 = this.f21331f;
        String str4 = this.f21332g;
        fa3.b bVar = this.f21333h;
        bVarDa.d1(str, str2, str3, str4, bVar.f227634h, bVar.f227635i);
    }
}
