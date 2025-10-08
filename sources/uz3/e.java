package uz3;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.q1;
import com.tencent.mm.pluginsdk.ui.span.a1;
import ia0.f1;
import ja0.k0;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class e implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f377122a;

    /* renamed from: b, reason: collision with root package name */
    public final String f377123b;

    public e(pp ppVar, String str) {
        this.f377122a = new WeakReference(ppVar);
        this.f377123b = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        q1 q1Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$NickNameClickableReportCallBack");
        pp ppVar = (pp) this.f377122a.get();
        if (ppVar != null && (q1Var = ppVar.f160264v) != null) {
            q1Var.f160311b = 0;
            q1Var.a(view, obj);
            ((f1) ((k0) n0.c(k0.class))).Ka(this.f377123b, 6L);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$NickNameClickableReportCallBack");
    }
}
