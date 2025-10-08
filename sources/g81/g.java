package g81;

/* loaded from: classes10.dex */
public interface g {
    static /* synthetic */ void c(g gVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConnectFailure");
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        gVar.b(str);
    }

    void a();

    void b(String str);
}
