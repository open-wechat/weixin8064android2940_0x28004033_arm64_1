package dh3;

import android.os.Message;
import com.tencent.mm.plugin.radar.ui.RadarStateView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public final class f0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ RadarStateView f211529a;

    public f0(RadarStateView radarStateView) {
        this.f211529a = radarStateView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = RadarStateView.f145795m;
        RadarStateView radarStateView = this.f211529a;
        radarStateView.d();
        radarStateView.c();
    }
}
