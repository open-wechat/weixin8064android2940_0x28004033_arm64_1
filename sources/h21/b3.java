package h21;

/* loaded from: classes3.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f258115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f258116e;

    public b3(di5.a aVar, String str) {
        this.f258115d = aVar;
        this.f258116e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f258115d.invoke();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WeDataExptInfoStorage", "updateExptInfo(" + this.f258116e + ") done", null);
    }
}
