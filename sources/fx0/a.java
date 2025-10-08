package fx0;

/* loaded from: classes8.dex */
public interface a {
    static /* synthetic */ void a(a aVar, int i16, String str, String str2, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callback");
        }
        if ((i17 & 4) != 0) {
            str2 = "";
        }
        aVar.b(i16, str, str2);
    }

    void b(int i16, String str, String str2);
}
