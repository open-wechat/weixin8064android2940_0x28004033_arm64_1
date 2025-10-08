package bi1;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingCenterRecommendMusicList;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final b0 f16248d = new b0();

    public b0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingCenterRecommendMusicList());
        m2.j("MicroMsg.AudioPanelTaskBarConfig", "tingConfig audioPanelEnableRecommend: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
