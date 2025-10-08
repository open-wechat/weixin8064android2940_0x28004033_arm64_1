package fg0;

import gl.y1;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f228901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228902e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f228903f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f228904g;

    public c(d dVar, long j16, boolean z16, String str) {
        this.f228904g = dVar;
        this.f228901d = j16;
        this.f228902e = z16;
        this.f228903f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i16 = calendar.get(7);
        int i17 = calendar.get(11);
        y1 y1Var = new y1();
        y1Var.field_msgid = this.f228901d;
        y1Var.field_timestamp = jCurrentTimeMillis;
        y1Var.field_dayOfWeek = i16;
        y1Var.field_hourOfDay = i17;
        y1Var.field_isfrom = this.f228902e ? 1 : 0;
        y1Var.field_type = 3;
        y1Var.field_action = 2;
        y1Var.field_talker = this.f228903f;
        this.f228904g.f228905a.f228927a.G0(y1Var);
    }
}
