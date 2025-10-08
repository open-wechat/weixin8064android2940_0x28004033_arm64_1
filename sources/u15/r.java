package u15;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class r {
    public static final long a(String str) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Throwable th6) {
            vi.j.d("Matrix.Safe", th6, "", new Object[0]);
            return 0L;
        }
    }

    public static final q b(Object obj) {
        return new q(obj, a("9999-11-11"));
    }
}
