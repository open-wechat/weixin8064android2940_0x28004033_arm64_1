package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingCenterControllerBootPage;

/* loaded from: classes.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f326105d = new x2();

    public x2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Integer numValueOf = Integer.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingCenterControllerBootPage()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig tingBootPageFromAudioPanelBar: " + numValueOf.intValue(), null);
        return numValueOf;
    }
}
