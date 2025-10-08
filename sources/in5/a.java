package in5;

/* loaded from: classes7.dex */
public abstract class a {
    public static void a(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return;
        }
        if (obj == null || !obj.equals(obj2)) {
            if ((obj instanceof String) && (obj2 instanceof String)) {
                throw new c("", (String) obj, (String) obj2);
            }
            String strB = b(null, obj, obj2);
            throw new AssertionError(strB != null ? strB : "");
        }
    }

    public static String b(String str, Object obj, Object obj2) {
        String strConcat = "";
        if (str != null && !str.equals("")) {
            strConcat = str.concat(" ");
        }
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (!strValueOf.equals(strValueOf2)) {
            return strConcat + "expected:<" + strValueOf + "> but was:<" + strValueOf2 + ">";
        }
        return strConcat + "expected: " + obj.getClass().getName() + "<" + strValueOf + "> but was: " + obj2.getClass().getName() + "<" + strValueOf2 + ">";
    }
}
