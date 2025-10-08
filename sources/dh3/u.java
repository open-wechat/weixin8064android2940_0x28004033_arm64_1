package dh3;

import com.tencent.mm.plugin.radar.ui.RadarSearchUI;

/* loaded from: classes10.dex */
public final class u implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ RadarSearchUI f211578a;

    public u(RadarSearchUI radarSearchUI) {
        this.f211578a = radarSearchUI;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        RadarSearchUI radarSearchUI = this.f211578a;
        if (!zBooleanValue) {
            radarSearchUI.finish();
        } else {
            int i16 = RadarSearchUI.f145776i;
            radarSearchUI.G6();
        }
    }
}
