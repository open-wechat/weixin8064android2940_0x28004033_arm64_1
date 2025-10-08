package mf2;

import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberQAVideoUI f304760d;

    public a0(FinderMemberQAVideoUI finderMemberQAVideoUI) {
        this.f304760d = finderMemberQAVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberQAVideoUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304760d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberQAVideoUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
