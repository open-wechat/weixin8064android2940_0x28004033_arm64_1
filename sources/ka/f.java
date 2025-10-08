package ka;

import java.util.Arrays;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f287902a;

    /* renamed from: b, reason: collision with root package name */
    public final e f287903b;

    /* renamed from: c, reason: collision with root package name */
    public e f287904c;

    public f(String str, d dVar) {
        e eVar = new e(null);
        this.f287903b = eVar;
        this.f287904c = eVar;
        str.getClass();
        this.f287902a = str;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(32);
        sb6.append(this.f287902a);
        sb6.append('{');
        e eVar = this.f287903b.f287901c;
        String str = "";
        while (eVar != null) {
            Object obj = eVar.f287900b;
            sb6.append(str);
            String str2 = eVar.f287899a;
            if (str2 != null) {
                sb6.append(str2);
                sb6.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb6.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb6.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            eVar = eVar.f287901c;
            str = ", ";
        }
        sb6.append('}');
        return sb6.toString();
    }
}
