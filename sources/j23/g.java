package j23;

/* loaded from: classes8.dex */
public interface g {
    static /* synthetic */ void b(g gVar, l23.z zVar, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onResult");
        }
        if ((i16 & 2) != 0) {
            obj = null;
        }
        gVar.a(zVar, obj);
    }

    void a(l23.z zVar, Object obj);
}
