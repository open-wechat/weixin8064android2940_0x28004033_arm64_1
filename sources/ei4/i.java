package ei4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import ji4.o0;
import tw4.e1;

/* loaded from: classes9.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f221711d;

    public i(l lVar) {
        this.f221711d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f221711d;
        ki4.h hVar = (ki4.h) lVar.f221715b;
        hVar.f290384a.f229610b.c(hVar.e(hi4.d.f262008p, "\u4e0d\u518d\u5c55\u793a"));
        di4.j jVar = lVar.f221714a;
        MMActivity mMActivity = ((o0) jVar).f280297b;
        e1.B(mMActivity, mMActivity.getString(R.string.nv4), ((o0) jVar).f280297b.getString(R.string.nv5), ((o0) jVar).f280297b.getString(R.string.nv3), ((o0) jVar).f280297b.getString(R.string.sg), true, new g(lVar), h.f221710d);
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
