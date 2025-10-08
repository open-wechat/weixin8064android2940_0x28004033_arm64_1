package ls0;

/* loaded from: classes4.dex */
public final class g9 implements com.tencent.maas.camstudio.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f299644a;

    public g9(di5.l lVar) {
        this.f299644a = lVar;
    }

    @Override // com.tencent.maas.camstudio.c0
    public final void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamSession", "first frame did present after switch template: " + str, null);
        kotlin.jvm.internal.o.d(str);
        this.f299644a.invoke(str);
    }
}
