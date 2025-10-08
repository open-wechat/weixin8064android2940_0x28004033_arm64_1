package pj5;

import com.eclipsesource.mmv8.Platform;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.p0;
import ph5.v;
import ph5.z;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a */
    public final int[] f327795a;

    /* renamed from: b */
    public final int f327796b;

    /* renamed from: c */
    public final int f327797c;

    /* renamed from: d */
    public final int f327798d;

    /* renamed from: e */
    public final List f327799e;

    public a(int... numbers) {
        List listQ0;
        o.g(numbers, "numbers");
        this.f327795a = numbers;
        Integer numP = z.P(numbers, 0);
        this.f327796b = numP != null ? numP.intValue() : -1;
        Integer numP2 = z.P(numbers, 1);
        this.f327797c = numP2 != null ? numP2.intValue() : -1;
        Integer numP3 = z.P(numbers, 2);
        this.f327798d = numP3 != null ? numP3.intValue() : -1;
        if (numbers.length <= 3) {
            listQ0 = p0.f327427d;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listQ0 = n0.Q0(((ph5.h) v.e(numbers)).subList(3, numbers.length));
        }
        this.f327799e = listQ0;
    }

    public final boolean a(int i16, int i17, int i18) {
        int i19 = this.f327796b;
        if (i19 > i16) {
            return true;
        }
        if (i19 < i16) {
            return false;
        }
        int i26 = this.f327797c;
        if (i26 > i17) {
            return true;
        }
        return i26 >= i17 && this.f327798d >= i18;
    }

    public boolean equals(Object obj) {
        if (obj != null && o.b(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            if (this.f327796b == aVar.f327796b && this.f327797c == aVar.f327797c && this.f327798d == aVar.f327798d && o.b(this.f327799e, aVar.f327799e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i16 = this.f327796b;
        int i17 = i16 + (i16 * 31) + this.f327797c;
        int i18 = i17 + (i17 * 31) + this.f327798d;
        return i18 + (i18 * 31) + this.f327799e.hashCode();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = this.f327795a;
        int length = iArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = iArr[i16];
            if (!(i17 != -1)) {
                break;
            }
            arrayList.add(Integer.valueOf(i17));
        }
        return arrayList.isEmpty() ? Platform.UNKNOWN : n0.e0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
