package od2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f8 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f318155d;

    public f8(i8 i8Var) {
        this.f318155d = i8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveSensitiveWordAdapter$WordItemViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag(R.id.ohu);
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.FloatArray");
        float[] fArr = (float[]) tag;
        int i16 = (int) fArr[0];
        int i17 = (int) fArr[1];
        i8 i8Var = this.f318155d;
        k8 k8Var = i8Var.f318275g;
        ((o55.r) ((oh5.n) k8Var.f318340f).getValue()).a();
        ((o55.r) ((oh5.n) k8Var.f318340f).getValue()).h(i8Var.itemView, new g8(i8Var), new h8(k8Var, i8Var), i16, i17);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveSensitiveWordAdapter$WordItemViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
