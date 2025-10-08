package sg;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import java.util.List;
import nh.w0;
import yh.p$$j;

/* loaded from: classes11.dex */
public final class p implements t0 {

    /* renamed from: a */
    public final /* synthetic */ w0 f355760a;

    /* renamed from: b */
    public final /* synthetic */ q f355761b;

    public p(w0 w0Var, q qVar) {
        this.f355760a = w0Var;
        this.f355761b = qVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        xg.b bVar;
        if (((xg.b) obj).f423250n >= 300000) {
            w0 w0Var = this.f355760a;
            float fS = w0Var.s();
            q qVar = this.f355761b;
            if (fS >= qVar.f355764f) {
                StringBuilder sb6 = new StringBuilder("#alert ");
                t tVar = qVar.f355762d;
                sb6.append(tVar.f355772a);
                sb6.append(": loop=");
                sb6.append(tVar.f355775d);
                sb6.append(", minute=");
                int i16 = qVar.f355763e;
                sb6.append(i16);
                sb6.append(", cpuLoad=");
                sb6.append(w0Var.s());
                sb6.append(", threshold=");
                float f16 = qVar.f355764f;
                sb6.append(f16);
                m2.j("MicroMsg.battery.CpuAlertInspector", sb6.toString(), null);
                int i17 = tVar.f355775d;
                Bundle bundle = w0Var.f436317i;
                bundle.putInt("cpu-alert-loop", i17);
                bundle.putInt("cpu-alert-postMin", i16);
                bundle.putFloat("cpu-alert-threshold", f16);
                bundle.putInt("cpu-alert-everFg", t.f355768e ? 1 : 0);
                List list = yh.p.f436776a;
                String str = w0Var.f436327s;
                if ((str.equals("canary") || str.equals("biz")) && (bVar = w0Var.f436320l) != null) {
                    w0Var.p(new p$$j(w0Var, bVar, str));
                }
                int i18 = tVar.f355775d + 1;
                tVar.a();
                tVar.c(i18);
            }
        }
    }
}
