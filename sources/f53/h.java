package f53;

/* loaded from: classes3.dex */
public final class h implements b {

    /* renamed from: d */
    public final /* synthetic */ i f225998d;

    public h(i iVar) {
        this.f225998d = iVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        i iVar = this.f225998d;
        iVar.b("onGetVideoSize, width: " + i16 + ", height:" + i17, new Object[0]);
        d dVar = iVar.f226001c;
        if (dVar != null) {
            dVar.y(iVar.f226000b, i16, i17);
        }
    }

    @Override // f53.b, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        i iVar = this.f225998d;
        iVar.b("tryStart again, video is prepared", new Object[0]);
        iVar.e();
    }
}
