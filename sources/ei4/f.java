package ei4;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import ji4.o0;
import tw4.e1;

/* loaded from: classes9.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f221708d;

    public f(l lVar) {
        this.f221708d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f221708d;
        ((ki4.h) lVar.f221715b).d(false);
        di4.j jVar = lVar.f221714a;
        e1.B(((o0) jVar).f280297b, null, ((o0) jVar).f280297b.getString(R.string.nv0), ((o0) lVar.f221714a).f280297b.getString(R.string.nv1), ((o0) lVar.f221714a).f280297b.getString(R.string.sg), true, new d(lVar), e.f221707d);
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
