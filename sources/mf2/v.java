package mf2;

import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberQAVideoUI f304829d;

    public v(FinderMemberQAVideoUI finderMemberQAVideoUI) {
        this.f304829d = finderMemberQAVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberQAVideoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMemberQAVideoUI finderMemberQAVideoUI = this.f304829d;
        finderMemberQAVideoUI.setTitleVisibility(finderMemberQAVideoUI.f114488y ? 8 : 0);
        finderMemberQAVideoUI.f114488y = !finderMemberQAVideoUI.f114488y;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberQAVideoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
