package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import wq4.ev6;

/* loaded from: classes4.dex */
public class ix implements View.OnClickListener {
    public ix(rw rwVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$24");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "appbrandHomeRedirectListener", null);
        if (!(view.getTag() instanceof TimeLineObject)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$24");
            return;
        }
        TimeLineObject timeLineObject = (TimeLineObject) view.getTag();
        ev6 ev6Var = timeLineObject.weappInfo;
        if (ev6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "appbrandRedirectListener username is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$24");
            return;
        }
        String str = ev6Var.f398540d;
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "username: " + str, null);
        dl.jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        jxVar.f213339d = 1009;
        jxVar.f213340e = timeLineObject.Id + ":" + timeLineObject.UserName;
        jxVar.f213356u = timeLineObject.Id;
        jxVar.f213358w = 2;
        jxVar.f213357v = timeLineObject.UserName;
        startAppBrandUIFromOuterEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$24");
    }
}
