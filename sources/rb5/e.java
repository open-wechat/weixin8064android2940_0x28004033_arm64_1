package rb5;

import android.text.Spanned;
import java.lang.reflect.Array;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Class f344130a;

    /* renamed from: b, reason: collision with root package name */
    public int f344131b = 0;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f344132c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f344133d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f344134e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f344135f;

    public e(Class cls) {
        this.f344130a = cls;
    }

    public Object a(int i16, int i17) {
        for (int i18 = 0; i18 < this.f344131b; i18++) {
            if (this.f344133d[i18] < i17 && this.f344134e[i18] > i16) {
                return this.f344132c[i18];
            }
        }
        return null;
    }

    public void b(Spanned spanned, int i16, int i17) {
        Object[] objArr;
        Class cls = this.f344130a;
        Object[] spans = spanned.getSpans(i16, i17, cls);
        int length = spans.length;
        if (length > 0 && ((objArr = this.f344132c) == null || objArr.length < length)) {
            this.f344132c = (Object[]) Array.newInstance((Class<?>) cls, length);
            this.f344133d = new int[length];
            this.f344134e = new int[length];
            this.f344135f = new int[length];
        }
        this.f344131b = 0;
        for (Object obj : spans) {
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (spanStart != spanEnd) {
                int spanFlags = spanned.getSpanFlags(obj);
                Object[] objArr2 = this.f344132c;
                int i18 = this.f344131b;
                objArr2[i18] = obj;
                this.f344133d[i18] = spanStart;
                this.f344134e[i18] = spanEnd;
                this.f344135f[i18] = spanFlags;
                this.f344131b = i18 + 1;
            }
        }
    }
}
