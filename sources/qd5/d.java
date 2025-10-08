package qd5;

/* loaded from: classes15.dex */
public abstract class d extends f {
    @Override // qd5.f
    public void e(ld5.e eVar) {
    }

    public void h(String str, int i16) {
        gd5.h.a("Soter.BaseSoterPrepareKeyTask", "soter: marking preference. key: %s, status: %d", str, Integer.valueOf(i16));
        synchronized (md5.d.class) {
            if (md5.d.b().c() != null) {
                md5.d.b().c().edit().putInt(str, i16).commit();
            }
        }
    }
}
