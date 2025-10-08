package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class wp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp f161473d;

    public wp(pp ppVar) {
        this.f161473d = ppVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        pp ppVar = this.f161473d;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getParent() == null || !(view.getParent() instanceof SnsCommentCollapseLayout)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$8");
            return;
        }
        if (((SnsCommentCollapseLayout) view.getParent()).getTag() == null || !(((SnsCommentCollapseLayout) view.getParent()).getTag() instanceof u1)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$8");
            return;
        }
        u1 u1Var = (u1) ((SnsCommentCollapseLayout) view.getParent()).getTag();
        if (u1Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$8");
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("sns_text_show", u1Var.f160677c);
            intent.putExtra("sns_local_id", u1Var.f160675a);
            intent.putExtra("sns_comment_buf", u1Var.f160679e.toByteArray());
            intent.putExtra("sns_content_source", 2);
            intent.setClass(ppVar.f160251i, SnsSingleTextViewUI.class);
            MMActivity mMActivity = ppVar.f160251i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(mMActivity, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mMActivity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(mMActivity, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsTimeLineBaseAdapter", e16, "commentCollapse click exception.", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$8");
    }
}
