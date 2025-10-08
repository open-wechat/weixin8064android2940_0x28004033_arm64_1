package com.tencent.mm.feature.performance;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public final class p3 implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public static final p3 f63683a = new p3();

    @Override // o0.a
    public Object apply(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Calendar calendar = Calendar.getInstance();
        calendar.add(14, TimeZone.getDefault().getOffset(calendar.getTimeInMillis()));
        return new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date(jLongValue));
    }
}
