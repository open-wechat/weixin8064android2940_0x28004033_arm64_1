package j1;

import java.util.Arrays;

/* loaded from: classes12.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f275614a = new int[10];

    /* renamed from: b, reason: collision with root package name */
    public int f275615b;

    public final int a() {
        int[] iArr = this.f275614a;
        int i16 = this.f275615b - 1;
        this.f275615b = i16;
        return iArr[i16];
    }

    public final void b(int i16) {
        int i17 = this.f275615b;
        int[] iArr = this.f275614a;
        if (i17 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.o.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f275614a = iArrCopyOf;
        }
        int[] iArr2 = this.f275614a;
        int i18 = this.f275615b;
        this.f275615b = i18 + 1;
        iArr2[i18] = i16;
    }
}
