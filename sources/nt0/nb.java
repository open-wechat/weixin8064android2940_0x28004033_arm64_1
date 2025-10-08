package nt0;

/* loaded from: classes15.dex */
public class nb extends tb {
    public nb(ub ubVar) {
        super(ubVar, null);
    }

    @Override // nt0.tb
    public boolean a(ua uaVar) {
        if (System.currentTimeMillis() - uaVar.f314496f <= 3600000 || uaVar.f314495e.length() <= 0) {
            return false;
        }
        ub.b(uaVar.f314494d, uaVar.f314495e);
        uaVar.f314495e = "";
        uaVar.f314496f = System.currentTimeMillis();
        return true;
    }

    @Override // nt0.tb
    public ua b(int i16, Object... objArr) {
        ua uaVar = new ua();
        uaVar.f314494d = i16;
        if (objArr != null && objArr.length > 0) {
            uaVar.f314495e = "" + objArr[0];
        }
        uaVar.f314496f = 0L;
        return uaVar;
    }

    @Override // nt0.tb
    public void c(ua uaVar, Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        uaVar.f314495e = "" + objArr[0];
    }
}
