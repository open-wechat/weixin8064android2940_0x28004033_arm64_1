package k52;

import android.view.View;
import com.tencent.mm.plugin.finder.convert.dl;
import com.tencent.mm.plugin.finder.convert.fl;
import com.tencent.mm.plugin.finder.feed.widget.FinderLiveMentionTitleView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMentionTitleView f286334d;

    public l(FinderLiveMentionTitleView finderLiveMentionTitleView) {
        this.f286334d = finderLiveMentionTitleView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleView$updateData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f286334d.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (mVar != null) {
            o.d(view);
            dl dlVar = (dl) mVar;
            fl.n(dlVar.f97642a, view, dlVar.f97643b, dlVar.f97644c.f208196d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleView$updateData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
