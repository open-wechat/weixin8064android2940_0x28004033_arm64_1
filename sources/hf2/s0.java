package hf2;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f261206d;

    public s0(v1 v1Var) {
        this.f261206d = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$showMemberBecomeDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f261206d.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$showMemberBecomeDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
