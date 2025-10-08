package bi1;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingCenterControllerEnable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final e0 f16254d = new e0();

    public e0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingCenterControllerEnable());
        m2.j("MicroMsg.AudioPanelTaskBarConfig", "tingConfig showAudioPanelConfig: " + iTa, null);
        return Integer.valueOf(iTa);
    }
}
