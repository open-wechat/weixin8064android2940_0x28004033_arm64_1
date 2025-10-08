package mf2;

import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberBanUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberBanUI f304763d;

    public c(FinderMemberBanUI finderMemberBanUI) {
        this.f304763d = finderMemberBanUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI$initVisitant$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304763d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI$initVisitant$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
