package ah1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.impl.RoamBackupActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3504g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3505h;

    public u0(a1 a1Var, long j16, int i16, int i17, String str) {
        this.f3501d = a1Var;
        this.f3502e = j16;
        this.f3503f = i16;
        this.f3504g = i17;
        this.f3505h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference = RoamBackupActivity.f87208w;
        WeakReference weakReference2 = RoamBackupActivity.f87208w;
        RoamBackupActivity roamBackupActivity = weakReference2 != null ? (RoamBackupActivity) weakReference2.get() : null;
        boolean z16 = (roamBackupActivity == null || roamBackupActivity.isFinishing() || roamBackupActivity.isDestroyed()) ? false : true;
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34152u && z16) {
            m2.j(this.f3501d.f3309a, "Skip force notify, because RoamUI on foreground. pkgId=" + this.f3502e, null);
            return;
        }
        Context context = a3.f181960a;
        m2.j(this.f3501d.f3309a, "[For delete] do force notify, packageId=" + this.f3502e + ", deleteType=" + this.f3503f + ", errorCode=" + this.f3504g + ", title=" + this.f3505h, null);
        String string = this.f3503f == 0 ? this.f3504g == 0 ? context.getString(R.string.f48646mw4) : context.getString(R.string.f48645mw3) : this.f3504g == 0 ? context.getString(R.string.mw6) : context.getString(R.string.mw5);
        kotlin.jvm.internal.o.d(string);
        String string2 = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        yr2.q qVar = new yr2.q(string2, this.f3505h, string, System.currentTimeMillis(), new t0(this.f3501d, this.f3502e, this.f3503f, context));
        as2.l1 l1Var = (as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa();
        l1Var.f(qVar);
        l1Var.c();
        ((rd5.t0) rd5.t0.f344539d).j(new s0(l1Var, qVar), 5000L);
    }
}
