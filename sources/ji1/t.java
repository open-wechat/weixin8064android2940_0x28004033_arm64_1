package ji1;

import bv4.n0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t f280200d = new t();

    public t() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(!((p1) ((com.tencent.mm.plugin.multitask.l0) n0.c(com.tencent.mm.plugin.multitask.l0.class))).da() ? false : r4.G().getBoolean("key_multi_float_ball_mode_enable", true));
        m2.j("MicroMsg.FloatBallSwitchUtil", "multiFloatBallModeForNoneMainProcess: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
