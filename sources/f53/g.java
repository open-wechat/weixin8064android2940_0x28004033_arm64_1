package f53;

/* loaded from: classes3.dex */
public final class g implements b {

    /* renamed from: d */
    public final /* synthetic */ i f225997d;

    public g(i iVar) {
        this.f225997d = iVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        i iVar = this.f225997d;
        iVar.b("onGetVideoSize, width: " + i16 + ", height:" + i17, new Object[0]);
        d dVar = iVar.f226001c;
        if (dVar != null) {
            dVar.y(iVar.f226000b, i16, i17);
        }
    }

    @Override // f53.b, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        i iVar = this.f225997d;
        iVar.b("onCompletion", new Object[0]);
        iVar.f();
    }

    @Override // f53.b, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        i iVar = this.f225997d;
        iVar.b("throwError", new Object[0]);
        iVar.getClass();
        iVar.g(c.f225993i);
    }
}
