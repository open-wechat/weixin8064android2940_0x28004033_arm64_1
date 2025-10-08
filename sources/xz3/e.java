package xz3;

import android.os.Bundle;
import android.view.View;
import au3.l;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.p;

/* loaded from: classes4.dex */
public final class e implements l {

    /* renamed from: a */
    public final /* synthetic */ g f428522a;

    public e(g gVar) {
        this.f428522a = gVar;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$mCardAnimPrepareListener$1");
        g gVar = this.f428522a;
        String strJ = gVar.j();
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("ad_no_click_anim", false);
            SnsMethodCalculate.markStartTimeMs("access$prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            gVar.getClass();
            SnsMethodCalculate.markStartTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = gVar.f428527r;
            if (iVar != null) {
                iVar.N(gVar.f428525p, bundle);
            }
            SnsMethodCalculate.markEndTimeMs("prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            SnsMethodCalculate.markEndTimeMs("access$prepareFullCardAnimation", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        } catch (Throwable th6) {
            p.c(strJ, th6);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$mCardAnimPrepareListener$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$mCardAnimPrepareListener$1");
        vu3.d dVarA = this.f428522a.A();
        View view = dVarA != null ? dVarA.f386235z : null;
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$mCardAnimPrepareListener$1");
        return view;
    }
}
