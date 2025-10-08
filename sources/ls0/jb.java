package ls0;

/* loaded from: classes4.dex */
public final class jb implements com.tencent.maas.camstudio.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f299730a;

    public jb(di5.l lVar) {
        this.f299730a = lVar;
    }

    @Override // com.tencent.maas.camstudio.c0
    public final void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasSafeCamoSession", "first frame did present after switch template: " + str, null);
        kotlin.jvm.internal.o.d(str);
        this.f299730a.invoke(str);
    }
}
