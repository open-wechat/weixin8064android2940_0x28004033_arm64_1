package d32;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderBizProfileFragment f207784d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(FinderBizProfileFragment finderBizProfileFragment) {
        super(1);
        this.f207784d = finderBizProfileFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        FinderBizProfileFragment finderBizProfileFragment = this.f207784d;
        if (iIntValue == -2) {
            int i16 = FinderBizProfileFragment.K;
            View viewP0 = finderBizProfileFragment.p0();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewP0, arrayList.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$scrollToPositionAfterJustWatched$1", "invoke", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP0.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$scrollToPositionAfterJustWatched$1", "invoke", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewQ0 = finderBizProfileFragment.q0();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewQ0, arrayList2.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$scrollToPositionAfterJustWatched$1", "invoke", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewQ0.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewQ0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$scrollToPositionAfterJustWatched$1", "invoke", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (finderBizProfileFragment.f97270J) {
            finderBizProfileFragment.l0(false);
            finderBizProfileFragment.H = true;
            g gVar = finderBizProfileFragment.f97275y;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = gVar.getRecyclerView();
            recyclerView.postDelayed(new w(recyclerView, iIntValue, (int) recyclerView.getContext().getResources().getDimension(R.dimen.bo)), 200L);
        }
        return oh5.f0.f319900a;
    }
}
