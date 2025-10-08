package i52;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.wh4;

/* loaded from: classes2.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardFragment f267066d;

    /* renamed from: e */
    public final /* synthetic */ wh4 f267067e;

    public g0(FinderProfileCardFragment finderProfileCardFragment, wh4 wh4Var) {
        this.f267066d = finderProfileCardFragment;
        this.f267067e = wh4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderProfileCardFragment finderProfileCardFragment = this.f267066d;
        FragmentActivity activity = finderProfileCardFragment.getActivity();
        if (activity != null) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ke(activity, finderProfileCardFragment.f104298p, this.f267067e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
