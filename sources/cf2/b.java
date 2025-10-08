package cf2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import ze2.r;

/* loaded from: classes2.dex */
public final class b extends r {
    @Override // ze2.r
    public String n() {
        return "Finder.MegaVideo.SeeLaterDetailConvert";
    }

    @Override // ze2.r
    public void p(s0 holder, af2.c cVar, int i16) throws Resources.NotFoundException {
        c item = (c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.p(holder, item, i16);
        View viewN = holder.n(R.id.ct7);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailConvert", "setRecommendInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailFeed;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailConvert", "setRecommendInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailFeed;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN2 = holder.n(R.id.m3v);
        if (viewN2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailConvert", "setRecommendInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailFeed;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailConvert", "setRecommendInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/megavideo/topstory/seelaterflow/SeeLaterDetailFeed;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ze2.r
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(s0 holder, c item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) holder.n(R.id.f40605cl4);
        ViewGroup.LayoutParams layoutParams = holder.n(R.id.qh9).getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (i16 < 0 || i16 != holder.f20432f.getItemCount() - 1) {
            if (layoutParams2 == null) {
                return;
            }
            layoutParams2.f6562e = mMRoundCornerImageView.getId();
        } else {
            if (layoutParams2 == null) {
                return;
            }
            layoutParams2.f6560d = mMRoundCornerImageView.getId();
        }
    }
}
