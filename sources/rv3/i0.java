package rv3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class i0 extends f0 {
    public i0(kotlin.jvm.internal.h0 h0Var, View view, ViewGroup viewGroup, boolean z16, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, int i16) {
        super("AdHotDiscussedBarComponent", (androidx.lifecycle.y) h0Var.f292782d, view, viewGroup, i16, z16, a1Var, iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.String r0 = "isComponentExist"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic$bindAdHotDiscussedBarComponent$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r4 == 0) goto L16
            boolean r4 = r4.isValidAdHotDiscussedBarInfo()
            r2 = 1
            if (r4 != r2) goto L16
            goto L17
        L16:
            r2 = 0
        L17:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.i0.n(java.lang.Object):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic$bindAdHotDiscussedBarComponent$1");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic$bindAdHotDiscussedBarComponent$1");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        boolean zM = x8.m(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic$bindAdHotDiscussedBarComponent$1");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic$bindAdHotDiscussedBarComponent$1");
        return zM;
    }
}
