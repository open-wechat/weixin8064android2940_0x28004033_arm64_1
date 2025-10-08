package sx;

import bv4.n0;
import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsInitCGIGlobalSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.q;
import v55.c1;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public static final e f359443d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_ecs_init_cgi_use_new, 1) == 1;
        m2.j("MicroMsg.EcsInitCgiHandler", "useEcsNewLogic useNew:" + z16, null);
        return Boolean.valueOf(c1.f378898a.g(new RepairerConfigEcsInitCGIGlobalSwitch()) != 1 ? z16 : true);
    }
}
