package n41;

import java.util.UUID;

/* loaded from: classes8.dex */
public abstract class a {
    public static UUID a(String str) {
        int length = str.length();
        if (length == 4) {
            str = "0000" + str + "-0000-1000-8000-00805F9B34FB";
        } else if (length == 8) {
            str = str.concat("-0000-1000-8000-00805F9B34FB");
        } else if (length != 36) {
            throw new IllegalArgumentException("Invalid UUID name: ".concat(str));
        }
        return UUID.fromString(str);
    }
}
