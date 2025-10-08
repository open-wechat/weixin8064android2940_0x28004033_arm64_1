package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class o2 implements com.tencent.wechat.iam.biz.n {

    /* renamed from: a */
    public final /* synthetic */ v2 f145301a;

    public o2(v2 v2Var) {
        this.f145301a = v2Var;
    }

    @Override // com.tencent.wechat.iam.biz.n
    public final void complete(boolean z16) {
        v2 v2Var = this.f145301a;
        Object value = ((oh5.n) v2Var.L).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFocus$7", "complete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFocus$7", "complete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value2 = ((oh5.n) v2Var.f145392J).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        View view2 = (View) value2;
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFocus$7", "complete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFocus$7", "complete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value3 = ((oh5.n) v2Var.N).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        View view3 = (View) value3;
        int i18 = z16 ? 8 : 0;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFocus$7", "complete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFocus$7", "complete", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
