package dh;

import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes9.dex */
public final class l0 implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f211398a = new l0();

    @Override // dh.u0
    public Object apply(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Calendar calendar = Calendar.getInstance();
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.o.f(calendar, "calendar");
        calendar.add(14, timeZone.getOffset(calendar.getTimeInMillis()));
        return new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, Locale.getDefault()).format(new Date(jLongValue));
    }
}
