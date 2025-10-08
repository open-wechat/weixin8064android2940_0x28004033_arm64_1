package c9;

import j9.d0;
import java.util.Collections;
import java.util.List;
import y8.d;

/* loaded from: classes15.dex */
public final class b implements d {

    /* renamed from: d, reason: collision with root package name */
    public final y8.a[] f20921d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f20922e;

    public b(y8.a[] aVarArr, long[] jArr) {
        this.f20921d = aVarArr;
        this.f20922e = jArr;
    }

    @Override // y8.d
    public long a(int i16) {
        j9.a.a(i16 >= 0);
        long[] jArr = this.f20922e;
        j9.a.a(i16 < jArr.length);
        return jArr[i16];
    }

    @Override // y8.d
    public int h() {
        return this.f20922e.length;
    }

    @Override // y8.d
    public int i(long j16) {
        long[] jArr = this.f20922e;
        int iB = d0.b(jArr, j16, false, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y8.d
    public List j(long j16) {
        y8.a aVar;
        int iC = d0.c(this.f20922e, j16, true, false);
        return (iC == -1 || (aVar = this.f20921d[iC]) == null) ? Collections.emptyList() : Collections.singletonList(aVar);
    }
}
