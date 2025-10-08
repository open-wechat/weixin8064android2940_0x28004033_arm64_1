package pa0;

/* loaded from: classes6.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f326023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(z2 z2Var) {
        super(0);
        this.f326023d = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ting_music_play_app_android_v1, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig enableRemoveTaskController: " + iSa, null);
        if (iSa == 1 && this.f326023d.Fa()) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
