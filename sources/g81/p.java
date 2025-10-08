package g81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class p implements f81.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f236736a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f236737b;

    public p(di5.a aVar, g gVar) {
        this.f236736a = aVar;
        this.f236737b = gVar;
    }

    @Override // f81.c
    public void a(f81.h wiFiItem) {
        kotlin.jvm.internal.o.g(wiFiItem, "wiFiItem");
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "tryKeepConnectedWifi, onConnect, wiFiItem: " + wiFiItem, null);
        this.f236736a.invoke();
        this.f236737b.a();
    }

    @Override // f81.c
    public void h() {
    }
}
