package fg0;

import gl.y1;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f228911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f228913f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f228914g;

    public g(h hVar, long j16, boolean z16, String str) {
        this.f228914g = hVar;
        this.f228911d = j16;
        this.f228912e = z16;
        this.f228913f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i16 = calendar.get(7);
        int i17 = calendar.get(11);
        y1 y1Var = new y1();
        y1Var.field_msgid = this.f228911d;
        y1Var.field_timestamp = jCurrentTimeMillis;
        y1Var.field_dayOfWeek = i16;
        y1Var.field_hourOfDay = i17;
        boolean z16 = this.f228912e;
        y1Var.field_isfrom = z16 ? 1 : 0;
        y1Var.field_type = 1;
        y1Var.field_action = 2;
        y1Var.field_talker = this.f228913f;
        if (z16) {
            this.f228914g.f228915a.f228927a.G0(y1Var);
        }
    }
}
