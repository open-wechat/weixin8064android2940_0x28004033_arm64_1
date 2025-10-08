package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122528d;

    public m1(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122528d = textStatusCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$refreshSwitchSceneView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a20 a20Var = a20.f118939a;
        int iY0 = a20Var.Y0();
        TextStatusCommentFooter textStatusCommentFooter = this.f122528d;
        if (iY0 > 0) {
            a20Var.u1(0);
            View switchSceneTip = textStatusCommentFooter.getSwitchSceneTip();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(switchSceneTip, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$refreshSwitchSceneView$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$refreshSwitchSceneView$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(textStatusCommentFooter.getContext());
            w2Var.f(R.layout.d0f);
            oj.o0(((TextView) w2Var.f125216f.findViewById(R.id.fsz)).getPaint(), 0.8f);
            View viewFindViewById = w2Var.f125216f.findViewById(R.id.fsx);
            kotlin.jvm.internal.o.d(viewFindViewById);
            TextStatusCommentFooter.a(textStatusCommentFooter, viewFindViewById, 1, new k1(textStatusCommentFooter, w2Var));
            View viewFindViewById2 = w2Var.f125216f.findViewById(R.id.fsy);
            kotlin.jvm.internal.o.d(viewFindViewById2);
            TextStatusCommentFooter.a(textStatusCommentFooter, viewFindViewById2, 2, new l1(textStatusCommentFooter, w2Var));
            w2Var.i();
        } else {
            TextStatusCommentFooter.b(textStatusCommentFooter);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$refreshSwitchSceneView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
