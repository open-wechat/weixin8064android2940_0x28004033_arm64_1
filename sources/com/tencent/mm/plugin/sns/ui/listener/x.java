package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159856d;

    public x(i iVar) {
        this.f159856d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f159856d;
        r1 r1Var = new r1(i.s(iVar));
        if (!(view.getTag() instanceof String)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20");
            return;
        }
        String str = (String) view.getTag();
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        m2.j("MicroMsg.TimelineClickListener", "delItemListener local id:" + str + ", id:" + snsInfoJ1.field_snsId, null);
        r1Var.g(snsInfoJ1.field_snsId == 0 ? i.s(iVar).getResources().getString(R.string.jg8) : i.s(iVar).getResources().getString(R.string.jg7));
        r1Var.n(i.s(iVar).getResources().getString(R.string.f46338t0));
        r1Var.k(i.s(iVar).getResources().getColor(R.color.f36314a31));
        r1Var.l(new w(this, view));
        r1Var.j(i.s(iVar).getResources().getString(R.string.f46319sg));
        r1Var.i(new v(this));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$20");
    }
}
