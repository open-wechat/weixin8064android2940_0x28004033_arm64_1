package bi1;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingCenterStyle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final c0 f16250d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Integer numValueOf = Integer.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingCenterStyle()));
        m2.j("MicroMsg.AudioPanelTaskBarConfig", "tingConfig audioPanelStyleConfig: " + numValueOf.intValue(), null);
        return numValueOf;
    }
}
