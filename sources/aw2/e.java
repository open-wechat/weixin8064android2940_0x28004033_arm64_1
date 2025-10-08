package aw2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.GregorianCalendar;
import java.util.HashMap;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f10090a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f10091b;

    static {
        new HashMap();
        new HashMap();
        f10090a = new HashMap();
        f10091b = new HashMap();
    }

    public static String a(Context context, long j16) throws Resources.NotFoundException {
        int i16;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (j16 < 3600000) {
            return "";
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        HashMap map = f10090a;
        boolean zContainsKey = map.containsKey(Long.valueOf(j16));
        HashMap map2 = f10091b;
        if (zContainsKey) {
            if (timeInMillis - ((Long) map.get(Long.valueOf(j16))).longValue() >= 60000) {
                map.remove(Long.valueOf(j16));
            } else if (map2.containsKey(Long.valueOf(j16))) {
                return (String) map2.get(Long.valueOf(j16));
            }
        }
        long j17 = timeInMillis - j16;
        if (j17 < 60000) {
            return context.getString(R.string.fmp);
        }
        long j18 = j17 / 3600000;
        if (j18 == 0) {
            int i17 = (int) (j17 / 60000);
            i16 = i17 >= 1 ? i17 : 1;
            String quantityString = context.getResources().getQuantityString(R.plurals.f45647k, i16, Integer.valueOf(i16));
            map2.put(Long.valueOf(j16), quantityString);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return quantityString;
        }
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        long timeInMillis2 = j16 - gregorianCalendar2.getTimeInMillis();
        if (timeInMillis2 > 0 && timeInMillis2 <= 86400000) {
            int i18 = (int) j18;
            i16 = i18 >= 1 ? i18 : 1;
            String quantityString2 = context.getResources().getQuantityString(R.plurals.f45646j, i16, Integer.valueOf(i16));
            map2.put(Long.valueOf(j16), quantityString2);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return quantityString2;
        }
        long timeInMillis3 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
        if (timeInMillis3 > 0 && timeInMillis3 <= 86400000) {
            String string = context.getString(R.string.fdi);
            map2.put(Long.valueOf(j16), string);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string;
        }
        int timeInMillis4 = (int) (((gregorianCalendar2.getTimeInMillis() + 86400000) - j16) / 86400000);
        i16 = timeInMillis4 >= 1 ? timeInMillis4 : 1;
        String quantityString3 = context.getResources().getQuantityString(R.plurals.f45648l, i16, Integer.valueOf(i16));
        map2.put(Long.valueOf(j16), quantityString3);
        map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
        return quantityString3;
    }
}
