package sf2;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f355306a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f355307b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f355308c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public int f355309d;

    public final String a(HashMap map) {
        String strValueOf;
        int i16 = this.f355309d - 1;
        String string = "";
        int i17 = 0;
        while (true) {
            strValueOf = "0";
            if (i17 >= i16) {
                break;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            Integer num = (Integer) map.get(Integer.valueOf(i17));
            if (num != null) {
                strValueOf = String.valueOf(num);
            }
            sb6.append(strValueOf);
            sb6.append(',');
            string = sb6.toString();
            i17++;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        Integer num2 = (Integer) map.get(Integer.valueOf(this.f355309d - 1));
        sb7.append(num2 != null ? String.valueOf(num2) : "0");
        return sb7.toString();
    }
}
