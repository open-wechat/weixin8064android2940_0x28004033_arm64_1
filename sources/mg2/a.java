package mg2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.live.square.operation.FinderLiveOperationFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveOperationFragment f304878d;

    public a(FinderLiveOperationFragment finderLiveOperationFragment) {
        this.f304878d = finderLiveOperationFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/square/operation/FinderLiveOperationFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304878d.f0();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/operation/FinderLiveOperationFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
