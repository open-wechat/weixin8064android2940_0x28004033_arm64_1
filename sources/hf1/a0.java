package hf1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;
import dz0.a7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261063d;

    public a0(BizCommentFooter bizCommentFooter) {
        this.f261063d = bizCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$refreshSwitchSceneView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizCommentFooter bizCommentFooter = this.f261063d;
        if (((a7) bizCommentFooter.getFinderConfigService()).ya() > 0) {
            ((a7) bizCommentFooter.getFinderConfigService()).getClass();
            a20.f118939a.u1(0);
            View switchSceneTip = bizCommentFooter.getSwitchSceneTip();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(switchSceneTip, arrayList2.toArray(), "com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$refreshSwitchSceneView$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$refreshSwitchSceneView$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            v1 v1Var = new v1(bizCommentFooter.getContext());
            v1Var.j(R.layout.dyp);
            oj.o0(((TextView) v1Var.f198618f.findViewById(R.id.fsz)).getPaint(), 0.8f);
            View viewFindViewById = v1Var.f198618f.findViewById(R.id.fsx);
            kotlin.jvm.internal.o.d(viewFindViewById);
            BizCommentFooter.b(bizCommentFooter, viewFindViewById, 1, new y(bizCommentFooter, v1Var));
            View viewFindViewById2 = v1Var.f198618f.findViewById(R.id.fsy);
            kotlin.jvm.internal.o.d(viewFindViewById2);
            BizCommentFooter.b(bizCommentFooter, viewFindViewById2, 2, new z(bizCommentFooter, v1Var));
            v1Var.q();
        } else {
            BizCommentFooter.c(bizCommentFooter);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$refreshSwitchSceneView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
