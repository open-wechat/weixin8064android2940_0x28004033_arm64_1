package b;

import android.os.SystemClock;
import hb5.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: g */
    public static b f10499g;

    /* renamed from: b */
    public hb5.b f10501b;

    /* renamed from: c */
    public List f10502c;

    /* renamed from: a */
    public AtomicInteger f10500a = new AtomicInteger(0);

    /* renamed from: d */
    public int f10503d = 0;

    /* renamed from: e */
    public long f10504e = 0;

    /* renamed from: f */
    public final k.b f10505f = new k.b(new a(this), 15L);

    public static b c() {
        if (f10499g == null) {
            synchronized (b.class) {
                if (f10499g == null) {
                    f10499g = new b();
                }
            }
        }
        return f10499g;
    }

    public final ArrayList a() {
        return "Https".equals(this.f10501b.f260475i) ? new ArrayList(Arrays.asList("119.29.29.99", "119.28.28.99")) : new ArrayList(Arrays.asList("119.29.29.98", "119.28.28.98"));
    }

    public String b() {
        if (this.f10503d != 0 && this.f10504e > 0 && SystemClock.elapsedRealtime() - this.f10504e >= 600000) {
            this.f10503d = 0;
            this.f10500a.set(0);
        }
        if (this.f10500a.get() >= 3) {
            if (this.f10503d == 0) {
                this.f10504e = SystemClock.elapsedRealtime();
            }
            if (this.f10503d >= this.f10502c.size() - 1) {
                this.f10503d = 0;
                this.f10504e = 0L;
            } else {
                this.f10503d++;
            }
            this.f10500a.set(0);
            g.b.b("IP Changed\uff1a" + ((String) this.f10502c.get(this.f10503d)), new Object[0]);
        }
        return (String) this.f10502c.get(this.f10503d);
    }

    public void d() {
        if ("Https".equals(this.f10501b.f260475i) || !j.f260490b.f260483q) {
            return;
        }
        k.b bVar = this.f10505f;
        Timer timer = bVar.f285250a;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        bVar.f285250a = timer2;
        timer2.schedule(new k.a(bVar), bVar.f285251b.longValue());
    }
}
