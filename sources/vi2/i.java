package vi2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f382272d;

    public i(o oVar) {
        this.f382272d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/FinderPostAdCommentApplyUIC$initCommentApplyDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f382272d;
        if (oVar.f382322g == null) {
            oVar.f382322g = tw4.e1.P(oVar.getContext(), "", oVar.getContext().getResources().getString(R.string.zq), true, false, g.f382249d);
            ah0.v.S(new g32.k(oVar.f382319d).j(), new h(oVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/FinderPostAdCommentApplyUIC$initCommentApplyDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
