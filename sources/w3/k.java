package w3;

import java.util.List;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f388715a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f388716b;

    public k(List list, List list2) {
        int size = list.size();
        this.f388715a = new int[size];
        this.f388716b = new float[size];
        for (int i16 = 0; i16 < size; i16++) {
            this.f388715a[i16] = ((Integer) list.get(i16)).intValue();
            this.f388716b[i16] = ((Float) list2.get(i16)).floatValue();
        }
    }

    public k(int i16, int i17) {
        this.f388715a = new int[]{i16, i17};
        this.f388716b = new float[]{0.0f, 1.0f};
    }

    public k(int i16, int i17, int i18) {
        this.f388715a = new int[]{i16, i17, i18};
        this.f388716b = new float[]{0.0f, 0.5f, 1.0f};
    }
}
