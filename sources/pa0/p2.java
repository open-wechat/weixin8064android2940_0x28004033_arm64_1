package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingDiscoverEntryWithPlayState;

/* loaded from: classes.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f326051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(z2 z2Var) {
        super(0);
        this.f326051d = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingDiscoverEntryWithPlayState());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig enableTingDiscoverEntryPlayState: " + iTa, null);
        return Boolean.valueOf(iTa == 1 && this.f326051d.Ca());
    }
}
