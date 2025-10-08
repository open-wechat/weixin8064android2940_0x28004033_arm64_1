package nt0;

/* loaded from: classes15.dex */
public abstract class tb {
    public tb(ub ubVar, hb hbVar) {
    }

    public abstract boolean a(ua uaVar);

    public ua b(int i16, Object... objArr) {
        int iO1 = 1;
        if (objArr != null && objArr.length > 0) {
            iO1 = com.tencent.mm.sdk.platformtools.x8.o1(objArr[0], 1);
        }
        ua uaVar = new ua();
        uaVar.f314494d = i16;
        uaVar.f314495e = "" + iO1;
        uaVar.f314496f = 0L;
        return uaVar;
    }

    public void c(ua uaVar, Object... objArr) {
        int iO1 = 1;
        if (objArr != null && objArr.length > 0) {
            iO1 = com.tencent.mm.sdk.platformtools.x8.o1(objArr[0], 1);
        }
        uaVar.f314495e = "" + (com.tencent.mm.sdk.platformtools.x8.O(uaVar.f314495e, 0) + iO1);
    }
}
