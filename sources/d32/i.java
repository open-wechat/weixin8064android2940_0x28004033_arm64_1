package d32;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class i implements q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderBizProfileFragment f207765a;

    public i(FinderBizProfileFragment finderBizProfileFragment) {
        this.f207765a = finderBizProfileFragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderBizProfileFragment finderBizProfileFragment = this.f207765a;
        g gVar = finderBizProfileFragment.f97275y;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View viewP = gVar.p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g gVar2 = finderBizProfileFragment.f97275y;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = gVar2.getRecyclerView();
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(0);
        }
    }
}
