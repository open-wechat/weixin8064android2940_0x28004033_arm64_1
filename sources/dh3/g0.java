package dh3;

import android.os.Message;
import com.tencent.mm.plugin.radar.ui.RadarTipsView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes12.dex */
public final class g0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ RadarTipsView f211531a;

    public g0(RadarTipsView radarTipsView) {
        this.f211531a = radarTipsView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f211531a.setVisibility(8);
    }
}
