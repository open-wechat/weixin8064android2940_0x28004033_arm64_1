package mf2;

import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberBanUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberBanUI f304759d;

    public a(FinderMemberBanUI finderMemberBanUI) {
        this.f304759d = finderMemberBanUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI$initAuthor$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304759d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI$initAuthor$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
