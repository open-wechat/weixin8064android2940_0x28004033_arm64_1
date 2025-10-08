package com.tencent.mm.ui.gridviewheaders;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.wcdb.core.Database;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public static a f195575c;

    /* renamed from: a, reason: collision with root package name */
    public final long f195576a;

    /* renamed from: b, reason: collision with root package name */
    public final long f195577b;

    public a() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        this.f195576a = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(5, 1);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        this.f195577b = calendar2.getTimeInMillis();
        Calendar.getInstance().getTimeInMillis();
    }

    public static a e() {
        if (f195575c == null) {
            synchronized (a.class) {
                f195575c = new a();
            }
        }
        return f195575c;
    }

    public long a(Date date) {
        if (date.getTime() >= this.f195576a) {
            return Database.DictDefaultMatchValue;
        }
        if (date.getTime() >= this.f195577b) {
            return 9223372036854775806L;
        }
        return (date.getYear() * 100) + date.getMonth();
    }

    public long b(long j16) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j16);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public String c(Date date, Context context) {
        return date.getTime() >= this.f195576a ? context.getString(R.string.jxs) : date.getTime() >= this.f195577b ? context.getString(R.string.jxr) : context.getString(R.string.bnc, Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1));
    }

    public String d(Date date, Context context) {
        if (date.getTime() >= this.f195576a) {
            return context.getString(R.string.jxs);
        }
        if (date.getTime() >= this.f195577b) {
            return context.getString(R.string.jxr);
        }
        return (date.getYear() + 1900) + "/" + (date.getMonth() + 1);
    }
}
