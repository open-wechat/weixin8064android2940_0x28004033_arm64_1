package ge1;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public abstract class e {
    public static Enum a(String str, Class cls) {
        int iMax;
        if (cls.isEnum()) {
            iMax = 0;
            for (Object obj : cls.getEnumConstants()) {
                iMax = Math.max(((Enum) obj).name().length(), iMax);
            }
        } else {
            iMax = 0;
        }
        if (!x8.K0(str) && str.length() <= iMax) {
            String upperCase = str.toUpperCase();
            for (Enum r36 : (Enum[]) cls.getEnumConstants()) {
                if (upperCase.equals(r36.name())) {
                    return r36;
                }
            }
        }
        return null;
    }

    public static Integer b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            try {
                return Integer.valueOf((int) Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
