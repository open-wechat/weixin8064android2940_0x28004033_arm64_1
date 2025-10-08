package ia0;

import java.text.SimpleDateFormat;

/* loaded from: classes7.dex */
public final class j1 implements s53.z {
    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        p64.k0 k0Var = p64.k0.f325366a;
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        if (qy1.d.g().j("clicfg_text_status_do_not_disturb_mode_feature_and", "0", false, false).equals("1") && d0Var != null && kotlin.jvm.internal.o.b(d0Var.f351945b, "insert")) {
            ((rd5.t0) rd5.t0.f344539d).h(new p64.h0(d0Var), "TextStatusDoNotDisturbModeThread");
        }
    }
}
