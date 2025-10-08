package tb4;

/* loaded from: classes10.dex */
public final class h3 implements ea.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ui3.z f363127d;

    public h3(ui3.z zVar) {
        this.f363127d = zVar;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i iVar) {
        if (iVar != null) {
            int i16 = iVar.f219939e;
            ui3.z zVar = this.f363127d;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TemplateNormalModeSelectPlugin", "onSelect template mode", null);
                ui3.z.p(zVar, ui3.y.f373259x2, null, 2, null);
            } else if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TemplateNormalModeSelectPlugin", "onSelect normal mode", null);
                ui3.z.p(zVar, ui3.y.f373263y2, null, 2, null);
            }
        }
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
    }
}
