package h54;

/* loaded from: classes9.dex */
public interface b {
    static /* synthetic */ void e0(b bVar, String str, int i16, String str2, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onObserver");
        }
        if ((i17 & 4) != 0) {
            str2 = "";
        }
        bVar.H3(str, i16, str2);
    }

    void H3(String str, int i16, String str2);
}
