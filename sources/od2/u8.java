package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.k91;

/* loaded from: classes.dex */
public final class u8 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ v8 f318622d;

    public u8(v8 v8Var) {
        this.f318622d = v8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorRoleAdapter$bindVisitorModeViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view.getTag() instanceof k91) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveAliasInfo");
            k91 k91Var = (k91) tag;
            di5.p pVar = this.f318622d.f318644e;
            if (pVar != null) {
                pVar.invoke(k91Var, view);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorRoleAdapter$bindVisitorModeViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
