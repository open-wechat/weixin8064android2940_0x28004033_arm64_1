package com.tencent.mm.plugin.sns.ui;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import wq4.r50;

/* loaded from: classes4.dex */
public class sx implements View.OnClickListener {
    public sx(rw rwVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null && view.getTag() != null && (view.getTag() instanceof y5)) {
            TimeLineObject timeLineObject = ((y5) view.getTag()).f161718a;
            WeakReference weakReference = ((y5) view.getTag()).f161719b;
            if (timeLineObject != null && (r50Var = timeLineObject.ContentObj) != null && r50Var.f408756q != null && weakReference != null && weakReference.get() != null) {
                View view2 = (View) weakReference.get();
                Rect rect = new Rect();
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                int i16 = iArr[0];
                rect.set(i16, iArr[1], view2.getMeasuredWidth() + i16, iArr[1] + view2.getMeasuredHeight());
                tv0.q.b(view.getContext(), timeLineObject.ContentObj.f408756q, rect);
            }
            String str = ((y5) view.getTag()).f161720c;
            String str2 = timeLineObject.UserName;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            rw.J(str2, str, -1);
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$3");
    }
}
