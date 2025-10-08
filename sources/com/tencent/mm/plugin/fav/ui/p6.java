package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.text.format.DateFormat;
import com.tencent.mm.R;
import java.util.GregorianCalendar;

/* loaded from: classes7.dex */
public abstract class p6 {
    public static CharSequence a(Context context, long j16) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j16);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
        return gregorianCalendar2.get(1) == gregorianCalendar.get(1) ? gregorianCalendar2.get(6) == gregorianCalendar.get(6) ? is4.a.r(context, R.string.cdq) : gregorianCalendar.get(6) - gregorianCalendar2.get(6) == 1 ? is4.a.r(context, R.string.cdp) : qp4.m1.d(context.getString(R.string.cdo), j16 / 1000) : qp4.m1.d(context.getString(R.string.cbf), j16 / 1000);
    }

    public static CharSequence b(Context context, int i16) {
        if (i16 <= 0) {
            return context.getString(R.string.ccs, 0, 0);
        }
        return context.getString(R.string.ccs, Integer.valueOf(i16 / 60), Integer.valueOf(i16 % 60));
    }

    public static CharSequence c(Context context, long j16) {
        if (j16 < 3600000) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
        if (timeInMillis > 0 && timeInMillis <= 86400000) {
            return context.getString(R.string.fd_);
        }
        long timeInMillis2 = gregorianCalendar2.getTimeInMillis() - j16;
        if (timeInMillis2 > 0 && timeInMillis2 <= 86400000) {
            return context.getString(R.string.fdi);
        }
        new GregorianCalendar().setTimeInMillis(j16);
        int timeInMillis3 = (int) ((gregorianCalendar.getTimeInMillis() - j16) / 86400000);
        int i16 = timeInMillis3 >= 1 ? timeInMillis3 : 1;
        return i16 > 30 ? DateFormat.format(context.getString(R.string.cbf), j16) : context.getResources().getQuantityString(R.plurals.l, i16, Integer.valueOf(i16));
    }
}
