package i52;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardFragment f267078d;

    public j0(FinderProfileCardFragment finderProfileCardFragment) {
        this.f267078d = finderProfileCardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$4$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderProfileCardFragment finderProfileCardFragment = this.f267078d;
        r1 r1Var = new r1(finderProfileCardFragment.getActivity());
        r1Var.t("");
        FragmentActivity activity = finderProfileCardFragment.getActivity();
        r1Var.g(activity != null ? activity.getString(R.string.chn) : null);
        r1Var.m(R.string.chl);
        r1Var.a(true);
        r1Var.l(null);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$4$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
