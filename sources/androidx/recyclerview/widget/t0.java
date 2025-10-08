package androidx.recyclerview.widget;

import android.util.SparseIntArray;

/* loaded from: classes9.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseIntArray f7910a = new SparseIntArray();

    public int a(int i16, int i17) {
        int iC = c(i16);
        int i18 = 0;
        int i19 = 0;
        for (int i26 = 0; i26 < i16; i26++) {
            int iC2 = c(i26);
            i18 += iC2;
            if (i18 == i17) {
                i19++;
                i18 = 0;
            } else if (i18 > i17) {
                i19++;
                i18 = iC2;
            }
        }
        return i18 + iC > i17 ? i19 + 1 : i19;
    }

    public int b(int i16, int i17) {
        int iC = c(i16);
        if (iC == i17) {
            return 0;
        }
        int i18 = 0;
        for (int i19 = 0; i19 < i16; i19++) {
            int iC2 = c(i19);
            i18 += iC2;
            if (i18 == i17) {
                i18 = 0;
            } else if (i18 > i17) {
                i18 = iC2;
            }
        }
        if (iC + i18 <= i17) {
            return i18;
        }
        return 0;
    }

    public abstract int c(int i16);

    public void d() {
        this.f7910a.clear();
    }
}
