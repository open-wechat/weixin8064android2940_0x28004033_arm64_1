package he5;

import java.util.Arrays;

/* loaded from: classes15.dex */
public class b extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int[] f260948e;

    public b(int i16, int[] iArr) {
        super(i16);
        this.f260948e = iArr;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        int[] iArr = this.f260948e;
        int length = iArr.length;
        int length2 = bVar.f260948e.length;
        if (length != length2) {
            return je5.c.f(length, length2);
        }
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = iArr[i16];
            int i18 = bVar.f260948e[i16];
            if (i17 != i18) {
                return je5.c.f(i17, i18);
            }
        }
        return 0;
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof b) && compareTo((b) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return Arrays.hashCode(this.f260948e);
    }
}
