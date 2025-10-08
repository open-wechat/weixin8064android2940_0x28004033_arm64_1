package dh3;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarTipsView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes12.dex */
public final class l0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ RadarTipsView f211542a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(RadarTipsView radarTipsView, Looper looper) {
        super(looper);
        this.f211542a = radarTipsView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        int i17 = RadarTipsView.f145802v;
        RadarTipsView radarTipsView = this.f211542a;
        radarTipsView.getClass();
        if (i16 == 0) {
            radarTipsView.b();
            return;
        }
        if (i16 == radarTipsView.f145809m) {
            if (radarTipsView.f145815s && radarTipsView.f145816t) {
                String string = radarTipsView.getContext().getString(R.string.hr4);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                radarTipsView.f(string, -1);
                return;
            }
            return;
        }
        if (i16 == radarTipsView.f145811o) {
            radarTipsView.e();
        } else if (i16 == radarTipsView.f145812p) {
            radarTipsView.a();
        }
    }
}
