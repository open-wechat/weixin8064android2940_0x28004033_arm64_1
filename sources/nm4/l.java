package nm4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import wk5.h0;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final l f312782d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_wxgame_dynamic_card_cache_size", "");
        kotlin.jvm.internal.o.f(strIa, "getExpt(...)");
        Integer numG = h0.g(strIa);
        m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "exptValue card cache size is " + numG + ", defaultsize : 8", null);
        return Integer.valueOf(numG != null ? numG.intValue() : 8);
    }
}
