package tr3;

import android.os.MessageQueue;
import android.view.View;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import java.util.LinkedList;
import vr3.o;

/* loaded from: classes4.dex */
public final class b implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f366738d;

    public b(f fVar) {
        this.f366738d = fVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        View viewD;
        SnsMethodCalculate.markStartTimeMs("queueIdle", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$doPreloadWhenIdle$1");
        f fVar = this.f366738d;
        String strC3 = f.C3(fVar);
        StringBuilder sb6 = new StringBuilder("doPreloadWhenIdle, isDestroyed=");
        SnsMethodCalculate.markStartTimeMs("access$getMIsDestroyed$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z16 = fVar.f366750e;
        SnsMethodCalculate.markEndTimeMs("access$getMIsDestroyed$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        sb6.append(z16);
        m2.j(strC3, sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$getMIsDestroyed$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z17 = fVar.f366750e;
        SnsMethodCalculate.markEndTimeMs("access$getMIsDestroyed$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        if (!z17) {
            SnsMethodCalculate.markStartTimeMs("access$getMCachePool$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            SnsMethodCalculate.markEndTimeMs("access$getMCachePool$p", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            o oVar = fVar.f366752g;
            oVar.getClass();
            SnsMethodCalculate.markStartTimeMs("preloadOne", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
            LinkedList linkedList = (LinkedList) oVar.f385688b;
            if (linkedList.size() != 0) {
                SnsMethodCalculate.markEndTimeMs("preloadOne", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                zr3.a aVar = oVar.f385689c;
                if (aVar != null && (viewD = aVar.d(oVar.f385687a)) != null) {
                    linkedList.offer(viewD);
                }
                m2.j("BaseAdLayoutCachePool", "preload, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 5);
                SnsMethodCalculate.markEndTimeMs("preloadOne", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdLayoutCachePool");
            }
        }
        SnsMethodCalculate.markEndTimeMs("queueIdle", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$doPreloadWhenIdle$1");
        return false;
    }
}
