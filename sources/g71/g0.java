package g71;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class g0 {

    /* renamed from: h, reason: collision with root package name */
    public static final Comparator f236468h = new d0();

    /* renamed from: i, reason: collision with root package name */
    public static final Comparator f236469i = new e0();

    /* renamed from: a, reason: collision with root package name */
    public final int f236470a;

    /* renamed from: e, reason: collision with root package name */
    public int f236474e;

    /* renamed from: f, reason: collision with root package name */
    public int f236475f;

    /* renamed from: g, reason: collision with root package name */
    public int f236476g;

    /* renamed from: c, reason: collision with root package name */
    public final f0[] f236472c = new f0[5];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f236471b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public int f236473d = -1;

    public g0(int i16) {
        this.f236470a = i16;
    }

    public void a(int i16, float f16) {
        f0 f0Var;
        int i17 = this.f236473d;
        ArrayList arrayList = this.f236471b;
        if (i17 != 1) {
            Collections.sort(arrayList, f236468h);
            this.f236473d = 1;
        }
        int i18 = this.f236476g;
        f0[] f0VarArr = this.f236472c;
        if (i18 > 0) {
            int i19 = i18 - 1;
            this.f236476g = i19;
            f0Var = f0VarArr[i19];
        } else {
            f0Var = new f0(null);
        }
        int i26 = this.f236474e;
        this.f236474e = i26 + 1;
        f0Var.f236465a = i26;
        f0Var.f236466b = i16;
        f0Var.f236467c = f16;
        arrayList.add(f0Var);
        this.f236475f += i16;
        while (true) {
            int i27 = this.f236475f;
            int i28 = this.f236470a;
            if (i27 <= i28) {
                return;
            }
            int i29 = i27 - i28;
            f0 f0Var2 = (f0) arrayList.get(0);
            int i36 = f0Var2.f236466b;
            if (i36 <= i29) {
                this.f236475f -= i36;
                arrayList.remove(0);
                int i37 = this.f236476g;
                if (i37 < 5) {
                    this.f236476g = i37 + 1;
                    f0VarArr[i37] = f0Var2;
                }
            } else {
                f0Var2.f236466b = i36 - i29;
                this.f236475f -= i29;
            }
        }
    }

    public float b(float f16) {
        int i16 = this.f236473d;
        ArrayList arrayList = this.f236471b;
        if (i16 != 0) {
            Collections.sort(arrayList, f236469i);
            this.f236473d = 0;
        }
        float f17 = f16 * this.f236475f;
        int i17 = 0;
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            f0 f0Var = (f0) arrayList.get(i18);
            i17 += f0Var.f236466b;
            if (i17 >= f17) {
                return f0Var.f236467c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((f0) arrayList.get(arrayList.size() - 1)).f236467c;
    }
}
