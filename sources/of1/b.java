package of1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public static final b f319261d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_ting_disable_not_replace_live_floatball, 0);
        m2.j("MicroMsg.BizAudioFloatBallAnimationUIC", "tingConfig disableNotReplacedFinderLiveFloat: " + iSa, null);
        return Boolean.valueOf(iSa == 1);
    }
}
