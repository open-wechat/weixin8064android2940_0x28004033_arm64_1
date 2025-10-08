package i52;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.f5;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardFragment f267063d;

    public f0(FinderProfileCardFragment finderProfileCardFragment) {
        this.f267063d = finderProfileCardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onCanPostButReviewing$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderProfileCardFragment finderProfileCardFragment = this.f267063d;
        FragmentActivity activity = finderProfileCardFragment.getActivity();
        ic2 ic2Var = finderProfileCardFragment.f104297o;
        if (activity != null && ic2Var != null) {
            bv4.m mVarC = bv4.n0.c(f5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (f5.ca((f5) mVarC, activity, null, null, null, 12, null)) {
                j42.e.b(ic2Var, activity, finderProfileCardFragment.f104298p);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onCanPostButReviewing$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
