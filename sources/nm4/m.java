package nm4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import wk5.h0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m f312783d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_wxgame_dynamic_card_keepalive_timeout_millseconds", "");
        kotlin.jvm.internal.o.f(strIa, "getExpt(...)");
        Long lH = h0.h(strIa);
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "destroyTimeout expt value is " + lH + ", default is: 30000", null);
        return Long.valueOf(lH != null ? lH.longValue() : 30000L);
    }
}
