package qb2;

/* loaded from: classes3.dex */
public final class z9 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public static final z9 f335193d = new z9();

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        aa.f334160a.a(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveReporter", "cleanClientStatus", null);
        synchronized (sh0.w.f356154a) {
            sh0.w.f356155b.clear();
        }
        return true;
    }
}
