package mf2;

import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberBanUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberBanUI f304761d;

    public b(FinderMemberBanUI finderMemberBanUI) {
        this.f304761d = finderMemberBanUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI$initMember$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304761d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI$initMember$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
