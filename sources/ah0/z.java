package ah0;

/* loaded from: classes7.dex */
public interface z {
    static /* synthetic */ void a(z zVar, String str, boolean z16, w wVar, String str2, boolean z17, boolean z18, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: assertTrue");
        }
        zVar.b(str, z16, (i16 & 4) != 0 ? w.f3298e : wVar, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? true : z17, (i16 & 32) != 0 ? false : z18, (i16 & 64) != 0 ? y.f3304d : aVar);
    }

    static /* synthetic */ void d(z zVar, String str, boolean z16, w wVar, String str2, boolean z17, boolean z18, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: assertFalse");
        }
        zVar.c(str, z16, (i16 & 4) != 0 ? w.f3298e : wVar, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? true : z17, (i16 & 32) != 0 ? false : z18, (i16 & 64) != 0 ? x.f3303d : aVar);
    }

    void b(String str, boolean z16, w wVar, String str2, boolean z17, boolean z18, di5.a aVar);

    void c(String str, boolean z16, w wVar, String str2, boolean z17, boolean z18, di5.a aVar);
}
