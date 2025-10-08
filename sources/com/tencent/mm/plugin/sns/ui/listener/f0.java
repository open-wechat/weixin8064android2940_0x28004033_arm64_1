package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q84;

/* loaded from: classes4.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159773d;

    public f0(i iVar) {
        this.f159773d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        int width;
        int height;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$29");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$29", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof i2) {
            i2 i2Var = (i2) view.getTag();
            q84 q84Var = (q84) i2Var.f158742a.ContentObj.f408750h.get(0);
            a2 a2VarIc = l4.ic();
            String str3 = i2Var.f158743b;
            a2VarIc.g1(str3);
            String strD = f6.d(l4.ga(), q84Var.f408099d);
            String strT = pw3.x0.T(q84Var);
            if (w6.k(strD + strT)) {
                str = strD + strT;
                str2 = strD + pw3.x0.W(q84Var);
            } else {
                str = "";
                str2 = "";
            }
            if (w6.k(strD + pw3.x0.a0(q84Var))) {
                str = strD + pw3.x0.a0(q84Var);
                str2 = strD + pw3.x0.c0(q84Var);
            }
            int[] iArr = new int[2];
            View viewFindViewById = view.findViewById(R.id.chp);
            if (viewFindViewById != null) {
                viewFindViewById.getLocationInWindow(iArr);
                width = viewFindViewById.getWidth();
                height = viewFindViewById.getHeight();
            } else {
                view.getLocationInWindow(iArr);
                width = view.getWidth();
                height = view.getHeight();
            }
            Intent intent = new Intent();
            i iVar = this.f159773d;
            intent.setClass(i.s(iVar), SnsOnlineVideoActivity.class);
            intent.putExtra("intent_videopath", str);
            intent.putExtra("intent_thumbpath", str2);
            intent.putExtra("intent_localid", str3);
            intent.putExtra("intent_isad", false);
            intent.putExtra("intent_from_scene", i.o(iVar));
            intent.putExtra("img_gallery_left", iArr[0]);
            intent.putExtra("img_gallery_top", iArr[1]);
            intent.putExtra("img_gallery_width", width);
            intent.putExtra("img_gallery_height", height);
            Activity activityS = i.s(iVar);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activityS, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$29", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityS.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activityS, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$29", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            i.s(iVar).overridePendingTransition(0, 0);
            i.R(i.s(iVar), i2Var.f158742a);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$29", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$29");
    }
}
