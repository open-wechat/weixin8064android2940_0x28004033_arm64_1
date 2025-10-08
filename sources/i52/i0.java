package i52;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileCardFragment f267073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f267074e;

    public i0(FinderProfileCardFragment finderProfileCardFragment, Context context) {
        this.f267073d = finderProfileCardFragment;
        this.f267074e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f267073d.W(this.f267074e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onNormalOrAbnormal$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
