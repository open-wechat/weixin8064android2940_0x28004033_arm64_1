package r54;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342591d;

    public t(a0 a0Var) {
        this.f342591d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$handleDesc$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f342591d;
        String str = a0Var.f342459v1;
        StringBuilder sb6 = new StringBuilder("tv.setOnClickListener :  hasClickCollageSuffix:");
        sb6.append(a0Var.I1);
        sb6.append(" isPostOpen:");
        sb6.append(a0Var.X);
        sb6.append(" pullDownListView?.translationY:");
        PullDownListView pullDownListView = a0Var.f342462y1;
        sb6.append(pullDownListView != null ? Float.valueOf(pullDownListView.getTranslationY()) : null);
        m2.j(str, sb6.toString(), null);
        if (a0Var.I1) {
            a0Var.I1 = false;
        } else if (!a0Var.X) {
            di5.a aVar = a0Var.f342502r1;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            if (!a0Var.U()) {
                ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$handleDesc$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            a0Var.J(4);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$handleDesc$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
