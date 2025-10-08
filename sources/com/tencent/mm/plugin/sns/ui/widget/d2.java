package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d2 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161257d;

    public d2(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161257d = snsCommentEmoticonDetailUI;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$onCreate$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$onCreate$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = SnsCommentEmoticonDetailUI.f161027n;
        SnsMethodCalculate.markStartTimeMs("access$longClickToShowAddEmoticonSheet", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI = this.f161257d;
        snsCommentEmoticonDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("longClickToShowAddEmoticonSheet", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) snsCommentEmoticonDetailUI, 1, false);
        i1Var.f198461i = new z1(snsCommentEmoticonDetailUI);
        i1Var.f198469q = new a2(snsCommentEmoticonDetailUI);
        i1Var.u();
        SnsMethodCalculate.markEndTimeMs("longClickToShowAddEmoticonSheet", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$longClickToShowAddEmoticonSheet", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$onCreate$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$onCreate$5");
        return true;
    }
}
