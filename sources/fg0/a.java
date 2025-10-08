package fg0;

import gl.y1;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f228896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f228898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f228899g;

    public a(b bVar, long j16, boolean z16, String str) {
        this.f228899g = bVar;
        this.f228896d = j16;
        this.f228897e = z16;
        this.f228898f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i16 = calendar.get(7);
        int i17 = calendar.get(11);
        y1 y1Var = new y1();
        y1Var.field_msgid = this.f228896d;
        y1Var.field_timestamp = jCurrentTimeMillis;
        y1Var.field_dayOfWeek = i16;
        y1Var.field_hourOfDay = i17;
        y1Var.field_isfrom = this.f228897e ? 1 : 0;
        y1Var.field_type = 3;
        y1Var.field_action = 1;
        y1Var.field_talker = this.f228898f;
        this.f228899g.f228900a.f228927a.G0(y1Var);
    }
}
