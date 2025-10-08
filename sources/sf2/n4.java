package sf2;

import java.util.Calendar;
import wq4.u04;

/* loaded from: classes2.dex */
public final class n4 {

    /* renamed from: a */
    public static final n4 f355482a = new n4();

    public final boolean a(u04 u04Var) {
        kotlin.jvm.internal.o.g(u04Var, "<this>");
        if (u04Var.getInteger(1) > 0) {
            md2.j4 j4Var = md2.j4.f304079a;
            long j16 = u04Var.getLong(0);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j16);
            int i16 = calendar.get(1);
            int i17 = calendar.get(2);
            int i18 = calendar.get(5);
            Calendar calendar2 = Calendar.getInstance();
            int i19 = calendar2.get(1);
            int i26 = calendar2.get(2);
            if (i16 < i19 || (i16 == i19 && i17 < i26) || (i16 == i19 && i17 == i26 && i18 < calendar2.get(5))) {
                u04Var.set(1, 0);
                u04Var.set(2, 0L);
                u04Var.set(0, 0L);
                return true;
            }
        }
        return false;
    }
}
