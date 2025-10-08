package pp1;

import android.os.SystemClock;
import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import dw0.m0;
import jt.x0;
import jt.z0;
import qp1.n;
import wk.y0;

/* loaded from: classes13.dex */
public class g {

    /* renamed from: q, reason: collision with root package name */
    public static g f329379q;

    /* renamed from: a, reason: collision with root package name */
    public boolean f329380a;

    /* renamed from: b, reason: collision with root package name */
    public long f329381b;

    /* renamed from: c, reason: collision with root package name */
    public long f329382c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f329383d;

    /* renamed from: f, reason: collision with root package name */
    public Toast f329385f;

    /* renamed from: h, reason: collision with root package name */
    public x0 f329387h;

    /* renamed from: i, reason: collision with root package name */
    public z0 f329388i;

    /* renamed from: l, reason: collision with root package name */
    public rp1.a f329391l;

    /* renamed from: e, reason: collision with root package name */
    public long f329384e = -1;

    /* renamed from: j, reason: collision with root package name */
    public String f329389j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f329390k = "";

    /* renamed from: m, reason: collision with root package name */
    public n f329392m = null;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f329393n = new d(this);

    /* renamed from: o, reason: collision with root package name */
    public final q3 f329394o = new e(this);

    /* renamed from: p, reason: collision with root package name */
    public final e4 f329395p = new e4(new f(this), true);

    /* renamed from: g, reason: collision with root package name */
    public final eo.e f329386g = new eo.e(a3.f181960a);

    public static g a() {
        if (f329379q == null) {
            f329379q = new g();
        }
        return f329379q;
    }

    public final void b() {
        if (this.f329380a) {
            this.f329394o.removeMessages(4096);
            if (this.f329389j.equals("speex")) {
                ((m0) this.f329388i).stopRecord();
            } else {
                ((y0) this.f329387h).b();
            }
            eo.e eVar = this.f329386g;
            if (eVar != null) {
                eVar.a();
            }
            long j16 = this.f329381b;
            long jElapsedRealtime = 0;
            if (j16 != 0) {
                boolean z16 = x8.f182599a;
                jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            }
            this.f329382c = jElapsedRealtime;
            boolean z17 = jElapsedRealtime < 800;
            this.f329395p.d();
            if (z17) {
                r6 r6Var = new r6(this.f329390k);
                if (r6Var.m()) {
                    r6Var.l();
                }
                this.f329393n.sendEmptyMessageDelayed(0, 500L);
            } else {
                long j17 = this.f329382c / 1000;
            }
            this.f329380a = false;
        }
    }
}
