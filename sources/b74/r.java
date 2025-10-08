package b74;

/* loaded from: classes14.dex */
public interface r {
    static /* synthetic */ void a(r rVar, h hVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDownloadStop");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        rVar.d(hVar, str);
    }

    static /* synthetic */ void b(r rVar, b bVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDownloadStart");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        rVar.c(bVar, str);
    }

    void c(b bVar, String str);

    void d(h hVar, String str);
}
