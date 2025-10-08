package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class uf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f160697d;

    public uf(SnsCommentFooter snsCommentFooter) {
        this.f160697d = snsCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsCommentFooter snsCommentFooter = this.f160697d;
        snsCommentFooter.setModeClick(true);
        StringBuilder sb6 = new StringBuilder("state onClick");
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int i16 = snsCommentFooter.f157362w;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int i17 = snsCommentFooter.f157362w;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (i17 == 0) {
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            SnsMethodCalculate.markStartTimeMs("switchToSmileState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "switchToSmileState", null);
            snsCommentFooter.F(true);
            snsCommentFooter.f157362w = 1;
            snsCommentFooter.f157341h.j();
            snsCommentFooter.q();
            snsCommentFooter.M();
            snsCommentFooter.setToSendTextColor(false);
            snsCommentFooter.f157340g.setImageResource(R.drawable.f38040o2);
            snsCommentFooter.f157340g.setContentDescription(snsCommentFooter.getContext().getString(R.string.axm));
            SnsMethodCalculate.markEndTimeMs("switchToSmileState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            snsCommentFooter.P();
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$7");
    }
}
