package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.lr;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159759d;

    public c0(i iVar) {
        this.f159759d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$25");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof String) {
            String str = (String) view.getTag();
            m2.j("MicroMsg.TimelineClickListener", "localId " + str, null);
            s5.r(r2.m(str));
            s5.q(r2.m(str));
            l4.Vc().d();
            i iVar = this.f159759d;
            iVar.C();
            if (i.l(iVar) != null) {
                lr lrVar = (lr) i.l(iVar);
                lrVar.getClass();
                SnsMethodCalculate.markStartTimeMs("onPostError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$49");
                lrVar.f159869a.K6().f(c14.i.class);
                SnsMethodCalculate.markEndTimeMs("onPostError", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$49");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$25");
    }
}
