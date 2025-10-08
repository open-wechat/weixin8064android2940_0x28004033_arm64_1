package com.tencent.mm.plugin.finder.feed;

import java.util.GregorianCalendar;
import java.util.Map;

/* loaded from: classes2.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b3 f100464d = new b3();

    public b3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Map map = com.tencent.mm.plugin.finder.assist.w2.f97150a;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long timeInMillis = jLongValue - new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5)).getTimeInMillis();
        return Boolean.valueOf(!(timeInMillis >= 0 && timeInMillis < 86400000));
    }
}
