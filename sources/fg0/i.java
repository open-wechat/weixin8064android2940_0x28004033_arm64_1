package fg0;

import gl.y1;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes9.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f228916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f228918f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f228919g;

    public i(j jVar, long j16, boolean z16, String str) {
        this.f228919g = jVar;
        this.f228916d = j16;
        this.f228917e = z16;
        this.f228918f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i16 = calendar.get(7);
        int i17 = calendar.get(11);
        y1 y1Var = new y1();
        y1Var.field_msgid = this.f228916d;
        y1Var.field_timestamp = jCurrentTimeMillis;
        y1Var.field_dayOfWeek = i16;
        y1Var.field_hourOfDay = i17;
        y1Var.field_isfrom = this.f228917e ? 1 : 0;
        y1Var.field_type = 2;
        y1Var.field_action = 1;
        y1Var.field_talker = this.f228918f;
        this.f228919g.f228920a.f228927a.G0(y1Var);
    }
}
