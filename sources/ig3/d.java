package ig3;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Set f269922a = new HashSet();

    public final String a(int i16, Integer num) {
        if (num != null && num.intValue() == 0) {
            return String.valueOf(i16);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(num);
        return sb6.toString();
    }
}
