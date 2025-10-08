package rv2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f349846d;

    /* renamed from: e */
    public final /* synthetic */ int f349847e;

    /* renamed from: f */
    public final /* synthetic */ yt2.l f349848f;

    /* renamed from: g */
    public final /* synthetic */ k0 f349849g;

    public j0(k0 k0Var, m0 m0Var, int i16, yt2.l lVar) {
        this.f349849g = k0Var;
        this.f349846d = m0Var;
        this.f349847e = i16;
        this.f349848f = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameHaowanRecycleView$GameHaowanAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f349849g;
        me1.p pVar = k0Var.f349869m;
        m0 m0Var = this.f349846d;
        View view2 = m0Var.itemView;
        long itemId = m0Var.getItemId();
        int i16 = this.f349847e;
        pVar.a(view2, i16, itemId);
        int iV = k0Var.v(i16);
        yt2.l lVar = this.f349848f;
        k0Var.w(iV, 2, lVar.f439452s, lVar.f439457x);
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameHaowanRecycleView$GameHaowanAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
