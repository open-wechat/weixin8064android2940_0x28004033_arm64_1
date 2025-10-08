package j42;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public abstract class r0 {
    public static final String a(long j16, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (j16 < 3600000) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        if (jCurrentTimeMillis < 600000) {
            String string = context.getString(R.string.f47916f34);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (600000 <= jCurrentTimeMillis && jCurrentTimeMillis < 3600000) {
            String string2 = context.getString(R.string.f47917f35, Long.valueOf(jCurrentTimeMillis / 60000));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (3600000 <= jCurrentTimeMillis && jCurrentTimeMillis < 86400000) {
            String string3 = context.getString(R.string.f47915f33, Long.valueOf(jCurrentTimeMillis / 3600000));
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            return string3;
        }
        if (86400000 <= jCurrentTimeMillis && jCurrentTimeMillis < 604800000) {
            long j17 = jCurrentTimeMillis / 86400000;
            String string4 = j17 == 1 ? context.getString(R.string.f38) : context.getString(R.string.f47914f32, Long.valueOf(j17));
            kotlin.jvm.internal.o.d(string4);
            return string4;
        }
        if (604800000 <= jCurrentTimeMillis && jCurrentTimeMillis < 2592000000L) {
            String string5 = context.getString(R.string.f37, Long.valueOf(jCurrentTimeMillis / 604800000));
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            return string5;
        }
        if (!(2592000000L <= jCurrentTimeMillis && jCurrentTimeMillis < 31536000000L)) {
            return "";
        }
        String string6 = context.getString(R.string.f36, Long.valueOf(jCurrentTimeMillis / 2592000000L));
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        return string6;
    }
}
