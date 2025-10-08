package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124237d;

    public g7(FinderCommentFooter finderCommentFooter) {
        this.f124237d = finderCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$refreshSwitchSceneView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) a20Var.A().p()).booleanValue();
        FinderCommentFooter finderCommentFooter = this.f124237d;
        if (zBooleanValue) {
            if (Build.VERSION.SDK_INT >= 27) {
                finderCommentFooter.getSwitchClickLayout().performHapticFeedback(3);
            } else {
                finderCommentFooter.getSwitchClickLayout().performHapticFeedback(3);
            }
        }
        if (a20Var.Y0() > 0) {
            a20Var.u1(0);
            View switchSceneTip = finderCommentFooter.getSwitchSceneTip();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(switchSceneTip, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter$refreshSwitchSceneView$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$refreshSwitchSceneView$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderCommentFooter.setSwitchSceneTipHeight(0.0f);
            finderCommentFooter.getSwitchSceneTip().post(new d7(finderCommentFooter));
            if (((Boolean) a20Var.A().p()).booleanValue()) {
                FinderCommentFooter.d(finderCommentFooter);
            } else {
                w2 w2Var = new w2(finderCommentFooter.getContext());
                w2Var.f(R.layout.b9u);
                com.tencent.mm.ui.oj.o0(((TextView) w2Var.f125216f.findViewById(R.id.fsz)).getPaint(), 0.8f);
                View viewFindViewById = w2Var.f125216f.findViewById(R.id.fsx);
                kotlin.jvm.internal.o.d(viewFindViewById);
                FinderCommentFooter.b(finderCommentFooter, viewFindViewById, 1, new e7(finderCommentFooter, w2Var));
                View viewFindViewById2 = w2Var.f125216f.findViewById(R.id.fsy);
                kotlin.jvm.internal.o.d(viewFindViewById2);
                FinderCommentFooter.b(finderCommentFooter, viewFindViewById2, 2, new f7(finderCommentFooter, w2Var));
                w2Var.i();
            }
        } else {
            FinderCommentFooter.d(finderCommentFooter);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$refreshSwitchSceneView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
