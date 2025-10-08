package v50;

import android.os.Handler;
import bv4.n0;
import com.tencent.mm.app.r2;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.plugin.multitask.w0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes6.dex */
public final class k implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String activity) {
        o.g(activity, "activity");
        i1 i1Var = (i1) n0.c(i1.class);
        i1Var.getClass();
        m2.j(i1Var.f141636d, "onAppBackground, activity:%s", activity);
        w0 w0Var = i1.f141634w;
        if (w0Var != null) {
            ((MultiTaskUIC) w0Var).S3(x.INSTANCE.f51246n);
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String activity) {
        o.g(activity, "activity");
        i1 i1Var = (i1) n0.c(i1.class);
        i1Var.getClass();
        m2.j(i1Var.f141636d, "onAppForeground, activity:%s", activity);
        if (x.INSTANCE.f51246n && j1.a()) {
            boolean zV0 = x8.V0(a3.f181960a);
            m2.j(i1Var.f141636d, "onAppForeground isTopApplication: %b", Boolean.valueOf(zV0));
            if (zV0) {
                w0 w0Var = i1.f141634w;
                if (w0Var != null) {
                    ((MultiTaskUIC) w0Var).S3(true);
                }
                i1Var.Ta();
            }
        }
    }
}
