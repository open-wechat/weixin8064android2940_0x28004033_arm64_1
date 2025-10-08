package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class a1 implements n04.w {

    /* renamed from: a */
    public final /* synthetic */ b1 f159415a;

    public a1(b1 b1Var) {
        this.f159415a = b1Var;
    }

    @Override // n04.w
    public void l(String str) {
        View view;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$6");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        b1 b1Var = this.f159415a;
        String str2 = b1Var.f159422z;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        m2.j("MicroMsg.VideoTimeLineItem", "onDestroy UICallback %s, %s", str, str2);
        if (!x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
            String str3 = b1Var.f159422z;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
            if (str.equals(str3) && (view = b1Var.A) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem$6", "onDestroy", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem$6", "onDestroy", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                m2.j("MicroMsg.VideoTimeLineItem", "onDestroy show videoStatusIv", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem$6");
    }
}
