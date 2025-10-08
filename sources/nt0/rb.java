package nt0;

/* loaded from: classes15.dex */
public class rb extends tb {
    public rb(ub ubVar) {
        super(ubVar, null);
    }

    @Override // nt0.tb
    public boolean a(ua uaVar) {
        if (System.currentTimeMillis() - uaVar.f314496f <= 86400000 || com.tencent.mm.sdk.platformtools.x8.O(uaVar.f314495e, 0) <= 0) {
            return false;
        }
        ub.b(uaVar.f314494d, uaVar.f314495e);
        uaVar.f314495e = "0";
        uaVar.f314496f = System.currentTimeMillis();
        return true;
    }
}
