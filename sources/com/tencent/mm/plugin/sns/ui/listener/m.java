package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.MaskImageButton;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class m implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159832d;

    public m(i iVar) {
        this.f159832d = iVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        String str = (String) view.getTag();
        if (x8.K0(str)) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10");
            return true;
        }
        if (str.equals(l4.lb())) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10");
            return true;
        }
        Object obj = ((MaskImageButton) view).f196866i;
        String str2 = (obj == null || !(obj instanceof String)) ? "" : (String) obj;
        new Intent();
        SnsInfo snsInfoJ1 = l4.ic().J1(str2);
        if (snsInfoJ1 != null && snsInfoJ1.isAd()) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10");
            return false;
        }
        int[] iArr = new int[2];
        if (view.getTag(R.id.ohu) instanceof int[]) {
            iArr = (int[]) view.getTag(R.id.ohu);
        }
        new o55.r(i.s(this.f159832d)).h(view, new j(this, snsInfoJ1), new l(this, snsInfoJ1, str, str2), iArr[0], iArr[1]);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10");
        return false;
    }
}
