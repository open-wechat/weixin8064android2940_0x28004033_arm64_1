package ko1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheNewUI f292375d;

    /* renamed from: e */
    public final /* synthetic */ int f292376e;

    public q0(CleanCacheNewUI cleanCacheNewUI, int i16) {
        this.f292375d = cleanCacheNewUI;
        this.f292376e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        view.setEnabled(false);
        rd5.u0 u0Var = rd5.t0.f344539d;
        n0 n0Var = new n0(view);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(n0Var, 200L, false);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f292375d, 1, true);
        i1Var.q(this.f292375d.getString(this.f292376e == -1 ? R.string.n7_ : R.string.n79), 17, is4.a.b(this.f292375d, 14));
        i1Var.f198461i = o0.f292327d;
        i1Var.f198469q = new p0(this.f292375d, this.f292376e);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
