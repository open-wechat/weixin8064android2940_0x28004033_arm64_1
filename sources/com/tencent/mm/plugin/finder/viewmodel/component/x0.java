package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Calendar;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: e, reason: collision with root package name */
    public static final w0 f128236e = new w0(null);

    /* renamed from: a, reason: collision with root package name */
    public final int f128237a;

    /* renamed from: b, reason: collision with root package name */
    public final int f128238b;

    /* renamed from: c, reason: collision with root package name */
    public int f128239c;

    /* renamed from: d, reason: collision with root package name */
    public int f128240d;

    public x0(int i16, int i17) {
        this.f128237a = i16;
        this.f128238b = i17;
    }

    public final long a() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, (-this.f128238b) + 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("[dailyCount:");
        sb6.append(this.f128239c);
        sb6.append(" maxCount:");
        sb6.append(this.f128237a);
        sb6.append("], [bDaysCount:");
        sb6.append(this.f128240d);
        sb6.append(" maxDay:");
        sb6.append(this.f128238b);
        sb6.append("] total:");
        oh5.g gVar = b1.f125801n;
        sb6.append(((CopyOnWriteArrayList) ((oh5.n) b1.f125801n).getValue()).size());
        return sb6.toString();
    }
}
