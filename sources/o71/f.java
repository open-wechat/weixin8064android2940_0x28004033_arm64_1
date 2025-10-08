package o71;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f317014d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean zBooleanValue;
        boolean z16 = false;
        if (((e) bv4.n0.c(e.class)) != null) {
            if (vs4.c.a()) {
                zBooleanValue = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                zBooleanValue = false;
            }
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            if (e0Var != null) {
                zBooleanValue = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_wxa_video_interrupt_cache, zBooleanValue);
                m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "cancelCacheWhenPlay, expt is " + zBooleanValue, null);
            }
            Boolean boolValueOf = r4.H("xweb_abtest_command").contains("video_cancel_cache_when_play_command_value") ? Boolean.valueOf(r4.H("xweb_abtest_command").getBoolean("video_cancel_cache_when_play_command_value", false)) : null;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
            z16 = zBooleanValue;
            m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "cancelCacheWhenPlay: " + z16, null);
        }
        return Boolean.valueOf(z16);
    }
}
