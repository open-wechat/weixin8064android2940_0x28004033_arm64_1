package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161245d;

    public c2(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161245d = snsCommentEmoticonDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$onCreate$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsCommentEmoticonDetailUI.f161027n;
        SnsMethodCalculate.markStartTimeMs("access$runExitAnimation", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        this.f161245d.P6();
        SnsMethodCalculate.markEndTimeMs("access$runExitAnimation", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$onCreate$4");
    }
}
