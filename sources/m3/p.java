package m3;

/* loaded from: classes14.dex */
public abstract class p {
    public static ma.a a(m mVar) {
        k kVar = new k();
        o oVar = new o(kVar);
        kVar.f302100b = oVar;
        kVar.f302099a = mVar.getClass();
        try {
            Object objAttachCompleter = mVar.attachCompleter(kVar);
            if (objAttachCompleter != null) {
                kVar.f302099a = objAttachCompleter;
            }
        } catch (Exception e16) {
            j jVar = oVar.f302105e;
            jVar.getClass();
            if (j.f302094i.b(jVar, null, new e(e16))) {
                j.b(jVar);
            }
        }
        return oVar;
    }
}
