package cc2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLocationView;
import com.tencent.mm.plugin.finder.live.widget.dq;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f22571d;

    /* renamed from: e */
    public final /* synthetic */ p8 f22572e;

    public q2(u2 u2Var, p8 p8Var) {
        this.f22571d = u2Var;
        this.f22572e = p8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderLiveLocationView finderLiveLocationView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorPoiOption$addItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f22571d.u(2);
        dq dqVar = (dq) this.f22572e.e(dq.class);
        if (dqVar != null && (finderLiveLocationView = (FinderLiveLocationView) dqVar.F3(R.id.l0q)) != null) {
            finderLiveLocationView.g();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorPoiOption$addItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
