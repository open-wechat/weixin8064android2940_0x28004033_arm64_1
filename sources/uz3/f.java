package uz3;

import com.tencent.mm.plugin.sns.model.a7;
import com.tencent.mm.plugin.sns.model.b7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f implements a7 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f377125a;

    public f(a7 a7Var) {
        this.f377125a = new WeakReference(a7Var);
    }

    @Override // com.tencent.mm.plugin.sns.model.a7
    public void a(LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("getTargetUserNamesCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$SnsUnreadTipManagerCallbackDelegate");
        SnsMethodCalculate.markStartTimeMs("setOnSnsUnreadTipManagerCallback", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        b7.f154292J = null;
        SnsMethodCalculate.markEndTimeMs("setOnSnsUnreadTipManagerCallback", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        a7 a7Var = (a7) this.f377125a.get();
        if (a7Var == null) {
            SnsMethodCalculate.markEndTimeMs("getTargetUserNamesCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$SnsUnreadTipManagerCallbackDelegate");
        } else {
            a7Var.a(linkedList);
            SnsMethodCalculate.markEndTimeMs("getTargetUserNamesCallback", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$SnsUnreadTipManagerCallbackDelegate");
        }
    }
}
