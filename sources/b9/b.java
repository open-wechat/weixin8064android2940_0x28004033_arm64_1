package b9;

import j9.d0;
import java.util.Collections;
import java.util.List;
import y8.d;

/* loaded from: classes15.dex */
public final class b implements d {

    /* renamed from: d, reason: collision with root package name */
    public final y8.a[] f13090d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f13091e;

    public b(y8.a[] aVarArr, long[] jArr) {
        this.f13090d = aVarArr;
        this.f13091e = jArr;
    }

    @Override // y8.d
    public long a(int i16) {
        j9.a.a(i16 >= 0);
        long[] jArr = this.f13091e;
        j9.a.a(i16 < jArr.length);
        return jArr[i16];
    }

    @Override // y8.d
    public int h() {
        return this.f13091e.length;
    }

    @Override // y8.d
    public int i(long j16) {
        long[] jArr = this.f13091e;
        int iB = d0.b(jArr, j16, false, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y8.d
    public List j(long j16) {
        y8.a aVar;
        int iC = d0.c(this.f13091e, j16, true, false);
        return (iC == -1 || (aVar = this.f13090d[iC]) == null) ? Collections.emptyList() : Collections.singletonList(aVar);
    }
}
