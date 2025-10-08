package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigShakeDiscoverEntry;

/* loaded from: classes3.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n2 f326031d = new n2();

    public n2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iG = v55.c1.f378898a.g(new RepairerConfigShakeDiscoverEntry());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig enableShakeDiscoverEntry: " + iG, null);
        return Boolean.valueOf(iG == 1);
    }
}
