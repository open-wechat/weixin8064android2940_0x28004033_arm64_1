package bf;

/* loaded from: classes8.dex */
public interface l {
    static /* synthetic */ void a(l lVar, a aVar, int i16, String str, String str2, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleReport");
        }
        lVar.b(aVar, (i17 & 2) != 0 ? 0 : i16, (i17 & 4) != 0 ? "" : str, (i17 & 8) != 0 ? "" : str2, (i17 & 16) != 0 ? false : z16);
    }

    void b(a aVar, int i16, String str, String str2, boolean z16);
}
