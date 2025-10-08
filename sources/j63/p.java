package j63;

/* loaded from: classes14.dex */
public interface p {
    static /* synthetic */ String a(p pVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTagPrefix");
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        return ((q) pVar).f(str);
    }

    q63.b b();

    p63.c c();
}
