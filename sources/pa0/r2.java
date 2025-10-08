package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingRadioChannelEnableMusicBanner;

/* loaded from: classes.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f326064d = new r2();

    public r2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingRadioChannelEnableMusicBanner());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig enableTingRadioChannelMusicBanner: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
