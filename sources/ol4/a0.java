package ol4;

import android.os.SystemClock;
import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import dw0.m0;
import wk.y0;

/* loaded from: classes13.dex */
public class a0 {

    /* renamed from: q, reason: collision with root package name */
    public static a0 f320524q;

    /* renamed from: a, reason: collision with root package name */
    public boolean f320525a;

    /* renamed from: b, reason: collision with root package name */
    public long f320526b;

    /* renamed from: c, reason: collision with root package name */
    public long f320527c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f320528d;

    /* renamed from: f, reason: collision with root package name */
    public Toast f320530f;

    /* renamed from: h, reason: collision with root package name */
    public y0 f320532h;

    /* renamed from: i, reason: collision with root package name */
    public m0 f320533i;

    /* renamed from: l, reason: collision with root package name */
    public ql4.a f320536l;

    /* renamed from: e, reason: collision with root package name */
    public long f320529e = -1;

    /* renamed from: j, reason: collision with root package name */
    public String f320534j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f320535k = "";

    /* renamed from: m, reason: collision with root package name */
    public pl4.l f320537m = null;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f320538n = new x(this);

    /* renamed from: o, reason: collision with root package name */
    public final q3 f320539o = new y(this);

    /* renamed from: p, reason: collision with root package name */
    public final e4 f320540p = new e4(new z(this), true);

    /* renamed from: g, reason: collision with root package name */
    public final eo.e f320531g = new eo.e(a3.f181960a);

    public static a0 a() {
        if (f320524q == null) {
            f320524q = new a0();
        }
        return f320524q;
    }

    public final void b() {
        if (this.f320525a) {
            this.f320539o.removeMessages(4096);
            if (this.f320534j.equals("speex")) {
                this.f320533i.stopRecord();
            } else {
                this.f320532h.b();
            }
            eo.e eVar = this.f320531g;
            if (eVar != null) {
                eVar.a();
            }
            long j16 = this.f320526b;
            long jElapsedRealtime = 0;
            if (j16 != 0) {
                boolean z16 = x8.f182599a;
                jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            }
            this.f320527c = jElapsedRealtime;
            boolean z17 = jElapsedRealtime < 800;
            this.f320540p.d();
            if (z17) {
                r6 r6Var = new r6(this.f320535k);
                if (r6Var.m()) {
                    r6Var.l();
                }
                this.f320538n.sendEmptyMessageDelayed(0, 500L);
            } else {
                long j17 = this.f320527c / 1000;
            }
            this.f320525a = false;
        }
    }
}
