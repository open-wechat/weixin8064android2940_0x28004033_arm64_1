package ls0;

/* loaded from: classes4.dex */
public final class v1 implements com.tencent.maas.camstudio.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f300072a;

    public v1(di5.l lVar) {
        this.f300072a = lVar;
    }

    @Override // com.tencent.maas.camstudio.c0
    public final void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasImproveCamManager", "first frame did present after switch template: " + str, null);
        kotlin.jvm.internal.o.d(str);
        this.f300072a.invoke(str);
    }
}
