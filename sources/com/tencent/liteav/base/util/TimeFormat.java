package com.tencent.liteav.base.util;

import com.tencent.liteav.base.Log;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes8.dex */
public class TimeFormat {
    public static String format(long j16, String str) {
        try {
            return new SimpleDateFormat(str).format(new Date(j16));
        } catch (Exception e16) {
            Log.i("TimeFormat", "toString: Date conversion failed.", e16);
            return "";
        }
    }

    public static long fromString(String str, String str2) throws ParseException {
        try {
            Date date = new SimpleDateFormat(str2).parse(str);
            if (date == null) {
                return 0L;
            }
            return date.getTime();
        } catch (Exception e16) {
            Log.i("TimeFormat", "formString: Date conversion failed.", e16);
            return 0L;
        }
    }
}
