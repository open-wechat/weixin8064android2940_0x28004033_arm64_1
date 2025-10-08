package ah1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes7.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3430e;

    public n0(a1 a1Var, long j16) {
        this.f3429d = a1Var;
        this.f3430e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        u1 u1Var = u1.f87319a;
        char c16 = w4.z(a3.f181960a) ? (char) 2 : w4.t(a3.f181960a) ? (char) 1 : (char) 0;
        Context context = a3.f181960a;
        if (c16 == 1) {
            string = context.getString(R.string.f46673mv4);
            kotlin.jvm.internal.o.d(string);
        } else if (c16 != 2) {
            string = context.getString(R.string.mxk);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = zf1.l.A(context);
            if (string == null) {
                string = "Unknown";
            }
        }
        com.tencent.wechat.aff.affroam.g0 g0Var = this.f3429d.f3310b;
        if (g0Var != null) {
            g0Var.u(this.f3430e, string);
        }
    }
}
