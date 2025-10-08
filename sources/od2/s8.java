package od2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.k91;

/* loaded from: classes.dex */
public final class s8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v8 f318552d;

    /* renamed from: e */
    public final /* synthetic */ int f318553e;

    /* renamed from: f */
    public final /* synthetic */ p8 f318554f;

    public s8(v8 v8Var, int i16, p8 p8Var) {
        this.f318552d = v8Var;
        this.f318553e = i16;
        this.f318554f = p8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorRoleAdapter$bindBottomViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v8 v8Var = this.f318552d;
        if (v8Var.f318647h) {
            int i16 = this.f318553e;
            k91 k91Var = i16 >= 0 && i16 < v8Var.getItemCount() ? (k91) v8Var.f318645f.get(i16) : null;
            di5.l lVar = v8Var.f318643d;
            if (lVar != null) {
                if (k91Var == null) {
                    k91Var = new k91();
                    k91Var.set(2, 10001);
                }
                lVar.invoke(k91Var);
            }
        } else {
            tw4.u7.f(this.f318554f.itemView.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eia), r8.f318523a);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorRoleAdapter$bindBottomViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
