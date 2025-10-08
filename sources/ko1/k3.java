package ko1;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k3 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f292168d;

    public k3(d4 d4Var) {
        this.f292168d = d4Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder$1$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailNewAdapter.ItemViewHolder");
        d4.v(this.f292168d, (o3) tag);
        ie0.a.i(true, this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailNewAdapter$ItemViewHolder$1$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
