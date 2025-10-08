package he5;

import java.util.Arrays;

/* loaded from: classes15.dex */
public class c extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int[] f260950e;

    public c(int i16, int[] iArr) {
        super(i16);
        this.f260950e = iArr;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        int[] iArr = this.f260950e;
        int length = iArr.length;
        int length2 = cVar.f260950e.length;
        if (length != length2) {
            return je5.c.f(length, length2);
        }
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = iArr[i16];
            int i18 = cVar.f260950e[i16];
            if (i17 != i18) {
                return je5.c.f(i17, i18);
            }
        }
        return 0;
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof c) && compareTo((c) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return Arrays.hashCode(this.f260950e);
    }
}
