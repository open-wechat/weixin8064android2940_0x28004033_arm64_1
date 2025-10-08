package sh1;

import java.util.Calendar;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Calendar f356342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Calendar f356343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f356344f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Calendar calendar, Calendar calendar2, boolean z16) {
        super(1);
        this.f356342d = calendar;
        this.f356343e = calendar2;
        this.f356344f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Calendar date = (Calendar) obj;
        kotlin.jvm.internal.o.g(date, "date");
        long timeInMillis = date.getTimeInMillis();
        Calendar calendar = this.f356342d;
        if (timeInMillis < calendar.getTimeInMillis()) {
            date.setTimeInMillis(calendar.getTimeInMillis());
        }
        long timeInMillis2 = date.getTimeInMillis();
        Calendar calendar2 = this.f356343e;
        if (timeInMillis2 > calendar2.getTimeInMillis()) {
            date.setTimeInMillis(calendar2.getTimeInMillis());
        }
        if (this.f356344f) {
            date.set(11, 0);
            date.set(12, 0);
            date.set(13, 0);
            date.set(14, 0);
        } else {
            date.set(11, 23);
            date.set(12, 59);
            date.set(13, 59);
            date.set(14, 999);
        }
        return oh5.f0.f319900a;
    }
}
