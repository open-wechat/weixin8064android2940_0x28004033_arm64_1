package uz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.q1;
import com.tencent.mm.pluginsdk.ui.span.a1;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class d implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f377118a;

    public d(pp ppVar) {
        this.f377118a = new WeakReference(ppVar);
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        q1 q1Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$NickNameClickableCallBack");
        pp ppVar = (pp) this.f377118a.get();
        if (ppVar != null && (q1Var = ppVar.f160264v) != null) {
            if (obj instanceof pw3.g ? ((pw3.g) obj).f331467a : false) {
                q1Var.f160311b = 0;
            } else {
                q1Var.f160311b = 6;
            }
            q1Var.a(view, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$NickNameClickableCallBack");
    }
}
