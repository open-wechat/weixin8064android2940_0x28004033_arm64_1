package t90;

import com.tencent.mm.autogen.events.OpenCanvasEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ln;

/* loaded from: classes.dex */
public class z4 extends com.tencent.mm.sdk.event.n {
    public z4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String strC;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.OpenCanvasLsn");
        OpenCanvasEvent openCanvasEvent = (OpenCanvasEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.OpenCanvasLsn");
        ln lnVar = openCanvasEvent.f51938g;
        if (lnVar.f213530f == 1) {
            strC = mx3.s1.b().d(lnVar.f213525a, lnVar.f213526b, lnVar.f213527c, lnVar.f213528d);
        } else {
            long jE1 = x8.E1(lnVar.f213525a);
            String strJ = pw3.l0.J(lnVar.f213531g);
            String str = lnVar.f213532h;
            int i16 = lnVar.f213529e;
            mx3.a aVar = new mx3.a();
            aVar.f307504d = false;
            strC = mx3.s1.b().c(jE1, lnVar.f213527c, lnVar.f213533i, lnVar.f213528d, i16, strJ, str, aVar);
        }
        openCanvasEvent.f51939h.f213598a = strC;
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OpenCanvasLsn");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.OpenCanvasLsn");
        return false;
    }
}
