package ki3;

/* loaded from: classes13.dex */
public final class u2 implements com.tencent.mm.plugin.mmsight.ui.b2 {

    /* renamed from: a */
    public final /* synthetic */ z2 f290286a;

    public u2(z2 z2Var) {
        this.f290286a = z2Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.b2
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordButtonPlugin", "onProgressFinish", null);
        this.f290286a.k(z16);
    }
}
