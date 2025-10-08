package f80;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import hr4.a0;

@cv4.b
/* loaded from: classes11.dex */
public class i extends w implements g80.e {
    public void aa(Context context) {
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setLaunchRecovery, dump recovery status:", null);
        hr4.j jVarB = hr4.j.b(context);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "crash count   = " + jVarB.f264596d.f264602a, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "crash time    = " + jVarB.f264593a, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "crash version = " + jVarB.f264594b, null);
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = context.getSharedPreferences("recovery_enable", 4);
        if (sharedPreferences == null) {
            throw new IllegalStateException("Persis#load() has not yet been called");
        }
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting enable       = " + (bundle.containsKey("enable") ? bundle.getBoolean("enable") : sharedPreferences.getBoolean("enable", true)), null);
        a0 a0Var = new a0(context);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting threshold 1  = " + a0Var.f264560a, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting threshold 2  = " + a0Var.f264561b, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting interval     = " + a0Var.f264562c, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting min interval = " + a0Var.f264564e, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting auto reset   = " + a0Var.f264565f, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setLaunchRecovery, main process will crash immediately", null);
        hr4.j jVarB2 = hr4.j.b(context);
        jVarB2.f264596d.f264602a = a0Var.f264560a;
        jVarB2.f264593a = System.currentTimeMillis();
        jVarB2.e();
        m2.s("MicroMsg.Recovery.RecoveryHelper", "setting new recovery status:", null);
        hr4.j jVarB3 = hr4.j.b(context);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "crash count   = " + jVarB3.f264596d.f264602a, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "crash time    = " + jVarB3.f264593a, null);
        m2.s("MicroMsg.Recovery.RecoveryHelper", "crash version = " + jVarB3.f264594b, null);
        throw new RuntimeException("setLaunchRecovery");
    }
}
